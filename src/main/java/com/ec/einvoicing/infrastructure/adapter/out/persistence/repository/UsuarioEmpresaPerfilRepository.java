package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.UsuarioEmpresaPerfilEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UsuarioEmpresaPerfilRepository implements PanacheRepository<UsuarioEmpresaPerfilEntity> {

    public List<UsuarioEmpresaPerfilEntity> findByUserId(UUID userId) {
        return list("userId = ?1 AND activo = true", userId);
    }

    public List<UsuarioEmpresaPerfilEntity> findByUserIdAndEmpresaId(UUID userId, Long empresaId) {
        return list("userId = ?1 AND empresa.id = ?2 AND activo = true", userId, empresaId);
    }
}
