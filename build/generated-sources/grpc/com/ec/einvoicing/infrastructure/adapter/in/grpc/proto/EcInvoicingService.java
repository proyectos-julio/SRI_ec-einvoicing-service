package com.ec.einvoicing.infrastructure.adapter.in.grpc.proto;

import io.quarkus.grpc.MutinyService;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ec_einvoicing.proto")
public interface EcInvoicingService extends MutinyService {

    /**
     * <pre>
     *  Generate, sign, send and authorize a Factura (01)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request);

    /**
     * <pre>
     *  Generate, sign, send and authorize a Nota de Crédito (04)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request);

    /**
     * <pre>
     *  Generate, sign, send and authorize a Nota de Débito (05)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request);

    /**
     * <pre>
     *  Generate, sign, send and authorize a Liquidación de Compra (03)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request);

    /**
     * <pre>
     *  Generate, sign, send and authorize a Comprobante de Retención (07)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request);

    /**
     * <pre>
     *  Check authorization status of a previously sent document
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request);

    /**
     * <pre>
     *  Cancel a document (verify it&#39;s no longer authorized)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request);

    /**
     * <pre>
     *  Batch process pending documents (check authorization with SRI)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request);

    /**
     * <pre>
     *  Generate access key only (without sending to SRI)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request);

    /**
     * <pre>
     *  Only generate and sign XML (without sending to SRI)
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request);

    /**
     * <pre>
     *  Save or update company configuration
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request);

    /**
     * <pre>
     *  Upload PCKS12 (.p12) digital certificate for a company
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request);

    /**
     * <pre>
     *  ==================== Emission Point Configuration ====================
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request);

    /**
     * <pre>
     *  Get company info by device ID
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request);

    /**
     * <pre>
     *  ==================== Products CRUD ====================
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request);

    /**
     * <pre>
     *  ==================== Clients CRUD ====================
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request);

    /**
     * <pre>
     *  ==================== Client Prices CRUD ====================
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request);

    /**
     * <pre>
     *  ==================== Invoices Query ====================
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request);

    /**
     * <pre>
     *  ==================== Tax Rates (tarifa_impuesto) ====================
     * </pre>
     */
    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request);

    io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request);
}
