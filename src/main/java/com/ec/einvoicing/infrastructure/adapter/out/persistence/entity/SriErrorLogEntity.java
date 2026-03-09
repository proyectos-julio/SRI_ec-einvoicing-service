package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.ColumnTransformer;
import org.hibernate.type.SqlTypes;

/**
 * Entidad JPA para la tabla sri_error_log.
 * Registra errores del SRI con tipos JSONB y XML nativos de PostgreSQL.
 */
@Entity
@Table(name = "sri_error_log")
public class SriErrorLogEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id")
    public DocumentoElectronicoEntity documento;

    @Column(name = "tipo_error", nullable = false, length = 30)
    public String tipoError;

    @Column(name = "codigo_error", length = 30)
    public String codigoError;

    @Column(name = "mensaje_error", columnDefinition = "text")
    public String mensajeError;

    @JdbcTypeCode(SqlTypes.JSON)
    @ColumnTransformer(write = "?::jsonb")
    @Column(name = "detalle_error", columnDefinition = "jsonb")
    public String detalleError;

    @ColumnTransformer(write = "?::xml")
    @Column(name = "respuesta_sri_xml", columnDefinition = "xml")
    public String respuestaSriXml;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
