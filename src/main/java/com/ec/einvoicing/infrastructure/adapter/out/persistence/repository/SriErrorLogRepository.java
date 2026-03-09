package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.SriErrorLogEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositorio Panache para SRI Error Log.
 */
@ApplicationScoped
public class SriErrorLogRepository implements PanacheRepository<SriErrorLogEntity> {

    public List<SriErrorLogEntity> findByDocumentoId(Long documentoId) {
        return list("documento.id", documentoId);
    }

    public List<SriErrorLogEntity> findByTipoError(String tipoError) {
        return list("tipoError", tipoError);
    }

    public List<SriErrorLogEntity> findRecientes(int limite) {
        return find("ORDER BY createdAt DESC").page(0, limite).list();
    }

    public List<SriErrorLogEntity> findByFechas(LocalDateTime desde, LocalDateTime hasta) {
        return list("createdAt >= ?1 AND createdAt <= ?2", desde, hasta);
    }
}
