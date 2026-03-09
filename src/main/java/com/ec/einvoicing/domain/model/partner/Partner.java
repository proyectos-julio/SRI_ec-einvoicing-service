package com.ec.einvoicing.domain.model.partner;

/**
 * Partner entity with Ecuador-specific fields.
 */
public class Partner {
    private String vat;
    private String name;
    private String address;
    private String email;
    private String phone;
    private IdentificationType identificationType;
    private String countryCode;
    private boolean relatedParty;
    private String supplierIdentificationTypeCode; // 01 (persona natural) or 02 (sociedad)

    public Partner() {
    }

    // Getters and Setters
    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public IdentificationType getIdentificationType() {
        return identificationType;
    }

    public void setIdentificationType(IdentificationType identificationType) {
        this.identificationType = identificationType;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public boolean isRelatedParty() {
        return relatedParty;
    }

    public void setRelatedParty(boolean relatedParty) {
        this.relatedParty = relatedParty;
    }

    /**
     * Returns "01" for natural person, "02" for company (based on 3rd digit of
     * RUC).
     * Ported from Odoo _get_l10n_ec_edi_supplier_identification_type_code.
     */
    public String getSupplierIdentificationTypeCode() {
        if (supplierIdentificationTypeCode != null)
            return supplierIdentificationTypeCode;
        if (vat != null && vat.length() >= 3) {
            char thirdDigit = vat.charAt(2);
            return (thirdDigit == '6' || thirdDigit == '9') ? "02" : "01";
        }
        return "01";
    }

    public void setSupplierIdentificationTypeCode(String code) {
        this.supplierIdentificationTypeCode = code;
    }

    public boolean isFinalConsumer() {
        return vat != null && vat.length() == 13 && vat.chars().allMatch(c -> c == '9');
    }

    public boolean isForeign() {
        return countryCode != null && !"EC".equals(countryCode);
    }

    /**
     * Get SRI code for partner in electronic documents (Table 6).
     */
    public String getSriCode() {
        if (identificationType != null)
            return identificationType.getSriCode();
        if (isFinalConsumer())
            return IdentificationType.FINAL_CONSUMER.getSriCode();
        if (isForeign())
            return IdentificationType.FOREIGN.getSriCode();
        return IdentificationType.RUC.getSriCode();
    }
}
