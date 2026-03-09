package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;

/**
 * Entidad JPA para la tabla documento_pago.
 * Formas de pago del documento electrónico.
 */
@Entity
@Table(name = "documento_pago")
public class DocumentoPagoEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id", nullable = false)
    public DocumentoElectronicoEntity documento;

    @Column(name = "forma_pago", nullable = false, length = 5)
    public String formaPago;

    @Column(name = "monto", nullable = false, precision = 14, scale = 2)
    public BigDecimal monto;

    @Column(name = "plazo_dias")
    public Integer plazoDias = 0;

    @Column(name = "unidad_tiempo", length = 20)
    public String unidadTiempo = "dias";
}
