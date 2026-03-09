package com.ec.einvoicing.domain.model.authorization;

import java.util.ArrayList;
import java.util.List;

/**
 * Result of SRI authorization process.
 */
public class AuthorizationResult {
    private String state; // AUTORIZADO, EN PROCESO, NO AUTORIZADO
    private String authorizationNumber;
    private String authorizationDate;
    private List<String> errors;
    private List<String> warnings;
    private String signedXml;
    private String authorizationXml;

    public AuthorizationResult() {
        this.errors = new ArrayList<>();
        this.warnings = new ArrayList<>();
    }

    public boolean isSuccess() {
        return errors.isEmpty() && "AUTORIZADO".equals(state);
    }

    public boolean isPending() {
        return "EN PROCESO".equals(state);
    }

    // Getters and Setters
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getAuthorizationNumber() {
        return authorizationNumber;
    }

    public void setAuthorizationNumber(String authorizationNumber) {
        this.authorizationNumber = authorizationNumber;
    }

    public String getAuthorizationDate() {
        return authorizationDate;
    }

    public void setAuthorizationDate(String authorizationDate) {
        this.authorizationDate = authorizationDate;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }

    public List<String> getWarnings() {
        return warnings;
    }

    public void setWarnings(List<String> warnings) {
        this.warnings = warnings;
    }

    public String getSignedXml() {
        return signedXml;
    }

    public void setSignedXml(String signedXml) {
        this.signedXml = signedXml;
    }

    public String getAuthorizationXml() {
        return authorizationXml;
    }

    public void setAuthorizationXml(String authorizationXml) {
        this.authorizationXml = authorizationXml;
    }
}
