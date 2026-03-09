package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad JPA para la tabla conf_sri.
 * Almacena la configuración de ambientes del SRI (TEST / PRODUCCIÓN).
 * El campo 'codigo' se vincula con empresa.ambiente.
 */
@Entity
@Table(name = "conf_sri")
public class ConfSriEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "codigo", nullable = false, unique = true, length = 20)
    public String codigo;

    @Column(name = "descripcion", length = 100)
    public String descripcion;

    @Column(name = "reception_url", nullable = false, length = 500)
    public String receptionUrl;

    @Column(name = "authorization_url", nullable = false, length = 500)
    public String authorizationUrl;

    @Column(name = "activo", nullable = false)
    public Boolean activo = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
