package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Entidad JPA para la tabla empresa.
 * Almacena la configuración de cada empresa emisora de comprobantes
 * electrónicos.
 */
@Entity
@Table(name = "empresa")
public class EmpresaEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "ruc", nullable = false, unique = true, length = 13)
    public String ruc;

    @Column(name = "razon_social", nullable = false, length = 300)
    public String razonSocial;

    @Column(name = "nombre_comercial", length = 300)
    public String nombreComercial;

    @Column(name = "direccion_matriz", nullable = false, length = 300)
    public String direccionMatriz;

    @Column(name = "ambiente", nullable = false, length = 20)
    public String ambiente = "TEST";

    @Column(name = "contribuyente_especial", length = 20)
    public String contribuyenteEspecial;

    @Column(name = "numero_agente_retencion", length = 20)
    public String numeroAgenteRetencion;

    @Column(name = "email", length = 300)
    public String email;

    @Column(name = "telefono", length = 50)
    public String telefono;

    @Column(name = "obligado_contabilidad", nullable = false)
    public Boolean obligadoContabilidad = true;

    @Column(name = "regimen", nullable = false, length = 20)
    public String regimen = "REGULAR";

    @Column(name = "activo", nullable = false)
    public Boolean activo = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    public LocalDateTime updatedAt;

    @OneToMany(mappedBy = "empresa", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<CertificadoDigitalEntity> certificados;

    @OneToMany(mappedBy = "empresa", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<PuntoEmisionEntity> puntosEmision;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public boolean isProduccion() {
        return "PRODUCTION".equalsIgnoreCase(ambiente) || "2".equals(ambiente);
    }
}
