package com.ec.einvoicing.domain.model.authorization;

/**
 * Value object representing an SRI access key (clave de acceso).
 * 49-digit string: date(8) + docType(2) + RUC(13) + env(1) + entity(3) +
 * emission(3) + sequential(9) + filler(8) + emissionType(1) + checkDigit(1)
 */
public class AccessKey {
    private final String value;

    public AccessKey(String value) {
        if (value == null || value.length() != 49) {
            throw new IllegalArgumentException(
                    "Access key must be exactly 49 digits, got: " + (value == null ? "null" : value.length()));
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public String getDate() {
        return value.substring(0, 8);
    }

    public String getDocumentCode() {
        return value.substring(8, 10);
    }

    public String getRuc() {
        return value.substring(10, 23);
    }

    public String getEnvironment() {
        return value.substring(23, 24);
    }

    public String getEntity() {
        return value.substring(24, 27);
    }

    public String getEmission() {
        return value.substring(27, 30);
    }

    public String getSequential() {
        return value.substring(30, 39);
    }

    public String getFiller() {
        return value.substring(39, 47);
    }

    public String getEmissionType() {
        return value.substring(47, 48);
    }

    public String getCheckDigit() {
        return value.substring(48, 49);
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        return value.equals(((AccessKey) o).value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
