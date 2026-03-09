package com.ec.einvoicing.domain.port.out;

/**
 * Outbound port for XML generation.
 */
public interface XmlGeneratorPort {

    /**
     * Generates XML for an electronic document.
     *
     * @param documentData document data object (type varies per document)
     * @return XML string
     */
    String generateXml(Object documentData);
}
