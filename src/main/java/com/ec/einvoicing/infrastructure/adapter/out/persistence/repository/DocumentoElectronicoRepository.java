package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoElectronicoEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio Panache para Documento Electrónico.
 */
@ApplicationScoped
public class DocumentoElectronicoRepository implements PanacheRepository<DocumentoElectronicoEntity> {

    public Optional<DocumentoElectronicoEntity> findByClaveAcceso(String claveAcceso) {
        return find("claveAcceso", claveAcceso).firstResultOptional();
    }

    public List<DocumentoElectronicoEntity> findByEmpresaId(Long empresaId) {
        return list("empresa.id", empresaId);
    }

    public List<DocumentoElectronicoEntity> findByEmpresaAndTipo(Long empresaId, String tipoDocumento) {
        return list("empresa.id = ?1 AND tipoDocumento = ?2", empresaId, tipoDocumento);
    }

    public List<DocumentoElectronicoEntity> findByEstado(String estado) {
        return list("estado", estado);
    }

    public List<DocumentoElectronicoEntity> findByEmpresaAndEstado(Long empresaId, String estado) {
        return list("empresa.id = ?1 AND estado = ?2", empresaId, estado);
    }

    public List<DocumentoElectronicoEntity> findByEmpresaAndFechas(Long empresaId, LocalDate desde, LocalDate hasta) {
        return list("empresa.id = ?1 AND fechaEmision >= ?2 AND fechaEmision <= ?3",
                empresaId, desde, hasta);
    }

    public List<DocumentoElectronicoEntity> findByRucReceptor(String rucReceptor) {
        return list("rucReceptor", rucReceptor);
    }

    public long countByEmpresaAndTipoAndEstado(Long empresaId, String tipoDocumento, String estado) {
        return count("empresa.id = ?1 AND tipoDocumento = ?2 AND estado = ?3",
                empresaId, tipoDocumento, estado);
    }
}
