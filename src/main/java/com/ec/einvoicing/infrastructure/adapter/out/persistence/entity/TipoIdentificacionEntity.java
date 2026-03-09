package com.ec.einvoicing.infrastructure.adapter.out.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tipo_identificacion")
public class TipoIdentificacionEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "codigo_sri", nullable = false, unique = true, length = 2)
    public String codigoSri;

    @Column(name = "descripcion", nullable = false, length = 100)
    public String descripcion;

    @Column(name = "patron_regex", nullable = false, length = 100)
    public String patronRegex;

    @Column(name = "longitud_min", nullable = false)
    public Integer longitudMin;

    @Column(name = "longitud_max", nullable = false)
    public Integer longitudMax;

    @Column(name = "solo_numeros", nullable = false)
    public Boolean soloNumeros;

    @Column(name = "valor_fijo", length = 20)
    public String valorFijo;

    @Column(name = "activo", nullable = false)
    public Boolean activo = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
