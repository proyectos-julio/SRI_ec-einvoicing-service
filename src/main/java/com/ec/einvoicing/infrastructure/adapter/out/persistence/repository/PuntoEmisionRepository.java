package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.EmpresaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;

/**
 * Repositorio Panache para Punto de Emisión.
 */
@ApplicationScoped
public class PuntoEmisionRepository implements PanacheRepository<PuntoEmisionEntity> {

    private static final ObjectMapper mapper = new ObjectMapper();

    public Optional<PuntoEmisionEntity> findByEmpresaAndCodigos(Long empresaId, String establecimiento,
            String puntoEmision, String deviceId) {
        return find("empresa.id = ?1 AND establecimiento = ?2 AND puntoEmision = ?3 AND deviceId = ?4",
                empresaId, establecimiento, puntoEmision, deviceId).firstResultOptional();
    }

    public List<PuntoEmisionEntity> findByEmpresaId(Long empresaId) {
        return list("empresa.id", empresaId);
    }

    public List<PuntoEmisionEntity> findActivosByEmpresaId(Long empresaId) {
        return list("empresa.id = ?1 AND activo = true", empresaId);
    }

    public Optional<PuntoEmisionEntity> findByDeviceId(String deviceId) {
        return find("deviceId = ?1 AND activo = true", deviceId).firstResultOptional();
    }

    /**
     * Find an active emission point for a user on a DIFFERENT device.
     * Used to detect if the user already has a configured emission point elsewhere.
     */
    public Optional<PuntoEmisionEntity> findByUserIdAndNotDeviceId(String userId, String deviceId) {
        return find("idUser = ?1 AND deviceId != ?2 AND activo = true", userId, deviceId).firstResultOptional();
    }

    /**
     * Atomically get the next sequential number for a given empresa + emission
     * point + document type.
     * The secuenciales JSONB column stores: {"01": 5, "04": 2, ...}
     * If the punto_emision doesn't exist, it is created.
     *
     * @param empresaId       Company ID
     * @param establecimiento Entity code (e.g. "001")
     * @param puntoEmision    Emission code (e.g. "002")
     * @param tipoDocumento   Document type code: "01"=factura, "04"=NC, "05"=ND,
     *                        "03"=liquidacion, "07"=retencion
     * @return Zero-padded 9-digit sequential (e.g. "000000001")
     */
    @Transactional
    public String nextSequential(Long empresaId, String establecimiento, String puntoEmision, String deviceId,
            String tipoDocumento) {
        try {
            // Find or create the PuntoEmisionEntity
            PuntoEmisionEntity entity = findByEmpresaAndCodigos(empresaId, establecimiento, puntoEmision, deviceId)
                    .orElseGet(() -> {
                        PuntoEmisionEntity newEntity = new PuntoEmisionEntity();
                        newEntity.empresa = getEntityManager().getReference(EmpresaEntity.class, empresaId);
                        newEntity.establecimiento = establecimiento;
                        newEntity.puntoEmision = puntoEmision;
                        newEntity.deviceId = deviceId != null && !deviceId.isEmpty() ? deviceId : "default";
                        newEntity.secuenciales = "{}";
                        newEntity.activo = true;
                        persist(newEntity);
                        return newEntity;
                    });

            // Parse JSONB secuenciales
            Map<String, Integer> seqs = mapper.readValue(
                    entity.secuenciales != null ? entity.secuenciales : "{}",
                    new TypeReference<Map<String, Integer>>() {
                    });

            // Increment
            int current = seqs.getOrDefault(tipoDocumento, 0);
            int next = current + 1;
            seqs.put(tipoDocumento, next);

            // Persist
            entity.secuenciales = mapper.writeValueAsString(seqs);
            persist(entity);

            return String.format("%09d", next);
        } catch (Exception e) {
            throw new RuntimeException("Error generating sequential for doc type " + tipoDocumento, e);
        }
    }
}
