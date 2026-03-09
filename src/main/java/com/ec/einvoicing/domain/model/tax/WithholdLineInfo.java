package com.ec.einvoicing.domain.model.tax;

import java.math.BigDecimal;

/**
 * Represents a withhold line within a withhold document.
 */
public class WithholdLineInfo {
    private int taxTypeCode; // 1=renta, 2=IVA
    private String taxCode; // withhold tax code
    private String taxReportCode; // code for ATS report
    private BigDecimal baseAmount;
    private BigDecimal rate;
    private BigDecimal withheldAmount;

    public WithholdLineInfo() {
    }

    public WithholdLineInfo(int taxTypeCode, String taxCode, BigDecimal baseAmount,
            BigDecimal rate, BigDecimal withheldAmount) {
        this.taxTypeCode = taxTypeCode;
        this.taxCode = taxCode;
        this.baseAmount = baseAmount;
        this.rate = rate;
        this.withheldAmount = withheldAmount;
    }

    // Getters and setters
    public int getTaxTypeCode() {
        return taxTypeCode;
    }

    public void setTaxTypeCode(int taxTypeCode) {
        this.taxTypeCode = taxTypeCode;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public String getTaxReportCode() {
        return taxReportCode;
    }

    public void setTaxReportCode(String taxReportCode) {
        this.taxReportCode = taxReportCode;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(BigDecimal baseAmount) {
        this.baseAmount = baseAmount;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getWithheldAmount() {
        return withheldAmount;
    }

    public void setWithheldAmount(BigDecimal withheldAmount) {
        this.withheldAmount = withheldAmount;
    }
}
