package com.ec.einvoicing.infrastructure.adapter.in.grpc.proto;

import io.quarkus.grpc.MutinyService;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: auth.proto")
public interface AuthService extends MutinyService {

    /**
     * <pre>
     *  Valida usuario/contraseña y devuelve access-token de Keycloak
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.TokenResponse> login(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.LoginRequest request);

    /**
     * <pre>
     *  Refresca el access-token de Keycloak usando el refresh token
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.TokenResponse> refresh(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RefreshTokenRequest request);
}
