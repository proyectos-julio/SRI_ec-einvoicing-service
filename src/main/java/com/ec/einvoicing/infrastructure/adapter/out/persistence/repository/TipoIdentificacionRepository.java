package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.TipoIdentificacionEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;

@ApplicationScoped
public class TipoIdentificacionRepository implements PanacheRepository<TipoIdentificacionEntity> {

    public Optional<TipoIdentificacionEntity> findByCodigoSri(String codigoSri) {
        return find("codigoSri = ?1 AND activo = true", codigoSri).firstResultOptional();
    }
}
