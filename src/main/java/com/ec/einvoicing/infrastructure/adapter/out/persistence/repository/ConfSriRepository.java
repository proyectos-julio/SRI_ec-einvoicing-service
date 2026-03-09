package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.ConfSriEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;

@ApplicationScoped
public class ConfSriRepository implements PanacheRepository<ConfSriEntity> {

    /**
     * Find SRI configuration by environment code (e.g. "1", "2", "TEST",
     * "PRODUCTION").
     */
    public Optional<ConfSriEntity> findByCodigo(String codigo) {
        return find("codigo = ?1 AND activo = true", codigo).firstResultOptional();
    }
}
