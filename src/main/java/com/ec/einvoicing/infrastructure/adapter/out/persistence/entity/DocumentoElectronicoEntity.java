package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.ColumnTransformer;
import org.hibernate.type.SqlTypes;

/**
 * Entidad JPA para la tabla documento_electronico.
 * Cabecera unificada para todos los tipos de documentos SRI:
 * Factura (01), Liquidación de Compra (03), Nota de Crédito (04),
 * Nota de Débito (05), Retención (07).
 */
@Entity
@Table(name = "documento_electronico")
public class DocumentoElectronicoEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    public EmpresaEntity empresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "punto_emision_id")
    public PuntoEmisionEntity puntoEmision;

    @Column(name = "tipo_documento", nullable = false, length = 2)
    public String tipoDocumento;

    @Column(name = "clave_acceso", unique = true, length = 49)
    public String claveAcceso;

    @Column(name = "numero_autorizacion", length = 49)
    public String numeroAutorizacion;

    @Column(name = "fecha_autorizacion")
    public LocalDateTime fechaAutorizacion;

    @Column(name = "estado", nullable = false, length = 20)
    public String estado = "GENERADO";

    @Column(name = "secuencial", nullable = false, length = 9)
    public String secuencial;

    @Column(name = "fecha_emision", nullable = false)
    public LocalDate fechaEmision;

    // Receptor / Sujeto
    @Column(name = "ruc_receptor", length = 20)
    public String rucReceptor;

    @Column(name = "razon_social_receptor", length = 300)
    public String razonSocialReceptor;

    @Column(name = "tipo_identificacion_receptor", length = 2)
    public String tipoIdentificacionReceptor;

    @Column(name = "email_receptor", length = 300)
    public String emailReceptor;

    // Totales
    @Column(name = "subtotal_sin_impuestos", precision = 14, scale = 2)
    public BigDecimal subtotalSinImpuestos;

    @Column(name = "total_descuento", precision = 14, scale = 2)
    public BigDecimal totalDescuento;

    @Column(name = "importe_total", precision = 14, scale = 2)
    public BigDecimal importeTotal;

    // Para Notas de Crédito/Débito
    @Column(name = "doc_modificado_tipo", length = 2)
    public String docModificadoTipo;

    @Column(name = "doc_modificado_numero", length = 30)
    public String docModificadoNumero;

    @Column(name = "doc_modificado_fecha")
    public LocalDate docModificadoFecha;

    @Column(name = "motivo", length = 300)
    public String motivo;

    // Para Retenciones
    @Column(name = "periodo_fiscal", length = 7)
    public String periodoFiscal;

    // Info adicional JSONB
    @JdbcTypeCode(SqlTypes.JSON)
    @ColumnTransformer(write = "?::jsonb")
    @Column(name = "info_adicional", columnDefinition = "jsonb")
    public String infoAdicional = "{}";

    @Column(name = "ambiente_produccion", nullable = false)
    public Boolean ambienteProduccion = false;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    public LocalDateTime updatedAt;

    // Relaciones
    @OneToMany(mappedBy = "documento", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<DocumentoDetalleEntity> detalles;

    @OneToMany(mappedBy = "documento", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<DocumentoImpuestoEntity> impuestos;

    @OneToMany(mappedBy = "documento", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<DocumentoPagoEntity> pagos;

    @OneToOne(mappedBy = "documento", cascade = CascadeType.ALL, orphanRemoval = true)
    public DocumentoArchivoEntity archivo;

    @OneToMany(mappedBy = "documento", cascade = CascadeType.ALL)
    public List<SriErrorLogEntity> errores;

    @OneToMany(mappedBy = "documento", cascade = CascadeType.ALL)
    public List<SriProcesoLogEntity> procesosLog;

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
