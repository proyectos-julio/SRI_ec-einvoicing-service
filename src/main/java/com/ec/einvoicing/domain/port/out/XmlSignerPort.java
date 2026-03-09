package com.ec.einvoicing.domain.port.out;

/**
 * Outbound port for XML digital signature (XAdES-BES).
 */
public interface XmlSignerPort {

    /**
     * Signs an XML document using XAdES-BES enveloped signature.
     *
     * @param xml        unsigned XML string
     * @param pkcs12Data PKCS12 keystore bytes
     * @param password   keystore password
     * @param keyAlias   key alias (optional, uses first if null)
     * @return signed XML string
     */
    String signXml(String xml, byte[] pkcs12Data, String password, String keyAlias);
}
