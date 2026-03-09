package com.ec.einvoicing.domain.model.tax;

import java.math.BigDecimal;

/**
 * Represents a tax line for Ecuador electronic documents.
 */
public class TaxInfo {
    private int taxGroupCode; // 2=IVA, 3=ICE, 5=IRBPNR
    private int subtaxCode; // percentage code per SRI table
    private BigDecimal rate;
    private BigDecimal baseAmount;
    private BigDecimal taxAmount;

    public TaxInfo() {
    }

    public TaxInfo(int taxGroupCode, int subtaxCode, BigDecimal rate,
            BigDecimal baseAmount, BigDecimal taxAmount) {
        this.taxGroupCode = taxGroupCode;
        this.subtaxCode = subtaxCode;
        this.rate = rate;
        this.baseAmount = baseAmount;
        this.taxAmount = taxAmount;
    }

    // Getters and setters
    public int getTaxGroupCode() {
        return taxGroupCode;
    }

    public void setTaxGroupCode(int taxGroupCode) {
        this.taxGroupCode = taxGroupCode;
    }

    public int getSubtaxCode() {
        return subtaxCode;
    }

    public void setSubtaxCode(int subtaxCode) {
        this.subtaxCode = subtaxCode;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(BigDecimal baseAmount) {
        this.baseAmount = baseAmount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }
}
