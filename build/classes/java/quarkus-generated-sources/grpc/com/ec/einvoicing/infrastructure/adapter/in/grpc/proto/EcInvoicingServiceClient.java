package com.ec.einvoicing.infrastructure.adapter.in.grpc.proto;

import java.util.function.BiFunction;
import io.quarkus.grpc.MutinyClient;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ec_einvoicing.proto")
public class EcInvoicingServiceClient implements EcInvoicingService, MutinyClient<MutinyEcInvoicingServiceGrpc.MutinyEcInvoicingServiceStub> {

    private final MutinyEcInvoicingServiceGrpc.MutinyEcInvoicingServiceStub stub;

    public EcInvoicingServiceClient(String name, io.grpc.Channel channel, BiFunction<String, MutinyEcInvoicingServiceGrpc.MutinyEcInvoicingServiceStub, MutinyEcInvoicingServiceGrpc.MutinyEcInvoicingServiceStub> stubConfigurator) {
        this.stub = stubConfigurator.apply(name, MutinyEcInvoicingServiceGrpc.newMutinyStub(channel));
    }

    private EcInvoicingServiceClient(MutinyEcInvoicingServiceGrpc.MutinyEcInvoicingServiceStub stub) {
        this.stub = stub;
    }

    public EcInvoicingServiceClient newInstanceWithStub(MutinyEcInvoicingServiceGrpc.MutinyEcInvoicingServiceStub stub) {
        return new EcInvoicingServiceClient(stub);
    }

    @Override
    public MutinyEcInvoicingServiceGrpc.MutinyEcInvoicingServiceStub getStub() {
        return stub;
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request) {
        return stub.generateInvoice(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request) {
        return stub.generateCreditNote(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request) {
        return stub.generateDebitNote(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request) {
        return stub.generatePurchaseLiquidation(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request) {
        return stub.generateWithhold(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request) {
        return stub.checkAuthorization(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request) {
        return stub.cancelDocument(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request) {
        return stub.processPendingDocuments(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request) {
        return stub.generateAccessKey(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request) {
        return stub.generateSignedXml(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request) {
        return stub.saveCompany(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request) {
        return stub.uploadCertificate(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request) {
        return stub.saveEmissionPoint(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request) {
        return stub.getCompanyByDevice(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request) {
        return stub.saveProduct(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request) {
        return stub.getProduct(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request) {
        return stub.getProductByBarcode(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request) {
        return stub.listProducts(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request) {
        return stub.deleteProduct(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request) {
        return stub.saveClient(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request) {
        return stub.getClient(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request) {
        return stub.listClients(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request) {
        return stub.deleteClient(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request) {
        return stub.setClientProductPrice(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request) {
        return stub.listPricesByClient(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request) {
        return stub.removeClientProductPrice(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request) {
        return stub.listInvoicesByDevice(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request) {
        return stub.saveTaxRate(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request) {
        return stub.listTaxRates(request);
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request) {
        return stub.getTaxRateByRate(request);
    }
}
