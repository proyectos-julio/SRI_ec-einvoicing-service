package com.ec.einvoicing.domain.model.document;

/**
 * Enum representing Ecuador SRI document types with their official codes.
 */
public enum DocumentType {
    INVOICE("01", "factura", "2.1.0"),
    PURCHASE_LIQUIDATION("03", "liquidacionCompra", "1.1.0"),
    CREDIT_NOTE("04", "notaCredito", "1.1.0"),
    DEBIT_NOTE("05", "notaDebito", "1.0.0"),
    WITHHOLD("07", "comprobanteRetencion", "2.0.0");

    private final String code;
    private final String xmlRootTag;
    private final String version;

    DocumentType(String code, String xmlRootTag, String version) {
        this.code = code;
        this.xmlRootTag = xmlRootTag;
        this.version = version;
    }

    public String getCode() {
        return code;
    }

    public String getXmlRootTag() {
        return xmlRootTag;
    }

    public String getVersion() {
        return version;
    }

    public static DocumentType fromCode(String code) {
        for (DocumentType dt : values()) {
            if (dt.code.equals(code))
                return dt;
        }
        throw new IllegalArgumentException("Unknown document type code: " + code);
    }
}
