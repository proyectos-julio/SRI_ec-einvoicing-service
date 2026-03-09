package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.ColumnTransformer;

/**
 * Entidad JPA para la tabla documento_archivo.
 * Almacena XML generado, firmado, autorización SRI y PDF RIDE.
 * Usa tipos nativos de PostgreSQL: xml y bytea.
 */
@Entity
@Table(name = "documento_archivo")
public class DocumentoArchivoEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id", nullable = false, unique = true)
    public DocumentoElectronicoEntity documento;

    @ColumnTransformer(write = "?::xml")
    @Column(name = "xml_generado", columnDefinition = "xml")
    public String xmlGenerado;

    @ColumnTransformer(write = "?::xml")
    @Column(name = "xml_firmado", columnDefinition = "xml")
    public String xmlFirmado;

    @ColumnTransformer(write = "?::xml")
    @Column(name = "xml_autorizacion", columnDefinition = "xml")
    public String xmlAutorizacion;

    @Column(name = "pdf_ride")
    public byte[] pdfRide;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
