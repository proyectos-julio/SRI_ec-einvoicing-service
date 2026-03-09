package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.EmpresaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio Panache para la entidad Empresa.
 */
@ApplicationScoped
public class EmpresaRepository implements PanacheRepository<EmpresaEntity> {

    public Optional<EmpresaEntity> findByRuc(String ruc) {
        return find("ruc", ruc).firstResultOptional();
    }

    public List<EmpresaEntity> findActivas() {
        return list("activo", true);
    }

    public Optional<EmpresaEntity> findByRucActiva(String ruc) {
        return find("ruc = ?1 AND activo = true", ruc).firstResultOptional();
    }
}
