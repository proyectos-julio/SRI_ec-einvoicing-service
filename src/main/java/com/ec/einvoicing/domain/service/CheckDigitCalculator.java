package com.ec.einvoicing.domain.service;

/**
 * Calculates the SRI modulo 11 check digit for access keys.
 * Ported from Odoo _l10n_ec_get_check_digit.
 */
public class CheckDigitCalculator {

    /**
     * Computes the check digit using Ecuador's SRI modulo 11 algorithm.
     *
     * @param key the 48-character numeric string (without check digit)
     * @return the check digit (0-9)
     */
    public static int calculate(String key) {
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("Key cannot be null or empty");
        }

        int sumTotal = 0;
        for (int i = 0; i < key.length(); i++) {
            int digit = Character.getNumericValue(key.charAt(key.length() - 1 - i));
            int multiplier = (i % 6) + 2;
            sumTotal += digit * multiplier;
        }

        int sumCheck = 11 - (sumTotal % 11);
        if (sumCheck >= 10) {
            sumCheck = 11 - sumCheck;
        }
        return sumCheck;
    }
}
