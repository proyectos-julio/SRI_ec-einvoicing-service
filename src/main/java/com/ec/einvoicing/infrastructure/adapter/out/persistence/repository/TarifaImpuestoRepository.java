package com.ec.einvoicing.infrastructure.adapter.out.persistence.repository;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.TarifaImpuestoEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class TarifaImpuestoRepository implements PanacheRepository<TarifaImpuestoEntity> {

    /**
     * Find all active (vigente) tax rates.
     */
    public List<TarifaImpuestoEntity> findAllVigentes() {
        return list("vigente = true");
    }

    /**
     * Find all tax rates (vigente or not).
     */
    public List<TarifaImpuestoEntity> findAllRates() {
        return listAll();
    }

    /**
     * Find by tax code and percentage code.
     */
    public Optional<TarifaImpuestoEntity> findByCodigoImpuestoAndCodigoPorcentaje(String codigoImpuesto,
            int codigoPorcentaje) {
        return find("codigoImpuesto = ?1 AND codigoPorcentaje = ?2", codigoImpuesto, codigoPorcentaje)
                .firstResultOptional();
    }

    /**
     * Find the vigente tarifa by tax code and rate.
     * Used to resolve the correct subtax_code from a rate.
     */
    public Optional<TarifaImpuestoEntity> findByCodigoImpuestoAndTarifa(String codigoImpuesto, double tarifa) {
        return find("codigoImpuesto = ?1 AND tarifa = ?2 AND vigente = true",
                codigoImpuesto, java.math.BigDecimal.valueOf(tarifa))
                .firstResultOptional();
    }
}
