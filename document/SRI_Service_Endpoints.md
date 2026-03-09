# SRI Service gRPC Endpoints Documentation

This document lists all gRPC endpoints available in the `EcInvoicingService` and their required parameters.

## Service: `EcInvoicingService`

### 1. GenerateInvoice (Factura)
**Method**: `GenerateInvoice`
**Description**: Generates, signs, sends, and authorizes a Factura (01).
**Request**: `InvoiceRequest`
**Parameters**:
- `company` (CompanyInfo): Information about the issuing company.
- `emission_point` (EmissionPoint): Information about the emission point.
- `buyer` (PartnerInfo): Information about the buyer/client.
- `invoice_date` (string): Date of issue (dd/MM/yyyy).
- `sequential` (string): Sequential number (up to 9 digits).
- `lines` (repeated DocumentLine): List of invoice items.
- `tax_totals` (repeated TaxLine): Summary of taxes.
- `payments` (repeated PaymentInfo): Payment methods and terms.
- `total_without_tax` (double): Subtotal without tax.
- `total_discount` (double): Total discount amount.
- `total_amount` (double): Total invoice amount including taxes (Importe Total).
- `additional_info` (repeated AdditionalInfo): Extra information fields.
- `reimbursements` (repeated ReimbursementLine): Reimbursement details (if applicable).
- `certificate` (CertificateInfo): Digital signature certificate details.
- `send_to_sri` (bool): If true, sends to SRI for authorization; otherwise only generates signed XML.

### 2. GenerateCreditNote (Nota de Crédito)
**Method**: `GenerateCreditNote`
**Description**: Generates, signs, sends, and authorizes a Nota de Crédito (04).
**Request**: `CreditNoteRequest`
**Parameters**:
- `company` (CompanyInfo): Issuing company info.
- `emission_point` (EmissionPoint): Emission point info.
- `buyer` (PartnerInfo): Buyer info.
- `issue_date` (string): Date of issue.
- `sequential` (string): Sequential number.
- `modified_document_code` (string): Code of the document being modified (e.g., "01").
- `modified_document_number` (string): Number of the modified document (15 digits).
- `modified_document_date` (string): Date of the modified document.
- `reason` (string): Reason for the modification.
- `lines` (repeated DocumentLine): Items being returned/modified.
- `tax_totals` (repeated TaxLine): Tax summary.
- `total_without_tax` (double): Subtotal.
- `modification_value` (double): Total modification value.
- `additional_info` (repeated AdditionalInfo): Extra info.
- `certificate` (CertificateInfo): Signature certificate.
- `send_to_sri` (bool): Send to SRI flag.

### 3. GenerateDebitNote (Nota de Débito)
**Method**: `GenerateDebitNote`
**Description**: Generates, signs, sends, and authorizes a Nota de Débito (05).
**Request**: `DebitNoteRequest`
**Parameters**:
- `company` (CompanyInfo): Issuing company info.
- `emission_point` (EmissionPoint): Emission point info.
- `buyer` (PartnerInfo): Buyer info.
- `issue_date` (string): Date of issue.
- `sequential` (string): Sequential number.
- `modified_document_code` (string): Code of modified document.
- `modified_document_number` (string): Number of modified document.
- `modified_document_date` (string): Date of modified document.
- `reasons` (repeated DebitReason): List of reasons for the debit.
- `tax_totals` (repeated TaxLine): Tax summary.
- `payments` (repeated PaymentInfo): Payment info.
- `total_without_tax` (double): Subtotal.
- `total_value` (double): Total value (Valor Total).
- `additional_info` (repeated AdditionalInfo): Extra info.
- `certificate` (CertificateInfo): Signature certificate.
- `send_to_sri` (bool): Send to SRI flag.

### 4. GeneratePurchaseLiquidation (Liquidación de Compra)
**Method**: `GeneratePurchaseLiquidation`
**Description**: Generates, signs, sends, and authorizes a Liquidación de Compra (03).
**Request**: `PurchaseLiquidationRequest`
**Parameters**:
- `company` (CompanyInfo): Issuing company info.
- `emission_point` (EmissionPoint): Emission point info.
- `supplier` (PartnerInfo): Supplier info (from whom goods/services are purchased).
- `issue_date` (string): Date of issue.
- `sequential` (string): Sequential number.
- `lines` (repeated DocumentLine): Items purchased.
- `tax_totals` (repeated TaxLine): Tax summary.
- `payments` (repeated PaymentInfo): Payment info.
- `total_without_tax` (double): Subtotal.
- `total_discount` (double): Total discount.
- `total_amount` (double): Total amount.
- `additional_info` (repeated AdditionalInfo): Extra info.
- `reimbursements` (repeated ReimbursementLine): Reimbursements.
- `certificate` (CertificateInfo): Signature certificate.
- `send_to_sri` (bool): Send to SRI flag.

### 5. GenerateWithhold (Comprobante de Retención)
**Method**: `GenerateWithhold`
**Description**: Generates, signs, sends, and authorizes a Comprobante de Retención (07).
**Request**: `WithholdRequest`
**Parameters**:
- `company` (CompanyInfo): Issuing company info.
- `emission_point` (EmissionPoint): Emission point info.
- `subject` (PartnerInfo): Subject being withheld (Sujeto Retenido).
- `issue_date` (string): Date of issue.
- `sequential` (string): Sequential number.
- `fiscal_period` (string): Fiscal period (MM/yyyy).
- `tax_support_details` (repeated TaxSupportDetail): Details of the support document (factura) and withholdings applied.
- `additional_info` (repeated AdditionalInfo): Extra info.
- `certificate` (CertificateInfo): Signature certificate.
- `send_to_sri` (bool): Send to SRI flag.
- `foreign_data` (ForeignData): Data for foreign subjects (optional).

### 6. CheckAuthorization
**Method**: `CheckAuthorization`
**Description**: Checks the authorization status of a previously sent document.
**Request**: `AuthorizationRequest`
**Parameters**:
- `access_key` (string): The 49-digit access key of the document.
- `production_environment` (bool): True for production, false for test environment.

### 7. CancelDocument
**Method**: `CancelDocument`
**Description**: Cancels a document (verifies it is no longer authorized/valid). *Note: SRI does not have a direct cancellation API; this usually updates local state or checks status.*
**Request**: `CancelRequest`
**Parameters**:
- `access_key` (string): Access key of the document.
- `production_environment` (bool): Environment.

### 8. GenerateAccessKey
**Method**: `GenerateAccessKey`
**Description**: Generates a valid access key modulo 11 check digit without creating XML.
**Request**: `AccessKeyRequest`
**Parameters**:
- `date` (string): Issue date (ddMMyyyy).
- `document_code` (string): Document type code (01, 03, 04, 05, 07).
- `ruc` (string): Issuer RUC.
- `production` (bool): Environment type.
- `entity` (string): Entity/establishment code (3 digits).
- `emission` (string): Emission point code (3 digits).
- `sequential` (string): Sequential number (9 digits).

### 9. GenerateSignedXml
**Method**: `GenerateSignedXml`
**Description**: Only generates and signs the XML without sending it to SRI.
**Request**: `GenerateSignedXmlRequest`
**Parameters**:
- `document` (oneof): One of the document requests (`invoice`, `credit_note`, `debit_note`, `purchase_liquidation`, `withhold`).

### 10. SaveCompany
**Method**: `SaveCompany`
**Description**: Saves or updates the company configuration including contact info and emission points in the database.
**Request**: `SaveCompanyRequest`
**Parameters**:
- `id` (int64): Optional; ID of the company if updating by ID.
- `ruc` (string): RUC number of the company. 
- `razon_social` (string): Company legal name.
- `nombre_comercial` (string): Commercial name.
- `direccion_matriz` (string): Main physical address.
- `direccion_establecimiento` (string): Address of the specific establishment.
- `cod_establecimiento` (string): Establishment code (e.g., "001").
- `punto_emision` (string): Emission point code (e.g., "001").
- `obligado_contabilidad` (int32): `1` if forced to keep accounting, `0` otherwise.
- `contribuyente_especial` (string): Special taxpayer resolution number (optional).
- `ambiente` (string): `TEST` or `PRODUCTION`.
- `tipo_emision` (string): Emission type (usually `1`).
- `regimen_microempresa` (string): Company regime (e.g. `REGULAR` or `RIMPE`).
- `email` (string): Contact email for the company.
- `telefono` (string): Contact phone number.

### 11. UploadCertificate
**Method**: `UploadCertificate`
**Description**: Uploads and saves the `.p12` digital certificate for a specific company RUC, invalidating any previous certificates for that company.
**Request**: `UploadCertificateRequest`
**Parameters**:
- `ruc` (string): RUC number of the company. Required.
- `file_name` (string): Name or alias for the uploaded `.p12` file.
- `p12_data` (bytes): Binary content of the `.p12` keystore file.
- `password` (string): Password required to open the `.p12` keystore.
- `key_alias` (string): Optional; specific key alias within the keystore to use.

---

## Data Types (Messages)

### CompanyInfo
- `ruc` (string): RUC number.
- `legal_name` (string): Razón Sol.
- `commercial_name` (string): Nombre Comercial.
- `main_address` (string): Dirección Matriz.
- `production_environment` (bool): Environment flag.
- `special_taxpayer_number` (string): Resolution number (optional).
- `withhold_agent_number` (string): Resolution number (optional).
- `forced_accounting` (bool): Obligado a llevar contabilidad.
- `regime` (CompanyRegime): 0=REGULAR, 1=RIMPE.

### EmissionPoint
- `entity` (string): Establishment code (e.g., "001").
- `emission` (string): Emission point code (e.g., "001").
- `emission_address` (string): Address.

### PartnerInfo (Buyer/Supplier/Subject)
- `vat` (string): ID number (RUC/Cedula).
- `name` (string): Name/Social Reason.
- `address` (string): Address.
- `email` (string): Email.
- `phone` (string): Phone.
- `identification_type` (IdentificationType): 0=RUC, 1=CEDULA, 2=PASSPORT, 3=FOREIGN, 4=FINAL_CONSUMER.
- `country_code` (string): ISO country code (if foreign).
- `related_party` (bool): Parte Relacionada (only for some docs).

### DocumentLine
- `product_code` (string): Internal code.
- `auxiliary_code` (string): Auxiliary code.
- `description` (string): Description.
- `quantity` (double): Quantity.
- `unit_price` (double): Unit price.
- `discount` (double): Discount amount.
- `total_without_tax` (double): Subtotal (price * qty - discount).
- `taxes` (repeated TaxLine): Taxes applicable to this line.

### TaxLine
- `tax_group_code` (TaxGroupCode): 0=IVA, 1=ICE, 2=IRBPNR.
- `subtax_code` (int32): Percentage code (e.g., 2 for IVA 12%).
- `rate` (double): Tax rate (e.g., 12.0).
- `base_amount` (double): Taxable base.
- `tax_amount` (double): Calculated tax amount.

### PaymentInfo
- `payment_method_code` (string): SRI code (e.g., "01" Sin utilización del sistema financiero).
- `amount` (double): Amount.
- `term_days` (int32): Days for payment.
- `time_unit` (string): Unit ("dias").

### CertificateInfo
- `pkcs12_data` (bytes): The .p12 file content.
- `password` (string): Password for the p12 file.
- `key_alias` (string): (Optional) Alias of the key to use.

### AdditionalInfo
- `name` (string): Field name.
- `value` (string): Field value.
