package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.ColumnTransformer;
import org.hibernate.type.SqlTypes;

/**
 * Entidad JPA para la tabla punto_emision.
 * Establecimientos y puntos de emisión por empresa con secuenciales en JSONB.
 */
@Entity
@Table(name = "punto_emision", uniqueConstraints = @UniqueConstraint(columnNames = { "empresa_id", "establecimiento",
        "punto_emision", "device_id" }))
public class PuntoEmisionEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    public EmpresaEntity empresa;

    @Column(name = "establecimiento", nullable = false, length = 3)
    public String establecimiento;

    @Column(name = "punto_emision", nullable = false, length = 3)
    public String puntoEmision;

    @Column(name = "device_id", nullable = false, length = 100)
    public String deviceId;

    @Column(name = "direccion_emision", length = 300)
    public String direccionEmision;

    @JdbcTypeCode(SqlTypes.JSON)
    @ColumnTransformer(write = "?::jsonb")
    @Column(name = "secuenciales", columnDefinition = "jsonb")
    public String secuenciales = "{}";

    @Column(name = "id_user", length = 100)
    public String idUser;

    @Column(name = "activo", nullable = false)
    public Boolean activo = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    public LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
