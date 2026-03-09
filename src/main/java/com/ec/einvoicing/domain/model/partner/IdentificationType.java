package com.ec.einvoicing.domain.model.partner;

/**
 * Partner identification type for SRI documents.
 * Based on SRI Table 6 specification.
 */
public enum IdentificationType {
    RUC("04"),
    CEDULA("05"),
    PASSPORT("06"),
    FINAL_CONSUMER("07"),
    FOREIGN("08");

    private final String sriCode;

    IdentificationType(String sriCode) {
        this.sriCode = sriCode;
    }

    public String getSriCode() {
        return sriCode;
    }

    public static IdentificationType fromSriCode(String code) {
        for (IdentificationType it : values()) {
            if (it.sriCode.equals(code))
                return it;
        }
        throw new IllegalArgumentException("Unknown SRI identification code: " + code);
    }
}
