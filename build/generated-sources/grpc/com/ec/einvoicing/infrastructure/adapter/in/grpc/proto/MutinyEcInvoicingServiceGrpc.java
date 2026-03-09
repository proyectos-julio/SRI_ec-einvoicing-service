package com.ec.einvoicing.infrastructure.adapter.in.grpc.proto;

import static com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getServiceDescriptor;
import static io.grpc.stub.ServerCalls.asyncUnaryCall;
import static io.grpc.stub.ServerCalls.asyncServerStreamingCall;
import static io.grpc.stub.ServerCalls.asyncClientStreamingCall;
import static io.grpc.stub.ServerCalls.asyncBidiStreamingCall;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ec_einvoicing.proto")
public final class MutinyEcInvoicingServiceGrpc implements io.quarkus.grpc.MutinyGrpc {

    private MutinyEcInvoicingServiceGrpc() {
    }

    public static MutinyEcInvoicingServiceStub newMutinyStub(io.grpc.Channel channel) {
        return new MutinyEcInvoicingServiceStub(channel);
    }

    public static class MutinyEcInvoicingServiceStub extends io.grpc.stub.AbstractStub<MutinyEcInvoicingServiceStub> implements io.quarkus.grpc.MutinyStub {

        private EcInvoicingServiceGrpc.EcInvoicingServiceStub delegateStub;

        private MutinyEcInvoicingServiceStub(io.grpc.Channel channel) {
            super(channel);
            delegateStub = EcInvoicingServiceGrpc.newStub(channel);
        }

        private MutinyEcInvoicingServiceStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
            delegateStub = EcInvoicingServiceGrpc.newStub(channel).build(channel, callOptions);
        }

        @Override
        protected MutinyEcInvoicingServiceStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new MutinyEcInvoicingServiceStub(channel, callOptions);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Factura (01)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::generateInvoice);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Nota de Crédito (04)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::generateCreditNote);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Nota de Débito (05)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::generateDebitNote);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Liquidación de Compra (03)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::generatePurchaseLiquidation);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Comprobante de Retención (07)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::generateWithhold);
        }

        /**
         * <pre>
         *  Check authorization status of a previously sent document
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::checkAuthorization);
        }

        /**
         * <pre>
         *  Cancel a document (verify it&#39;s no longer authorized)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::cancelDocument);
        }

        /**
         * <pre>
         *  Batch process pending documents (check authorization with SRI)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::processPendingDocuments);
        }

        /**
         * <pre>
         *  Generate access key only (without sending to SRI)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::generateAccessKey);
        }

        /**
         * <pre>
         *  Only generate and sign XML (without sending to SRI)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::generateSignedXml);
        }

        /**
         * <pre>
         *  Save or update company configuration
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::saveCompany);
        }

        /**
         * <pre>
         *  Upload PCKS12 (.p12) digital certificate for a company
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::uploadCertificate);
        }

        /**
         * <pre>
         *  ==================== Emission Point Configuration ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::saveEmissionPoint);
        }

        /**
         * <pre>
         *  Get company info by device ID
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::getCompanyByDevice);
        }

        /**
         * <pre>
         *  ==================== Products CRUD ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::saveProduct);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::getProduct);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::getProductByBarcode);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::listProducts);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::deleteProduct);
        }

        /**
         * <pre>
         *  ==================== Clients CRUD ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::saveClient);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::getClient);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::listClients);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::deleteClient);
        }

        /**
         * <pre>
         *  ==================== Client Prices CRUD ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::setClientProductPrice);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::listPricesByClient);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::removeClientProductPrice);
        }

        /**
         * <pre>
         *  ==================== Invoices Query ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::listInvoicesByDevice);
        }

        /**
         * <pre>
         *  ==================== Tax Rates (tarifa_impuesto) ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::saveTaxRate);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::listTaxRates);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request) {
            return io.quarkus.grpc.stubs.ClientCalls.oneToOne(request, delegateStub::getTaxRateByRate);
        }
    }

    public static abstract class EcInvoicingServiceImplBase implements io.grpc.BindableService {

        private String compression;

        /**
         * Set whether the server will try to use a compressed response.
         *
         * @param compression the compression, e.g {@code gzip}
         */
        public EcInvoicingServiceImplBase withCompression(String compression) {
            this.compression = compression;
            return this;
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Factura (01)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Nota de Crédito (04)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Nota de Débito (05)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Liquidación de Compra (03)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Generate, sign, send and authorize a Comprobante de Retención (07)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Check authorization status of a previously sent document
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Cancel a document (verify it&#39;s no longer authorized)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Batch process pending documents (check authorization with SRI)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Generate access key only (without sending to SRI)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Only generate and sign XML (without sending to SRI)
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Save or update company configuration
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Upload PCKS12 (.p12) digital certificate for a company
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  ==================== Emission Point Configuration ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  Get company info by device ID
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  ==================== Products CRUD ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  ==================== Clients CRUD ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  ==================== Client Prices CRUD ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  ==================== Invoices Query ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        /**
         * <pre>
         *  ==================== Tax Rates (tarifa_impuesto) ====================
         * </pre>
         */
        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }

        @java.lang.Override
        public io.grpc.ServerServiceDefinition bindService() {
            return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor()).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGenerateInvoiceMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(this, METHODID_GENERATE_INVOICE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGenerateCreditNoteMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(this, METHODID_GENERATE_CREDIT_NOTE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGenerateDebitNoteMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(this, METHODID_GENERATE_DEBIT_NOTE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGeneratePurchaseLiquidationMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(this, METHODID_GENERATE_PURCHASE_LIQUIDATION, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGenerateWithholdMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(this, METHODID_GENERATE_WITHHOLD, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getCheckAuthorizationMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse>(this, METHODID_CHECK_AUTHORIZATION, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getCancelDocumentMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse>(this, METHODID_CANCEL_DOCUMENT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getProcessPendingDocumentsMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse>(this, METHODID_PROCESS_PENDING_DOCUMENTS, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGenerateAccessKeyMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse>(this, METHODID_GENERATE_ACCESS_KEY, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGenerateSignedXmlMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse>(this, METHODID_GENERATE_SIGNED_XML, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getSaveCompanyMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse>(this, METHODID_SAVE_COMPANY, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getUploadCertificateMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse>(this, METHODID_UPLOAD_CERTIFICATE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getSaveEmissionPointMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse>(this, METHODID_SAVE_EMISSION_POINT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGetCompanyByDeviceMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse>(this, METHODID_GET_COMPANY_BY_DEVICE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getSaveProductMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse>(this, METHODID_SAVE_PRODUCT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGetProductMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>(this, METHODID_GET_PRODUCT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGetProductByBarcodeMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>(this, METHODID_GET_PRODUCT_BY_BARCODE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getListProductsMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse>(this, METHODID_LIST_PRODUCTS, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getDeleteProductMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse>(this, METHODID_DELETE_PRODUCT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getSaveClientMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse>(this, METHODID_SAVE_CLIENT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGetClientMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse>(this, METHODID_GET_CLIENT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getListClientsMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse>(this, METHODID_LIST_CLIENTS, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getDeleteClientMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse>(this, METHODID_DELETE_CLIENT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getSetClientProductPriceMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse>(this, METHODID_SET_CLIENT_PRODUCT_PRICE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getListPricesByClientMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse>(this, METHODID_LIST_PRICES_BY_CLIENT, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getRemoveClientProductPriceMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse>(this, METHODID_REMOVE_CLIENT_PRODUCT_PRICE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getListInvoicesByDeviceMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse>(this, METHODID_LIST_INVOICES_BY_DEVICE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getSaveTaxRateMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse>(this, METHODID_SAVE_TAX_RATE, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getListTaxRatesMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse>(this, METHODID_LIST_TAX_RATES, compression))).addMethod(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcInvoicingServiceGrpc.getGetTaxRateByRateMethod(), asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse>(this, METHODID_GET_TAX_RATE_BY_RATE, compression))).build();
        }
    }

    private static final int METHODID_GENERATE_INVOICE = 0;

    private static final int METHODID_GENERATE_CREDIT_NOTE = 1;

    private static final int METHODID_GENERATE_DEBIT_NOTE = 2;

    private static final int METHODID_GENERATE_PURCHASE_LIQUIDATION = 3;

    private static final int METHODID_GENERATE_WITHHOLD = 4;

    private static final int METHODID_CHECK_AUTHORIZATION = 5;

    private static final int METHODID_CANCEL_DOCUMENT = 6;

    private static final int METHODID_PROCESS_PENDING_DOCUMENTS = 7;

    private static final int METHODID_GENERATE_ACCESS_KEY = 8;

    private static final int METHODID_GENERATE_SIGNED_XML = 9;

    private static final int METHODID_SAVE_COMPANY = 10;

    private static final int METHODID_UPLOAD_CERTIFICATE = 11;

    private static final int METHODID_SAVE_EMISSION_POINT = 12;

    private static final int METHODID_GET_COMPANY_BY_DEVICE = 13;

    private static final int METHODID_SAVE_PRODUCT = 14;

    private static final int METHODID_GET_PRODUCT = 15;

    private static final int METHODID_GET_PRODUCT_BY_BARCODE = 16;

    private static final int METHODID_LIST_PRODUCTS = 17;

    private static final int METHODID_DELETE_PRODUCT = 18;

    private static final int METHODID_SAVE_CLIENT = 19;

    private static final int METHODID_GET_CLIENT = 20;

    private static final int METHODID_LIST_CLIENTS = 21;

    private static final int METHODID_DELETE_CLIENT = 22;

    private static final int METHODID_SET_CLIENT_PRODUCT_PRICE = 23;

    private static final int METHODID_LIST_PRICES_BY_CLIENT = 24;

    private static final int METHODID_REMOVE_CLIENT_PRODUCT_PRICE = 25;

    private static final int METHODID_LIST_INVOICES_BY_DEVICE = 26;

    private static final int METHODID_SAVE_TAX_RATE = 27;

    private static final int METHODID_LIST_TAX_RATES = 28;

    private static final int METHODID_GET_TAX_RATE_BY_RATE = 29;

    private static final class MethodHandlers<Req, Resp> implements io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>, io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>, io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {

        private final EcInvoicingServiceImplBase serviceImpl;

        private final int methodId;

        private final String compression;

        MethodHandlers(EcInvoicingServiceImplBase serviceImpl, int methodId, String compression) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
            this.compression = compression;
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                case METHODID_GENERATE_INVOICE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver, compression, serviceImpl::generateInvoice);
                    break;
                case METHODID_GENERATE_CREDIT_NOTE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver, compression, serviceImpl::generateCreditNote);
                    break;
                case METHODID_GENERATE_DEBIT_NOTE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver, compression, serviceImpl::generateDebitNote);
                    break;
                case METHODID_GENERATE_PURCHASE_LIQUIDATION:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver, compression, serviceImpl::generatePurchaseLiquidation);
                    break;
                case METHODID_GENERATE_WITHHOLD:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver, compression, serviceImpl::generateWithhold);
                    break;
                case METHODID_CHECK_AUTHORIZATION:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse>) responseObserver, compression, serviceImpl::checkAuthorization);
                    break;
                case METHODID_CANCEL_DOCUMENT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse>) responseObserver, compression, serviceImpl::cancelDocument);
                    break;
                case METHODID_PROCESS_PENDING_DOCUMENTS:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse>) responseObserver, compression, serviceImpl::processPendingDocuments);
                    break;
                case METHODID_GENERATE_ACCESS_KEY:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse>) responseObserver, compression, serviceImpl::generateAccessKey);
                    break;
                case METHODID_GENERATE_SIGNED_XML:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse>) responseObserver, compression, serviceImpl::generateSignedXml);
                    break;
                case METHODID_SAVE_COMPANY:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse>) responseObserver, compression, serviceImpl::saveCompany);
                    break;
                case METHODID_UPLOAD_CERTIFICATE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse>) responseObserver, compression, serviceImpl::uploadCertificate);
                    break;
                case METHODID_SAVE_EMISSION_POINT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse>) responseObserver, compression, serviceImpl::saveEmissionPoint);
                    break;
                case METHODID_GET_COMPANY_BY_DEVICE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse>) responseObserver, compression, serviceImpl::getCompanyByDevice);
                    break;
                case METHODID_SAVE_PRODUCT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse>) responseObserver, compression, serviceImpl::saveProduct);
                    break;
                case METHODID_GET_PRODUCT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>) responseObserver, compression, serviceImpl::getProduct);
                    break;
                case METHODID_GET_PRODUCT_BY_BARCODE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>) responseObserver, compression, serviceImpl::getProductByBarcode);
                    break;
                case METHODID_LIST_PRODUCTS:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse>) responseObserver, compression, serviceImpl::listProducts);
                    break;
                case METHODID_DELETE_PRODUCT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse>) responseObserver, compression, serviceImpl::deleteProduct);
                    break;
                case METHODID_SAVE_CLIENT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse>) responseObserver, compression, serviceImpl::saveClient);
                    break;
                case METHODID_GET_CLIENT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse>) responseObserver, compression, serviceImpl::getClient);
                    break;
                case METHODID_LIST_CLIENTS:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse>) responseObserver, compression, serviceImpl::listClients);
                    break;
                case METHODID_DELETE_CLIENT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse>) responseObserver, compression, serviceImpl::deleteClient);
                    break;
                case METHODID_SET_CLIENT_PRODUCT_PRICE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse>) responseObserver, compression, serviceImpl::setClientProductPrice);
                    break;
                case METHODID_LIST_PRICES_BY_CLIENT:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse>) responseObserver, compression, serviceImpl::listPricesByClient);
                    break;
                case METHODID_REMOVE_CLIENT_PRODUCT_PRICE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse>) responseObserver, compression, serviceImpl::removeClientProductPrice);
                    break;
                case METHODID_LIST_INVOICES_BY_DEVICE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse>) responseObserver, compression, serviceImpl::listInvoicesByDevice);
                    break;
                case METHODID_SAVE_TAX_RATE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse>) responseObserver, compression, serviceImpl::saveTaxRate);
                    break;
                case METHODID_LIST_TAX_RATES:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse>) responseObserver, compression, serviceImpl::listTaxRates);
                    break;
                case METHODID_GET_TAX_RATE_BY_RATE:
                    io.quarkus.grpc.stubs.ServerCalls.oneToOne((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse>) responseObserver, compression, serviceImpl::getTaxRateByRate);
                    break;
                default:
                    throw new java.lang.AssertionError();
            }
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public io.grpc.stub.StreamObserver<Req> invoke(io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                default:
                    throw new java.lang.AssertionError();
            }
        }
    }
}
