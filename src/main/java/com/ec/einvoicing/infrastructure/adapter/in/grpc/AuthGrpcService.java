package com.ec.einvoicing.infrastructure.adapter.in.grpc;

import com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthServiceGrpc;
import com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.LoginRequest;
import com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RefreshTokenRequest;
import com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.TokenResponse;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.OpcionEntity;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.UsuarioEmpresaPerfilEntity;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.UsuarioEmpresaPerfilRepository;

import io.grpc.stub.StreamObserver;
import io.quarkus.grpc.GrpcService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@GrpcService
public class AuthGrpcService extends AuthServiceGrpc.AuthServiceImplBase {

    private static final Logger LOG = Logger.getLogger(AuthGrpcService.class);

    @ConfigProperty(name = "keycloak.token.url", defaultValue = "http://localhost:8080/realms/master/protocol/openid-connect/token")
    String keycloakTokenUrl;

    @ConfigProperty(name = "keycloak.client.id", defaultValue = "sri-client")
    String keycloakClientId;

    @ConfigProperty(name = "keycloak.client.secret")
    java.util.Optional<String> keycloakClientSecret;

    @Inject
    ObjectMapper objectMapper;

    @Inject
    UsuarioEmpresaPerfilRepository usuarioEmpresaPerfilRepository;

    private static final HttpClient httpClient = createUnsafeHttpClient();

    private static HttpClient createUnsafeHttpClient() {
        try {
            javax.net.ssl.TrustManager[] trustAllCerts = new javax.net.ssl.TrustManager[] {
                    new javax.net.ssl.X509TrustManager() {
                        public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                            return null;
                        }

                        public void checkClientTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                        }

                        public void checkServerTrusted(java.security.cert.X509Certificate[] certs, String authType) {
                        }
                    }
            };
            javax.net.ssl.SSLContext sslContext = javax.net.ssl.SSLContext.getInstance("TLS");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
            return HttpClient.newBuilder()
                    .sslContext(sslContext)
                    .version(HttpClient.Version.HTTP_1_1)
                    .connectTimeout(Duration.ofSeconds(10))
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Failed to create unsafe HTTP client", e);
        }
    }

    @Override
    @Transactional
    public void login(LoginRequest request, StreamObserver<TokenResponse> responseObserver) {
        try {
            LOG.info("Authenticating user: " + request.getUsername());

            StringBuilder formBody = new StringBuilder();
            formBody.append("grant_type=").append(URLEncoder.encode("password", StandardCharsets.UTF_8));
            formBody.append("&client_id=").append(URLEncoder.encode(keycloakClientId, StandardCharsets.UTF_8));
            keycloakClientSecret.ifPresent(secret -> {
                if (!secret.isEmpty()) {
                    formBody.append("&client_secret=").append(URLEncoder.encode(secret, StandardCharsets.UTF_8));
                }
            });
            formBody.append("&username=").append(URLEncoder.encode(request.getUsername(), StandardCharsets.UTF_8));
            formBody.append("&password=").append(URLEncoder.encode(request.getPassword(), StandardCharsets.UTF_8));

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(keycloakTokenUrl))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(formBody.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonNode json = objectMapper.readTree(response.body());
                TokenResponse.Builder tokenResponse = TokenResponse.newBuilder()
                        .setAccessToken(json.get("access_token").asText())
                        .setTokenType(json.has("token_type") ? json.get("token_type").asText() : "bearer")
                        .setExpiresIn(json.has("expires_in") ? json.get("expires_in").asInt() : 3600);

                if (json.has("refresh_token")) {
                    tokenResponse.setRefreshToken(json.get("refresh_token").asText());
                }
                if (json.has("refresh_expires_in")) {
                    tokenResponse.setRefreshExpiresIn(json.get("refresh_expires_in").asInt());
                }

                // Extract user claims from JWT
                JsonNode claims = extractClaimsFromJwt(json.get("access_token").asText());
                if (claims != null) {
                    if (claims.has("sub")) {
                        tokenResponse.setUserId(claims.get("sub").asText());
                        LOG.info("Extracted user_id from JWT: " + claims.get("sub").asText());
                    }
                    if (claims.has("given_name")) {
                        tokenResponse.setFirstName(claims.get("given_name").asText());
                    }
                    if (claims.has("family_name")) {
                        tokenResponse.setLastName(claims.get("family_name").asText());
                    }
                    if (claims.has("realm_access") && claims.get("realm_access").has("roles")) {
                        JsonNode rolesNode = claims.get("realm_access").get("roles");
                        if (rolesNode.isArray() && rolesNode.size() > 0) {
                            tokenResponse.setRole(rolesNode.get(0).asText());
                        }
                    }

                    // Fetch permissions from database
                    try {
                        UUID userId = UUID.fromString(claims.get("sub").asText());
                        List<UsuarioEmpresaPerfilEntity> profiles = usuarioEmpresaPerfilRepository.findByUserId(userId);

                        if (!profiles.isEmpty()) {
                            // By default, we take the first company/profile found as discussed
                            UsuarioEmpresaPerfilEntity profile = profiles.get(0);

                            // Override role from DB if present
                            if (profile.perfil != null) {
                                tokenResponse.setRole(profile.perfil.nombre);

                                List<String> permissions = profile.perfil.opciones.stream()
                                        .filter(o -> o.activo)
                                        .map(o -> o.codigo)
                                        .collect(Collectors.toList());

                                tokenResponse.addAllUiPermissions(permissions);
                                System.out.println(
                                        "DEBUG: Found " + permissions.size() + " permissions for user " + userId);
                                LOG.info("Fetched " + permissions.size() + " permissions for user " + userId
                                        + " in company " + profile.empresa.id);
                            } else {
                                System.out.println("DEBUG: Profile found but perfil is null for user " + userId);
                            }
                        } else {
                            System.out.println("DEBUG: No profiles found in DB for user " + userId);
                        }
                    } catch (Exception e) {
                        System.out.println("DEBUG: Error in DB profiling: " + e.getMessage());
                        LOG.error("Error fetching user profiling from database", e);
                    }
                } else {
                    System.out.println("DEBUG: Claims were null, could not fetch permissions");
                }

                responseObserver.onNext(tokenResponse.build());
                responseObserver.onCompleted();
            } else {
                LOG.error("Keycloak authentication failed. Status: " + response.statusCode() + ", Body: "
                        + response.body());
                responseObserver.onError(io.grpc.Status.UNAUTHENTICATED
                        .withDescription("Credenciales inválidas o error de Keycloak")
                        .asRuntimeException());
            }

        } catch (Exception e) {
            LOG.error("Error during login", e);
            responseObserver.onError(io.grpc.Status.INTERNAL
                    .withDescription("Error interno del servidor durante la autenticación")
                    .asRuntimeException());
        }
    }

    @Override
    @Transactional
    public void refresh(RefreshTokenRequest request, StreamObserver<TokenResponse> responseObserver) {
        try {
            LOG.info("Refreshing token");

            StringBuilder formBody = new StringBuilder();
            formBody.append("grant_type=").append(URLEncoder.encode("refresh_token", StandardCharsets.UTF_8));
            formBody.append("&client_id=").append(URLEncoder.encode(keycloakClientId, StandardCharsets.UTF_8));
            keycloakClientSecret.ifPresent(secret -> {
                if (!secret.isEmpty()) {
                    formBody.append("&client_secret=").append(URLEncoder.encode(secret, StandardCharsets.UTF_8));
                }
            });
            formBody.append("&refresh_token=")
                    .append(URLEncoder.encode(request.getRefreshToken(), StandardCharsets.UTF_8));

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(keycloakTokenUrl))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(formBody.toString()))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonNode json = objectMapper.readTree(response.body());
                TokenResponse.Builder tokenResponse = TokenResponse.newBuilder()
                        .setAccessToken(json.get("access_token").asText())
                        .setTokenType(json.has("token_type") ? json.get("token_type").asText() : "bearer")
                        .setExpiresIn(json.has("expires_in") ? json.get("expires_in").asInt() : 3600);

                if (json.has("refresh_token")) {
                    tokenResponse.setRefreshToken(json.get("refresh_token").asText());
                }
                if (json.has("refresh_expires_in")) {
                    tokenResponse.setRefreshExpiresIn(json.get("refresh_expires_in").asInt());
                }

                // Extract user claims from JWT
                JsonNode claims = extractClaimsFromJwt(json.get("access_token").asText());
                if (claims != null) {
                    if (claims.has("sub")) {
                        tokenResponse.setUserId(claims.get("sub").asText());
                    }
                    if (claims.has("given_name")) {
                        tokenResponse.setFirstName(claims.get("given_name").asText());
                    }
                    if (claims.has("family_name")) {
                        tokenResponse.setLastName(claims.get("family_name").asText());
                    }
                    if (claims.has("realm_access") && claims.get("realm_access").has("roles")) {
                        JsonNode rolesNode = claims.get("realm_access").get("roles");
                        if (rolesNode.isArray() && rolesNode.size() > 0) {
                            tokenResponse.setRole(rolesNode.get(0).asText());
                        }
                    }

                    // Fetch permissions from database
                    try {
                        UUID userId = UUID.fromString(claims.get("sub").asText());
                        List<UsuarioEmpresaPerfilEntity> profiles = usuarioEmpresaPerfilRepository.findByUserId(userId);

                        if (!profiles.isEmpty()) {
                            UsuarioEmpresaPerfilEntity profile = profiles.get(0);
                            if (profile.perfil != null) {
                                tokenResponse.setRole(profile.perfil.nombre);

                                List<String> permissions = profile.perfil.opciones.stream()
                                        .filter(o -> o.activo)
                                        .map(o -> o.codigo)
                                        .collect(Collectors.toList());

                                tokenResponse.addAllUiPermissions(permissions);
                            }
                        }
                    } catch (Exception e) {
                        LOG.error("Error fetching user profiling from database during refresh", e);
                    }
                }

                responseObserver.onNext(tokenResponse.build());
                responseObserver.onCompleted();
            } else {
                LOG.error("Keycloak token refresh failed. Status: " + response.statusCode() + ", Body: "
                        + response.body());
                responseObserver.onError(io.grpc.Status.UNAUTHENTICATED
                        .withDescription("Refresh token inválido o expirado")
                        .asRuntimeException());
            }

        } catch (Exception e) {
            LOG.error("Error during token refresh", e);
            responseObserver.onError(io.grpc.Status.INTERNAL
                    .withDescription("Error interno del servidor durante el refresco del token")
                    .asRuntimeException());
        }
    }

    /**
     * Extracts all claims from a JWT access token.
     * JWT format: header.payload.signature — payload is Base64URL-encoded JSON.
     */
    private JsonNode extractClaimsFromJwt(String jwt) {
        try {
            String[] parts = jwt.split("\\.");
            if (parts.length < 2)
                return null;
            String payload = new String(
                    java.util.Base64.getUrlDecoder().decode(parts[1]),
                    StandardCharsets.UTF_8);
            return objectMapper.readTree(payload);
        } catch (Exception e) {
            LOG.warn("Could not extract claims from JWT: " + e.getMessage());
            return null;
        }
    }
}
