package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad JPA para la tabla certificado_digital.
 * Almacena el archivo P12, password cifrado y metadatos del certificado.
 */
@Entity
@Table(name = "certificado_digital")
public class CertificadoDigitalEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id", nullable = false)
    public EmpresaEntity empresa;

    @Column(name = "nombre_alias", nullable = false, length = 200)
    public String nombreAlias;

    @Column(name = "certificado_p12", nullable = false)
    public byte[] certificadoP12;

    @Column(name = "password_cifrado", nullable = false, length = 500)
    public String passwordCifrado;

    @Column(name = "key_alias", length = 200)
    public String keyAlias;

    @Column(name = "fecha_emision")
    public LocalDate fechaEmision;

    @Column(name = "fecha_expiracion")
    public LocalDate fechaExpiracion;

    @Column(name = "activo", nullable = false)
    public Boolean activo = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
