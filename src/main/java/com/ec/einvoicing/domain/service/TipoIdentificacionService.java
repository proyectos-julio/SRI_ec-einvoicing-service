package com.ec.einvoicing.domain.service;

import com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.TipoIdentificacionEntity;
import com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.TipoIdentificacionRepository;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/**
 * Validates buyer/subject identification numbers against SRI rules
 * loaded from the tipo_identificacion table.
 */
@ApplicationScoped
public class TipoIdentificacionService {

    private static final Logger LOG = Logger.getLogger(TipoIdentificacionService.class);

    @Inject
    TipoIdentificacionRepository repository;

    private final CopyOnWriteArrayList<TipoIdentificacionEntity> cache = new CopyOnWriteArrayList<>();

    @PostConstruct
    void init() {
        reloadCache();
    }

    public void reloadCache() {
        List<TipoIdentificacionEntity> all = repository.listAll();
        cache.clear();
        cache.addAll(all);
        LOG.infof("Loaded %d tipo_identificacion entries into cache", cache.size());
    }

    public List<TipoIdentificacionEntity> getAll() {
        return List.copyOf(cache);
    }

    /**
     * Maps the proto IdentificationType enum value to the SRI code string.
     * Proto: RUC=0, CEDULA=1, PASSPORT=2, FOREIGN=3, FINAL_CONSUMER=4
     * SRI: 04, 05, 06, 08, 07
     */
    public String mapProtoToCodigoSri(int protoValue) {
        switch (protoValue) {
            case 0:
                return "04"; // RUC
            case 1:
                return "05"; // CEDULA
            case 2:
                return "06"; // PASSPORT
            case 3:
                return "08"; // FOREIGN (Id. del Exterior)
            case 4:
                return "07"; // FINAL_CONSUMER (Consumidor Final)
            default:
                return "05"; // Default to Cédula
        }
    }

    /**
     * Validates an identification number against the SRI rules.
     *
     * @param codigoSri the SRI code (04, 05, 06, 07, 08)
     * @param numero    the identification number to validate
     * @return null if valid, or an error message string if invalid
     */
    public String validateIdentificacion(String codigoSri, String numero) {
        if (numero == null || numero.trim().isEmpty()) {
            return "Número de identificación es requerido";
        }
        numero = numero.trim();

        TipoIdentificacionEntity tipo = null;
        for (TipoIdentificacionEntity t : cache) {
            if (t.codigoSri.equals(codigoSri) && Boolean.TRUE.equals(t.activo)) {
                tipo = t;
                break;
            }
        }

        if (tipo == null) {
            return "Tipo de identificación SRI desconocido: " + codigoSri;
        }

        // Check fixed value (consumidor final)
        if (tipo.valorFijo != null && !tipo.valorFijo.isEmpty()) {
            if (!tipo.valorFijo.equals(numero)) {
                return String.format("Para %s la identificación debe ser %s", tipo.descripcion, tipo.valorFijo);
            }
            return null; // Valid
        }

        // Check length
        if (numero.length() < tipo.longitudMin || numero.length() > tipo.longitudMax) {
            return String.format("%s debe tener entre %d y %d caracteres (tiene %d)",
                    tipo.descripcion, tipo.longitudMin, tipo.longitudMax, numero.length());
        }

        // Check only-numbers rule
        if (Boolean.TRUE.equals(tipo.soloNumeros) && !numero.matches("^[0-9]+$")) {
            return String.format("%s solo permite dígitos numéricos", tipo.descripcion);
        }

        // Check regex pattern
        if (!Pattern.matches(tipo.patronRegex, numero)) {
            return String.format("Identificación '%s' no cumple el formato de %s", numero, tipo.descripcion);
        }

        return null; // Valid
    }

    /**
     * Convenience: validate using proto enum value directly.
     */
    public String validateIdentificacion(int protoTypeValue, String numero) {
        return validateIdentificacion(mapProtoToCodigoSri(protoTypeValue), numero);
    }
}
