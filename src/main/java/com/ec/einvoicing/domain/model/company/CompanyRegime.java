package com.ec.einvoicing.domain.model.company;

/**
 * Company regime for SRI.
 */
public enum CompanyRegime {
    REGULAR("regular"),
    RIMPE("rimpe");

    private final String value;

    CompanyRegime(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
