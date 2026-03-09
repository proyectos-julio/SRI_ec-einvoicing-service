package com.ec.einvoicing.domain.service;

import com.ec.einvoicing.domain.model.authorization.AccessKey;
import com.ec.einvoicing.domain.model.document.DocumentType;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * Generates SRI access keys (clave de acceso) for electronic documents.
 * Ported from Odoo _l10n_ec_set_authorization_number.
 *
 * Format: date(8) + docType(2) + RUC(13) + env(1) + entity(3) + emission(3) +
 * sequential(9) + filler(8) + emissionType(1) + checkDigit(1) = 49 digits
 */
@ApplicationScoped
public class AccessKeyGenerator {

    private static final String DEFAULT_FILLER = "31215214";
    private static final String EMISSION_TYPE_NORMAL = "1";

    /**
     * Generates a 49-digit SRI access key.
     *
     * @param date         date in format ddMMyyyy
     * @param documentType the document type
     * @param ruc          company RUC (13 digits)
     * @param production   true for production, false for test
     * @param entity       entity code (3 digits, e.g., "001")
     * @param emission     emission point (3 digits, e.g., "001")
     * @param sequential   document sequential (up to 9 digits)
     * @return the generated AccessKey
     */
    public AccessKey generate(String date, DocumentType documentType, String ruc,
            boolean production, String entity, String emission,
            String sequential) {
        return generate(date, documentType.getCode(), ruc, production, entity, emission, sequential);
    }

    /**
     * Generates a 49-digit SRI access key using raw document code.
     */
    public AccessKey generate(String date, String documentCode, String ruc,
            boolean production, String entity, String emission,
            String sequential) {
        // Validate inputs
        if (date == null || date.length() != 8) {
            throw new IllegalArgumentException("Date must be 8 digits (ddMMyyyy), got: " + date);
        }
        if (documentCode == null || documentCode.length() != 2) {
            throw new IllegalArgumentException("Document code must be 2 digits, got: " + documentCode);
        }
        if (ruc == null || ruc.length() != 13) {
            throw new IllegalArgumentException("RUC must be 13 digits, got: " + ruc);
        }

        String environment = production ? "2" : "1";
        String paddedEntity = padLeft(entity, 3, '0');
        String paddedEmission = padLeft(emission, 3, '0');
        String paddedSequential = padLeft(sequential, 9, '0');

        String keyWithoutCheckDigit = date
                + documentCode
                + ruc
                + environment
                + paddedEntity
                + paddedEmission
                + paddedSequential
                + DEFAULT_FILLER
                + EMISSION_TYPE_NORMAL;

        int checkDigit = CheckDigitCalculator.calculate(keyWithoutCheckDigit);
        return new AccessKey(keyWithoutCheckDigit + checkDigit);
    }

    private static String padLeft(String s, int length, char pad) {
        if (s == null)
            s = "";
        while (s.length() < length) {
            s = pad + s;
        }
        return s.length() > length ? s.substring(s.length() - length) : s;
    }
}
