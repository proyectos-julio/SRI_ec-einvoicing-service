package com.ec.einvoicing.infrastructure.adapter.in.grpc.proto;

import io.grpc.BindableService;
import io.quarkus.grpc.GrpcService;
import io.quarkus.grpc.MutinyBean;

@jakarta.annotation.Generated(value = "by Mutiny Grpc generator", comments = "Source: ec_einvoicing.proto")
public class EcInvoicingServiceBean extends MutinyEcInvoicingServiceGrpc.EcInvoicingServiceImplBase implements BindableService, MutinyBean {

    private final EcInvoicingService delegate;

    EcInvoicingServiceBean(@GrpcService EcInvoicingService delegate) {
        this.delegate = delegate;
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request) {
        try {
            return delegate.generateInvoice(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request) {
        try {
            return delegate.generateCreditNote(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request) {
        try {
            return delegate.generateDebitNote(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request) {
        try {
            return delegate.generatePurchaseLiquidation(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request) {
        try {
            return delegate.generateWithhold(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request) {
        try {
            return delegate.checkAuthorization(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request) {
        try {
            return delegate.cancelDocument(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request) {
        try {
            return delegate.processPendingDocuments(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request) {
        try {
            return delegate.generateAccessKey(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request) {
        try {
            return delegate.generateSignedXml(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request) {
        try {
            return delegate.saveCompany(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request) {
        try {
            return delegate.uploadCertificate(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request) {
        try {
            return delegate.saveEmissionPoint(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request) {
        try {
            return delegate.getCompanyByDevice(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request) {
        try {
            return delegate.saveProduct(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request) {
        try {
            return delegate.getProduct(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request) {
        try {
            return delegate.getProductByBarcode(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request) {
        try {
            return delegate.listProducts(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request) {
        try {
            return delegate.deleteProduct(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request) {
        try {
            return delegate.saveClient(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request) {
        try {
            return delegate.getClient(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request) {
        try {
            return delegate.listClients(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request) {
        try {
            return delegate.deleteClient(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request) {
        try {
            return delegate.setClientProductPrice(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request) {
        try {
            return delegate.listPricesByClient(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request) {
        try {
            return delegate.removeClientProductPrice(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request) {
        try {
            return delegate.listInvoicesByDevice(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request) {
        try {
            return delegate.saveTaxRate(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request) {
        try {
            return delegate.listTaxRates(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }

    @Override
    public io.smallrye.mutiny.Uni<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request) {
        try {
            return delegate.getTaxRateByRate(request);
        } catch (UnsupportedOperationException e) {
            throw new io.grpc.StatusRuntimeException(io.grpc.Status.UNIMPLEMENTED);
        }
    }
}
