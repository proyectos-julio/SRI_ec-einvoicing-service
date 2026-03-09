package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.ColumnTransformer;
import org.hibernate.type.SqlTypes;

/**
 * Entidad JPA para la tabla documento_detalle.
 * Líneas de detalle del documento electrónico.
 */
@Entity
@Table(name = "documento_detalle")
public class DocumentoDetalleEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id", nullable = false)
    public DocumentoElectronicoEntity documento;

    @Column(name = "codigo_principal", length = 50)
    public String codigoPrincipal;

    @Column(name = "codigo_auxiliar", length = 50)
    public String codigoAuxiliar;

    @Column(name = "descripcion", nullable = false, length = 500)
    public String descripcion;

    @Column(name = "cantidad", nullable = false, precision = 14, scale = 6)
    public BigDecimal cantidad;

    @Column(name = "precio_unitario", nullable = false, precision = 14, scale = 6)
    public BigDecimal precioUnitario;

    @Column(name = "descuento", precision = 14, scale = 2)
    public BigDecimal descuento = BigDecimal.ZERO;

    @Column(name = "total_sin_impuesto", nullable = false, precision = 14, scale = 2)
    public BigDecimal totalSinImpuesto;

    @JdbcTypeCode(SqlTypes.JSON)
    @ColumnTransformer(write = "?::jsonb")
    @Column(name = "impuestos_linea", columnDefinition = "jsonb")
    public String impuestosLinea = "[]";
}
