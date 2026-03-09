package com.ec.einvoicing.domain.model.company;

/**
 * Company entity with SRI-relevant fields.
 * Ported from Odoo res_company.py l10n_ec_edi fields.
 */
public class Company {
    private String ruc;
    private String legalName;
    private String commercialName;
    private String mainAddress;
    private boolean productionEnvironment;
    private String specialTaxpayerNumber;
    private String withholdAgentNumber;
    private boolean forcedAccounting;
    private CompanyRegime regime;

    public Company() {
        this.regime = CompanyRegime.REGULAR;
        this.forcedAccounting = true;
    }

    // Getters and Setters
    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getLegalName() {
        return legalName;
    }

    public void setLegalName(String legalName) {
        this.legalName = legalName;
    }

    public String getCommercialName() {
        return commercialName;
    }

    public void setCommercialName(String commercialName) {
        this.commercialName = commercialName;
    }

    public String getMainAddress() {
        return mainAddress;
    }

    public void setMainAddress(String mainAddress) {
        this.mainAddress = mainAddress;
    }

    public boolean isProductionEnvironment() {
        return productionEnvironment;
    }

    public void setProductionEnvironment(boolean productionEnvironment) {
        this.productionEnvironment = productionEnvironment;
    }

    public String getSpecialTaxpayerNumber() {
        return specialTaxpayerNumber;
    }

    public void setSpecialTaxpayerNumber(String specialTaxpayerNumber) {
        this.specialTaxpayerNumber = specialTaxpayerNumber;
    }

    public String getWithholdAgentNumber() {
        return withholdAgentNumber;
    }

    public void setWithholdAgentNumber(String withholdAgentNumber) {
        this.withholdAgentNumber = withholdAgentNumber;
    }

    public boolean isForcedAccounting() {
        return forcedAccounting;
    }

    public void setForcedAccounting(boolean forcedAccounting) {
        this.forcedAccounting = forcedAccounting;
    }

    public CompanyRegime getRegime() {
        return regime;
    }

    public void setRegime(CompanyRegime regime) {
        this.regime = regime;
    }

    public String getEnvironmentCode() {
        return productionEnvironment ? "2" : "1";
    }
}
