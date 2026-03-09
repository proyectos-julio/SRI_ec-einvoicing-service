package com.ec.einvoicing.infrastructure.adapter.in.grpc.proto;

import io.grpc.BindableService;
import io.quarkus.grpc.GrpcService;
import io.quarkus.grpc.MutinyBean;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: auth.proto")
public class AuthServiceBean extends MutinyAuthServiceGrpc.AuthServiceImplBase implements BindableService, MutinyBean {

    private final AuthService delegate;

    AuthServiceBean(@GrpcService AuthService delegate) {
        this.delegate = delegate;
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.TokenResponse> login(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.LoginRequest request) {
        try {
            return delegate.login(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.TokenResponse> refresh(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RefreshTokenRequest request) {
        try {
            return delegate.refresh(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }
}
