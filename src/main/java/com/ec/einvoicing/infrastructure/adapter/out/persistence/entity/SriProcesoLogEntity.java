package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * Entidad JPA para la tabla sri_proceso_log.
 * Auditoría de cada paso del proceso de facturación electrónica.
 */
@Entity
@Table(name = "sri_proceso_log")
public class SriProcesoLogEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id")
    public DocumentoElectronicoEntity documento;

    @Column(name = "accion", nullable = false, length = 30)
    public String accion;

    @Column(name = "resultado", nullable = false, length = 10)
    public String resultado;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "request_data", columnDefinition = "jsonb")
    public String requestData;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "response_data", columnDefinition = "jsonb")
    public String responseData;

    @Column(name = "duracion_ms")
    public Integer duracionMs;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
