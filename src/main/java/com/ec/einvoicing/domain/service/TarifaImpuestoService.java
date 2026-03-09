package com.ec.einvoicing.domain.service;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.TarifaImpuestoEntity;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.TarifaImpuestoRepository;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Service for managing tax rate codes (tarifa_impuesto).
 * Loads rates into an in-memory cache on startup and provides
 * resolution of the correct subtax_code from a given rate.
 */
@ApplicationScoped
public class TarifaImpuestoService {

    private static final Logger LOG = Logger.getLogger(TarifaImpuestoService.class);

    @Inject
    TarifaImpuestoRepository repository;

    private final CopyOnWriteArrayList<TarifaImpuestoEntity> cache = new CopyOnWriteArrayList<>();

    @PostConstruct
    void init() {
        reloadCache();
    }

    /**
     * Reloads the cache from the database.
     */
    public void reloadCache() {
        List<TarifaImpuestoEntity> all = repository.listAll();
        cache.clear();
        cache.addAll(all);
        LOG.infof("Loaded %d tarifa_impuesto entries into cache", cache.size());
    }

    /**
     * Returns all cached tax rates.
     */
    public List<TarifaImpuestoEntity> getAll() {
        return List.copyOf(cache);
    }

    /**
     * Returns only vigente (active) tax rates.
     */
    public List<TarifaImpuestoEntity> getVigentes() {
        return cache.stream().filter(t -> Boolean.TRUE.equals(t.vigente)).toList();
    }

    /**
     * Resolves the correct subtax_code (codigoPorcentaje) for a given tax.
     * 
     * If the provided subtaxCode matches a vigente record with the same
     * tarifa, it's returned as-is. Otherwise, looks up the correct code
     * by tarifa among vigente records.
     *
     * @param codigoImpuesto tax group code as string (e.g. "2" for IVA)
     * @param subtaxCode     the subtax code sent by the client
     * @param tarifa         the rate sent by the client (e.g. 15.0)
     * @return the correct subtax code, auto-corrected if necessary
     */
    public int resolveSubtaxCode(String codigoImpuesto, int subtaxCode, double tarifa) {
        BigDecimal tarifaBd = BigDecimal.valueOf(tarifa);

        // 1. Check if the provided subtaxCode already matches a vigente record with the
        // same tarifa
        for (TarifaImpuestoEntity t : cache) {
            if (t.codigoImpuesto.equals(codigoImpuesto)
                    && t.codigoPorcentaje == subtaxCode
                    && Boolean.TRUE.equals(t.vigente)
                    && t.tarifa.compareTo(tarifaBd) == 0) {
                return subtaxCode; // Already correct
            }
        }

        // 2. Look up the correct code by tarifa among vigente records
        for (TarifaImpuestoEntity t : cache) {
            if (t.codigoImpuesto.equals(codigoImpuesto)
                    && Boolean.TRUE.equals(t.vigente)
                    && t.tarifa.compareTo(tarifaBd) == 0) {
                LOG.infof("Auto-corrected subtaxCode: %d -> %d for tarifa %.2f (impuesto %s)",
                        subtaxCode, t.codigoPorcentaje, tarifa, codigoImpuesto);
                return t.codigoPorcentaje;
            }
        }

        // 3. Fallback: return the original code
        LOG.warnf("Could not resolve subtaxCode for codigoImpuesto=%s, tarifa=%.2f, keeping original=%d",
                codigoImpuesto, tarifa, subtaxCode);
        return subtaxCode;
    }

    /**
     * Convenience overload using int codigoImpuesto.
     */
    public int resolveSubtaxCode(int codigoImpuesto, int subtaxCode, double tarifa) {
        return resolveSubtaxCode(String.valueOf(codigoImpuesto), subtaxCode, tarifa);
    }
}
