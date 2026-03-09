package com.ec.einvoicing.domain.port.out;

import com.ec.einvoicing.domain.model.company.Company;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de empresas.
 * Define las operaciones de acceso a datos para la entidad Empresa.
 */
public interface EmpresaPersistencePort {

    /**
     * Busca una empresa por su RUC.
     */
    Optional<Company> findByRuc(String ruc);

    /**
     * Lista todas las empresas activas.
     */
    List<Company> findActivas();

    /**
     * Persiste o actualiza una empresa.
     */
    Company save(Company company);

    /**
     * Obtiene los bytes del certificado P12 activo de la empresa.
     */
    Optional<byte[]> getCertificadoActivoP12(String ruc);

    /**
     * Obtiene el password del certificado activo de la empresa.
     */
    Optional<String> getCertificadoActivoPassword(String ruc);

    /**
     * Obtiene el alias del certificado activo de la empresa.
     */
    Optional<String> getCertificadoActivoAlias(String ruc);
}
