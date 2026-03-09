package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Entidad JPA para la tabla documento_impuesto.
 * Totales de impuestos del documento electrónico.
 */
@Entity
@Table(name = "documento_impuesto")
public class DocumentoImpuestoEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id", nullable = false)
    public DocumentoElectronicoEntity documento;

    @Column(name = "codigo_impuesto", nullable = false, length = 5)
    public String codigoImpuesto;

    @Column(name = "codigo_porcentaje", nullable = false, length = 5)
    public String codigoPorcentaje;

    @Column(name = "tarifa", nullable = false, precision = 6, scale = 2)
    public BigDecimal tarifa;

    @Column(name = "base_imponible", nullable = false, precision = 14, scale = 2)
    public BigDecimal baseImponible;

    @Column(name = "valor_impuesto", nullable = false, precision = 14, scale = 2)
    public BigDecimal valorImpuesto;
}
