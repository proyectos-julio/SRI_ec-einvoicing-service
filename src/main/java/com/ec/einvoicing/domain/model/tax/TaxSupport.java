package com.ec.einvoicing.domain.model.tax;

/**
 * Tax support codes per SRI Table 5 (ATS).
 * Ported from Odoo L10N_EC_TAXSUPPORTS.
 */
public enum TaxSupport {
    TAX_CREDIT_VAT("01", "Tax credit for VAT declaration"),
    COST_EXPENSE_IR("02", "Cost or Expense for IR declaration"),
    FIXED_ASSET_TAX_CREDIT("03", "Fixed Asset - Tax Credit for VAT return"),
    FIXED_ASSET_COST_EXPENSE("04", "Fixed Asset - Cost or Expense for IR declaration"),
    TRAVEL_EXPENSES("05", "Settlement of travel, lodging and food expenses"),
    INVENTORY_TAX_CREDIT("06", "Inventory - Tax Credit for VAT return"),
    INVENTORY_COST_EXPENSE("07", "Inventory - Cost or Expense for IR declaration"),
    REIMBURSEMENT_INTERMEDIARY("08", "Amount paid to request Expense Reimbursement"),
    CLAIMS_REIMBURSEMENT("09", "Claims Reimbursement"),
    DIVIDENDS("10", "Distribution of Dividends, Benefits or Profits"),
    DIGITAL_SERVICES("15", "Payments for digital services"),
    SPECIAL_CASES("00", "Special cases");

    private final String code;
    private final String description;

    TaxSupport(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static TaxSupport fromCode(String code) {
        for (TaxSupport ts : values()) {
            if (ts.code.equals(code))
                return ts;
        }
        throw new IllegalArgumentException("Unknown tax support code: " + code);
    }
}
