package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoArchivoEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

/**
 * Repositorio Panache para Documento Archivo (XML/PDF).
 */
@ApplicationScoped
public class DocumentoArchivoRepository implements PanacheRepository<DocumentoArchivoEntity> {

    public Optional<DocumentoArchivoEntity> findByDocumentoId(Long documentoId) {
        return find("documento.id", documentoId).firstResultOptional();
    }
}
