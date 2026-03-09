package com.ec.einvoicing.domain.port.out;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de documentos electrónicos.
 * Define las operaciones de acceso a datos para documentos SRI.
 */
public interface DocumentoPersistencePort {

    /**
     * Datos mínimos para persistir un documento.
     */
    record DocumentoData(
            Long empresaId,
            String tipoDocumento,
            String claveAcceso,
            String secuencial,
            LocalDate fechaEmision,
            String rucReceptor,
            String razonSocialReceptor,
            String tipoIdentificacionReceptor,
            String emailReceptor,
            java.math.BigDecimal subtotalSinImpuestos,
            java.math.BigDecimal totalDescuento,
            java.math.BigDecimal importeTotal,
            boolean ambienteProduccion,
            String infoAdicionalJson) {
    }

    /**
     * Datos de archivo XML/PDF.
     */
    record ArchivoData(
            String xmlGenerado,
            String xmlFirmado,
            String xmlAutorizacion,
            byte[] pdfRide) {
    }

    /**
     * Datos de error del SRI.
     */
    record ErrorData(
            String tipoError,
            String codigoError,
            String mensajeError,
            String detalleErrorJson,
            String respuestaSriXml) {
    }

    /**
     * Datos de log de proceso.
     */
    record ProcesoLogData(
            String accion,
            String resultado,
            String requestDataJson,
            String responseDataJson,
            Integer duracionMs) {
    }

    /**
     * Persiste un nuevo documento electrónico.
     * 
     * @return ID del documento persistido
     */
    Long saveDocumento(DocumentoData data);

    /**
     * Actualiza el estado de un documento.
     */
    void updateEstado(Long documentoId, String nuevoEstado);

    /**
     * Actualiza la autorización de un documento.
     */
    void updateAutorizacion(Long documentoId, String numeroAutorizacion, String fechaAutorizacion);

    /**
     * Almacena los archivos XML/PDF del documento.
     */
    void saveArchivos(Long documentoId, ArchivoData archivos);

    /**
     * Registra un error del SRI.
     */
    void saveError(Long documentoId, ErrorData error);

    /**
     * Registra un paso del proceso.
     */
    void saveProcesoLog(Long documentoId, ProcesoLogData log);

    /**
     * Busca documento por clave de acceso.
     */
    Optional<Long> findIdByClaveAcceso(String claveAcceso);

    /**
     * Lista documentos por empresa y tipo.
     */
    List<Long> findByEmpresaAndTipo(Long empresaId, String tipoDocumento);
}
