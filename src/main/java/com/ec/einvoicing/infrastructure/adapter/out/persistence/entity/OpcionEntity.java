package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "opcion", schema = "user_perfil")
public class OpcionEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer id;

    @Column(name = "codigo", nullable = false, unique = true, length = 100)
    public String codigo;

    @Column(name = "descripcion", length = 255)
    public String descripcion;

    @Column(name = "activo")
    public Boolean activo = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
