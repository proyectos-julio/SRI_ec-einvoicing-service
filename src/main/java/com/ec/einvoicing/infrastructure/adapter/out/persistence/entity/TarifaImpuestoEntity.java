package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad JPA para la tabla tarifa_impuesto.
 * Almacena los códigos de porcentaje del SRI (IVA, ICE, IRBPNR)
 * parametrizables.
 */
@Entity
@Table(name = "tarifa_impuesto")
public class TarifaImpuestoEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "codigo_impuesto", nullable = false, length = 5)
    public String codigoImpuesto;

    @Column(name = "codigo_porcentaje", nullable = false)
    public Integer codigoPorcentaje;

    @Column(name = "descripcion", length = 100)
    public String descripcion;

    @Column(name = "tarifa", nullable = false, precision = 6, scale = 2)
    public BigDecimal tarifa;

    @Column(name = "vigente", nullable = false)
    public Boolean vigente = true;

    @Column(name = "fecha_inicio")
    public LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    public LocalDate fechaFin;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
