package com.ec.einvoicing.domain.model.authorization;

/**
 * SRI Environment enum.
 */
public enum SriEnvironment {
    TEST("1"),
    PRODUCTION("2");

    private final String code;

    SriEnvironment(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
