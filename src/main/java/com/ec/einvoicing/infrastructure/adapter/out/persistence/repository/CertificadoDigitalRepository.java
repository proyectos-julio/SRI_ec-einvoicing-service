package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.CertificadoDigitalEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Panache para Certificado Digital.
 */
@ApplicationScoped
public class CertificadoDigitalRepository implements PanacheRepository<CertificadoDigitalEntity> {

    public Optional<CertificadoDigitalEntity> findActivoByEmpresaId(Long empresaId) {
        return find("empresa.id = ?1 AND activo = true", empresaId).firstResultOptional();
    }

    public List<CertificadoDigitalEntity> findByEmpresaId(Long empresaId) {
        return list("empresa.id", empresaId);
    }
}
