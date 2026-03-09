package com.ec.einvoicing.infrastructure.adapter.in.grpc.proto;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@io.quarkus.Generated(value = "by gRPC proto compiler (version 1.65.1)", comments = "Source: ec_einvoicing.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class EcInvoicingServiceGrpc {

    private EcInvoicingServiceGrpc() {
    }

    public static final java.lang.String SERVICE_NAME = "ec.einvoicing.EcInvoicingService";

    // Static method descriptors that strictly reflect the proto.
    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateInvoiceMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GenerateInvoice", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateInvoiceMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateInvoiceMethod;
        if ((getGenerateInvoiceMethod = EcInvoicingServiceGrpc.getGenerateInvoiceMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGenerateInvoiceMethod = EcInvoicingServiceGrpc.getGenerateInvoiceMethod) == null) {
                    EcInvoicingServiceGrpc.getGenerateInvoiceMethod = getGenerateInvoiceMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateInvoice")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GenerateInvoice")).build();
                }
            }
        }
        return getGenerateInvoiceMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateCreditNoteMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GenerateCreditNote", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateCreditNoteMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateCreditNoteMethod;
        if ((getGenerateCreditNoteMethod = EcInvoicingServiceGrpc.getGenerateCreditNoteMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGenerateCreditNoteMethod = EcInvoicingServiceGrpc.getGenerateCreditNoteMethod) == null) {
                    EcInvoicingServiceGrpc.getGenerateCreditNoteMethod = getGenerateCreditNoteMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateCreditNote")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GenerateCreditNote")).build();
                }
            }
        }
        return getGenerateCreditNoteMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateDebitNoteMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GenerateDebitNote", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateDebitNoteMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateDebitNoteMethod;
        if ((getGenerateDebitNoteMethod = EcInvoicingServiceGrpc.getGenerateDebitNoteMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGenerateDebitNoteMethod = EcInvoicingServiceGrpc.getGenerateDebitNoteMethod) == null) {
                    EcInvoicingServiceGrpc.getGenerateDebitNoteMethod = getGenerateDebitNoteMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateDebitNote")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GenerateDebitNote")).build();
                }
            }
        }
        return getGenerateDebitNoteMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGeneratePurchaseLiquidationMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GeneratePurchaseLiquidation", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGeneratePurchaseLiquidationMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGeneratePurchaseLiquidationMethod;
        if ((getGeneratePurchaseLiquidationMethod = EcInvoicingServiceGrpc.getGeneratePurchaseLiquidationMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGeneratePurchaseLiquidationMethod = EcInvoicingServiceGrpc.getGeneratePurchaseLiquidationMethod) == null) {
                    EcInvoicingServiceGrpc.getGeneratePurchaseLiquidationMethod = getGeneratePurchaseLiquidationMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GeneratePurchaseLiquidation")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GeneratePurchaseLiquidation")).build();
                }
            }
        }
        return getGeneratePurchaseLiquidationMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateWithholdMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GenerateWithhold", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateWithholdMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> getGenerateWithholdMethod;
        if ((getGenerateWithholdMethod = EcInvoicingServiceGrpc.getGenerateWithholdMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGenerateWithholdMethod = EcInvoicingServiceGrpc.getGenerateWithholdMethod) == null) {
                    EcInvoicingServiceGrpc.getGenerateWithholdMethod = getGenerateWithholdMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateWithhold")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GenerateWithhold")).build();
                }
            }
        }
        return getGenerateWithholdMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> getCheckAuthorizationMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "CheckAuthorization", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> getCheckAuthorizationMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> getCheckAuthorizationMethod;
        if ((getCheckAuthorizationMethod = EcInvoicingServiceGrpc.getCheckAuthorizationMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getCheckAuthorizationMethod = EcInvoicingServiceGrpc.getCheckAuthorizationMethod) == null) {
                    EcInvoicingServiceGrpc.getCheckAuthorizationMethod = getCheckAuthorizationMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckAuthorization")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("CheckAuthorization")).build();
                }
            }
        }
        return getCheckAuthorizationMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> getCancelDocumentMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "CancelDocument", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> getCancelDocumentMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> getCancelDocumentMethod;
        if ((getCancelDocumentMethod = EcInvoicingServiceGrpc.getCancelDocumentMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getCancelDocumentMethod = EcInvoicingServiceGrpc.getCancelDocumentMethod) == null) {
                    EcInvoicingServiceGrpc.getCancelDocumentMethod = getCancelDocumentMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "CancelDocument")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("CancelDocument")).build();
                }
            }
        }
        return getCancelDocumentMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> getProcessPendingDocumentsMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ProcessPendingDocuments", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> getProcessPendingDocumentsMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> getProcessPendingDocumentsMethod;
        if ((getProcessPendingDocumentsMethod = EcInvoicingServiceGrpc.getProcessPendingDocumentsMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getProcessPendingDocumentsMethod = EcInvoicingServiceGrpc.getProcessPendingDocumentsMethod) == null) {
                    EcInvoicingServiceGrpc.getProcessPendingDocumentsMethod = getProcessPendingDocumentsMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ProcessPendingDocuments")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("ProcessPendingDocuments")).build();
                }
            }
        }
        return getProcessPendingDocumentsMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> getGenerateAccessKeyMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GenerateAccessKey", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> getGenerateAccessKeyMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> getGenerateAccessKeyMethod;
        if ((getGenerateAccessKeyMethod = EcInvoicingServiceGrpc.getGenerateAccessKeyMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGenerateAccessKeyMethod = EcInvoicingServiceGrpc.getGenerateAccessKeyMethod) == null) {
                    EcInvoicingServiceGrpc.getGenerateAccessKeyMethod = getGenerateAccessKeyMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateAccessKey")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GenerateAccessKey")).build();
                }
            }
        }
        return getGenerateAccessKeyMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> getGenerateSignedXmlMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GenerateSignedXml", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> getGenerateSignedXmlMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> getGenerateSignedXmlMethod;
        if ((getGenerateSignedXmlMethod = EcInvoicingServiceGrpc.getGenerateSignedXmlMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGenerateSignedXmlMethod = EcInvoicingServiceGrpc.getGenerateSignedXmlMethod) == null) {
                    EcInvoicingServiceGrpc.getGenerateSignedXmlMethod = getGenerateSignedXmlMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GenerateSignedXml")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GenerateSignedXml")).build();
                }
            }
        }
        return getGenerateSignedXmlMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> getSaveCompanyMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "SaveCompany", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> getSaveCompanyMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> getSaveCompanyMethod;
        if ((getSaveCompanyMethod = EcInvoicingServiceGrpc.getSaveCompanyMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getSaveCompanyMethod = EcInvoicingServiceGrpc.getSaveCompanyMethod) == null) {
                    EcInvoicingServiceGrpc.getSaveCompanyMethod = getSaveCompanyMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveCompany")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("SaveCompany")).build();
                }
            }
        }
        return getSaveCompanyMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> getUploadCertificateMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "UploadCertificate", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> getUploadCertificateMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> getUploadCertificateMethod;
        if ((getUploadCertificateMethod = EcInvoicingServiceGrpc.getUploadCertificateMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getUploadCertificateMethod = EcInvoicingServiceGrpc.getUploadCertificateMethod) == null) {
                    EcInvoicingServiceGrpc.getUploadCertificateMethod = getUploadCertificateMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "UploadCertificate")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("UploadCertificate")).build();
                }
            }
        }
        return getUploadCertificateMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> getSaveEmissionPointMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "SaveEmissionPoint", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> getSaveEmissionPointMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> getSaveEmissionPointMethod;
        if ((getSaveEmissionPointMethod = EcInvoicingServiceGrpc.getSaveEmissionPointMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getSaveEmissionPointMethod = EcInvoicingServiceGrpc.getSaveEmissionPointMethod) == null) {
                    EcInvoicingServiceGrpc.getSaveEmissionPointMethod = getSaveEmissionPointMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveEmissionPoint")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("SaveEmissionPoint")).build();
                }
            }
        }
        return getSaveEmissionPointMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getGetCompanyByDeviceMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GetCompanyByDevice", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getGetCompanyByDeviceMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getGetCompanyByDeviceMethod;
        if ((getGetCompanyByDeviceMethod = EcInvoicingServiceGrpc.getGetCompanyByDeviceMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGetCompanyByDeviceMethod = EcInvoicingServiceGrpc.getGetCompanyByDeviceMethod) == null) {
                    EcInvoicingServiceGrpc.getGetCompanyByDeviceMethod = getGetCompanyByDeviceMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetCompanyByDevice")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GetCompanyByDevice")).build();
                }
            }
        }
        return getGetCompanyByDeviceMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> getSaveProductMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "SaveProduct", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> getSaveProductMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> getSaveProductMethod;
        if ((getSaveProductMethod = EcInvoicingServiceGrpc.getSaveProductMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getSaveProductMethod = EcInvoicingServiceGrpc.getSaveProductMethod) == null) {
                    EcInvoicingServiceGrpc.getSaveProductMethod = getSaveProductMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveProduct")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("SaveProduct")).build();
                }
            }
        }
        return getSaveProductMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getGetProductMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GetProduct", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getGetProductMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getGetProductMethod;
        if ((getGetProductMethod = EcInvoicingServiceGrpc.getGetProductMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGetProductMethod = EcInvoicingServiceGrpc.getGetProductMethod) == null) {
                    EcInvoicingServiceGrpc.getGetProductMethod = getGetProductMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProduct")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GetProduct")).build();
                }
            }
        }
        return getGetProductMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getGetProductByBarcodeMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GetProductByBarcode", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getGetProductByBarcodeMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getGetProductByBarcodeMethod;
        if ((getGetProductByBarcodeMethod = EcInvoicingServiceGrpc.getGetProductByBarcodeMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGetProductByBarcodeMethod = EcInvoicingServiceGrpc.getGetProductByBarcodeMethod) == null) {
                    EcInvoicingServiceGrpc.getGetProductByBarcodeMethod = getGetProductByBarcodeMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetProductByBarcode")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GetProductByBarcode")).build();
                }
            }
        }
        return getGetProductByBarcodeMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> getListProductsMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ListProducts", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> getListProductsMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> getListProductsMethod;
        if ((getListProductsMethod = EcInvoicingServiceGrpc.getListProductsMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getListProductsMethod = EcInvoicingServiceGrpc.getListProductsMethod) == null) {
                    EcInvoicingServiceGrpc.getListProductsMethod = getListProductsMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListProducts")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("ListProducts")).build();
                }
            }
        }
        return getListProductsMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> getDeleteProductMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "DeleteProduct", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> getDeleteProductMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> getDeleteProductMethod;
        if ((getDeleteProductMethod = EcInvoicingServiceGrpc.getDeleteProductMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getDeleteProductMethod = EcInvoicingServiceGrpc.getDeleteProductMethod) == null) {
                    EcInvoicingServiceGrpc.getDeleteProductMethod = getDeleteProductMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteProduct")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("DeleteProduct")).build();
                }
            }
        }
        return getDeleteProductMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> getSaveClientMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "SaveClient", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> getSaveClientMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> getSaveClientMethod;
        if ((getSaveClientMethod = EcInvoicingServiceGrpc.getSaveClientMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getSaveClientMethod = EcInvoicingServiceGrpc.getSaveClientMethod) == null) {
                    EcInvoicingServiceGrpc.getSaveClientMethod = getSaveClientMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveClient")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("SaveClient")).build();
                }
            }
        }
        return getSaveClientMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getGetClientMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GetClient", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getGetClientMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getGetClientMethod;
        if ((getGetClientMethod = EcInvoicingServiceGrpc.getGetClientMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGetClientMethod = EcInvoicingServiceGrpc.getGetClientMethod) == null) {
                    EcInvoicingServiceGrpc.getGetClientMethod = getGetClientMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetClient")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GetClient")).build();
                }
            }
        }
        return getGetClientMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> getListClientsMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ListClients", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> getListClientsMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> getListClientsMethod;
        if ((getListClientsMethod = EcInvoicingServiceGrpc.getListClientsMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getListClientsMethod = EcInvoicingServiceGrpc.getListClientsMethod) == null) {
                    EcInvoicingServiceGrpc.getListClientsMethod = getListClientsMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListClients")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("ListClients")).build();
                }
            }
        }
        return getListClientsMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> getDeleteClientMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "DeleteClient", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> getDeleteClientMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> getDeleteClientMethod;
        if ((getDeleteClientMethod = EcInvoicingServiceGrpc.getDeleteClientMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getDeleteClientMethod = EcInvoicingServiceGrpc.getDeleteClientMethod) == null) {
                    EcInvoicingServiceGrpc.getDeleteClientMethod = getDeleteClientMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "DeleteClient")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("DeleteClient")).build();
                }
            }
        }
        return getDeleteClientMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> getSetClientProductPriceMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "SetClientProductPrice", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> getSetClientProductPriceMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> getSetClientProductPriceMethod;
        if ((getSetClientProductPriceMethod = EcInvoicingServiceGrpc.getSetClientProductPriceMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getSetClientProductPriceMethod = EcInvoicingServiceGrpc.getSetClientProductPriceMethod) == null) {
                    EcInvoicingServiceGrpc.getSetClientProductPriceMethod = getSetClientProductPriceMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "SetClientProductPrice")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("SetClientProductPrice")).build();
                }
            }
        }
        return getSetClientProductPriceMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> getListPricesByClientMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ListPricesByClient", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> getListPricesByClientMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> getListPricesByClientMethod;
        if ((getListPricesByClientMethod = EcInvoicingServiceGrpc.getListPricesByClientMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getListPricesByClientMethod = EcInvoicingServiceGrpc.getListPricesByClientMethod) == null) {
                    EcInvoicingServiceGrpc.getListPricesByClientMethod = getListPricesByClientMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPricesByClient")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("ListPricesByClient")).build();
                }
            }
        }
        return getListPricesByClientMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> getRemoveClientProductPriceMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "RemoveClientProductPrice", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> getRemoveClientProductPriceMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> getRemoveClientProductPriceMethod;
        if ((getRemoveClientProductPriceMethod = EcInvoicingServiceGrpc.getRemoveClientProductPriceMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getRemoveClientProductPriceMethod = EcInvoicingServiceGrpc.getRemoveClientProductPriceMethod) == null) {
                    EcInvoicingServiceGrpc.getRemoveClientProductPriceMethod = getRemoveClientProductPriceMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "RemoveClientProductPrice")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("RemoveClientProductPrice")).build();
                }
            }
        }
        return getRemoveClientProductPriceMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> getListInvoicesByDeviceMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ListInvoicesByDevice", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> getListInvoicesByDeviceMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> getListInvoicesByDeviceMethod;
        if ((getListInvoicesByDeviceMethod = EcInvoicingServiceGrpc.getListInvoicesByDeviceMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getListInvoicesByDeviceMethod = EcInvoicingServiceGrpc.getListInvoicesByDeviceMethod) == null) {
                    EcInvoicingServiceGrpc.getListInvoicesByDeviceMethod = getListInvoicesByDeviceMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListInvoicesByDevice")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("ListInvoicesByDevice")).build();
                }
            }
        }
        return getListInvoicesByDeviceMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> getSaveTaxRateMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "SaveTaxRate", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> getSaveTaxRateMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> getSaveTaxRateMethod;
        if ((getSaveTaxRateMethod = EcInvoicingServiceGrpc.getSaveTaxRateMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getSaveTaxRateMethod = EcInvoicingServiceGrpc.getSaveTaxRateMethod) == null) {
                    EcInvoicingServiceGrpc.getSaveTaxRateMethod = getSaveTaxRateMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "SaveTaxRate")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("SaveTaxRate")).build();
                }
            }
        }
        return getSaveTaxRateMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> getListTaxRatesMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "ListTaxRates", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> getListTaxRatesMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> getListTaxRatesMethod;
        if ((getListTaxRatesMethod = EcInvoicingServiceGrpc.getListTaxRatesMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getListTaxRatesMethod = EcInvoicingServiceGrpc.getListTaxRatesMethod) == null) {
                    EcInvoicingServiceGrpc.getListTaxRatesMethod = getListTaxRatesMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListTaxRates")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("ListTaxRates")).build();
                }
            }
        }
        return getListTaxRatesMethod;
    }

    private static volatile io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getGetTaxRateByRateMethod;

    @io.grpc.stub.annotations.RpcMethod(fullMethodName = SERVICE_NAME + '/' + "GetTaxRateByRate", requestType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest.class, responseType = com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse.class, methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
    public static io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getGetTaxRateByRateMethod() {
        io.grpc.MethodDescriptor<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getGetTaxRateByRateMethod;
        if ((getGetTaxRateByRateMethod = EcInvoicingServiceGrpc.getGetTaxRateByRateMethod) == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                if ((getGetTaxRateByRateMethod = EcInvoicingServiceGrpc.getGetTaxRateByRateMethod) == null) {
                    EcInvoicingServiceGrpc.getGetTaxRateByRateMethod = getGetTaxRateByRateMethod = io.grpc.MethodDescriptor.<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse>newBuilder().setType(io.grpc.MethodDescriptor.MethodType.UNARY).setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetTaxRateByRate")).setSampledToLocalTracing(true).setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest.getDefaultInstance())).setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse.getDefaultInstance())).setSchemaDescriptor(new EcInvoicingServiceMethodDescriptorSupplier("GetTaxRateByRate")).build();
                }
            }
        }
        return getGetTaxRateByRateMethod;
    }

    /**
     * Creates a new async stub that supports all call types for the service
     */
    public static EcInvoicingServiceStub newStub(io.grpc.Channel channel) {
        io.grpc.stub.AbstractStub.StubFactory<EcInvoicingServiceStub> factory = new io.grpc.stub.AbstractStub.StubFactory<EcInvoicingServiceStub>() {

            @java.lang.Override
            public EcInvoicingServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                return new EcInvoicingServiceStub(channel, callOptions);
            }
        };
        return EcInvoicingServiceStub.newStub(factory, channel);
    }

    /**
     * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     */
    public static EcInvoicingServiceBlockingStub newBlockingStub(io.grpc.Channel channel) {
        io.grpc.stub.AbstractStub.StubFactory<EcInvoicingServiceBlockingStub> factory = new io.grpc.stub.AbstractStub.StubFactory<EcInvoicingServiceBlockingStub>() {

            @java.lang.Override
            public EcInvoicingServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                return new EcInvoicingServiceBlockingStub(channel, callOptions);
            }
        };
        return EcInvoicingServiceBlockingStub.newStub(factory, channel);
    }

    /**
     * Creates a new ListenableFuture-style stub that supports unary calls on the service
     */
    public static EcInvoicingServiceFutureStub newFutureStub(io.grpc.Channel channel) {
        io.grpc.stub.AbstractStub.StubFactory<EcInvoicingServiceFutureStub> factory = new io.grpc.stub.AbstractStub.StubFactory<EcInvoicingServiceFutureStub>() {

            @java.lang.Override
            public EcInvoicingServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                return new EcInvoicingServiceFutureStub(channel, callOptions);
            }
        };
        return EcInvoicingServiceFutureStub.newStub(factory, channel);
    }

    /**
     */
    public interface AsyncService {

        /**
         * <pre>
         * Generate, sign, send and authorize a Factura (01)
         * </pre>
         */
        default void generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateInvoiceMethod(), responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Crédito (04)
         * </pre>
         */
        default void generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateCreditNoteMethod(), responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Débito (05)
         * </pre>
         */
        default void generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateDebitNoteMethod(), responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Liquidación de Compra (03)
         * </pre>
         */
        default void generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGeneratePurchaseLiquidationMethod(), responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Comprobante de Retención (07)
         * </pre>
         */
        default void generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateWithholdMethod(), responseObserver);
        }

        /**
         * <pre>
         * Check authorization status of a previously sent document
         * </pre>
         */
        default void checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCheckAuthorizationMethod(), responseObserver);
        }

        /**
         * <pre>
         * Cancel a document (verify it's no longer authorized)
         * </pre>
         */
        default void cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getCancelDocumentMethod(), responseObserver);
        }

        /**
         * <pre>
         * Batch process pending documents (check authorization with SRI)
         * </pre>
         */
        default void processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getProcessPendingDocumentsMethod(), responseObserver);
        }

        /**
         * <pre>
         * Generate access key only (without sending to SRI)
         * </pre>
         */
        default void generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateAccessKeyMethod(), responseObserver);
        }

        /**
         * <pre>
         * Only generate and sign XML (without sending to SRI)
         * </pre>
         */
        default void generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGenerateSignedXmlMethod(), responseObserver);
        }

        /**
         * <pre>
         * Save or update company configuration
         * </pre>
         */
        default void saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveCompanyMethod(), responseObserver);
        }

        /**
         * <pre>
         * Upload PCKS12 (.p12) digital certificate for a company
         * </pre>
         */
        default void uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUploadCertificateMethod(), responseObserver);
        }

        /**
         * <pre>
         * ==================== Emission Point Configuration ====================
         * </pre>
         */
        default void saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveEmissionPointMethod(), responseObserver);
        }

        /**
         * <pre>
         * Get company info by device ID
         * </pre>
         */
        default void getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetCompanyByDeviceMethod(), responseObserver);
        }

        /**
         * <pre>
         * ==================== Products CRUD ====================
         * </pre>
         */
        default void saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveProductMethod(), responseObserver);
        }

        /**
         */
        default void getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductMethod(), responseObserver);
        }

        /**
         */
        default void getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetProductByBarcodeMethod(), responseObserver);
        }

        /**
         */
        default void listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListProductsMethod(), responseObserver);
        }

        /**
         */
        default void deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteProductMethod(), responseObserver);
        }

        /**
         * <pre>
         * ==================== Clients CRUD ====================
         * </pre>
         */
        default void saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveClientMethod(), responseObserver);
        }

        /**
         */
        default void getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetClientMethod(), responseObserver);
        }

        /**
         */
        default void listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListClientsMethod(), responseObserver);
        }

        /**
         */
        default void deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getDeleteClientMethod(), responseObserver);
        }

        /**
         * <pre>
         * ==================== Client Prices CRUD ====================
         * </pre>
         */
        default void setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSetClientProductPriceMethod(), responseObserver);
        }

        /**
         */
        default void listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPricesByClientMethod(), responseObserver);
        }

        /**
         */
        default void removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRemoveClientProductPriceMethod(), responseObserver);
        }

        /**
         * <pre>
         * ==================== Invoices Query ====================
         * </pre>
         */
        default void listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListInvoicesByDeviceMethod(), responseObserver);
        }

        /**
         * <pre>
         * ==================== Tax Rates (tarifa_impuesto) ====================
         * </pre>
         */
        default void saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSaveTaxRateMethod(), responseObserver);
        }

        /**
         */
        default void listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListTaxRatesMethod(), responseObserver);
        }

        /**
         */
        default void getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> responseObserver) {
            io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetTaxRateByRateMethod(), responseObserver);
        }
    }

    /**
     * Base class for the server implementation of the service EcInvoicingService.
     */
    public static abstract class EcInvoicingServiceImplBase implements io.grpc.BindableService, AsyncService {

        @java.lang.Override
        public io.grpc.ServerServiceDefinition bindService() {
            return EcInvoicingServiceGrpc.bindService(this);
        }
    }

    /**
     * A stub to allow clients to do asynchronous rpc calls to service EcInvoicingService.
     */
    public static class EcInvoicingServiceStub extends io.grpc.stub.AbstractAsyncStub<EcInvoicingServiceStub> {

        private EcInvoicingServiceStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected EcInvoicingServiceStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new EcInvoicingServiceStub(channel, callOptions);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Factura (01)
         * </pre>
         */
        public void generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGenerateInvoiceMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Crédito (04)
         * </pre>
         */
        public void generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGenerateCreditNoteMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Débito (05)
         * </pre>
         */
        public void generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGenerateDebitNoteMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Liquidación de Compra (03)
         * </pre>
         */
        public void generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGeneratePurchaseLiquidationMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Comprobante de Retención (07)
         * </pre>
         */
        public void generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGenerateWithholdMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Check authorization status of a previously sent document
         * </pre>
         */
        public void checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getCheckAuthorizationMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Cancel a document (verify it's no longer authorized)
         * </pre>
         */
        public void cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getCancelDocumentMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Batch process pending documents (check authorization with SRI)
         * </pre>
         */
        public void processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getProcessPendingDocumentsMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Generate access key only (without sending to SRI)
         * </pre>
         */
        public void generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGenerateAccessKeyMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Only generate and sign XML (without sending to SRI)
         * </pre>
         */
        public void generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGenerateSignedXmlMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Save or update company configuration
         * </pre>
         */
        public void saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getSaveCompanyMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Upload PCKS12 (.p12) digital certificate for a company
         * </pre>
         */
        public void uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getUploadCertificateMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * ==================== Emission Point Configuration ====================
         * </pre>
         */
        public void saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getSaveEmissionPointMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * Get company info by device ID
         * </pre>
         */
        public void getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGetCompanyByDeviceMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * ==================== Products CRUD ====================
         * </pre>
         */
        public void saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getSaveProductMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGetProductMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGetProductByBarcodeMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getListProductsMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getDeleteProductMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * ==================== Clients CRUD ====================
         * </pre>
         */
        public void saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getSaveClientMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGetClientMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getListClientsMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getDeleteClientMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * ==================== Client Prices CRUD ====================
         * </pre>
         */
        public void setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getSetClientProductPriceMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getListPricesByClientMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getRemoveClientProductPriceMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * ==================== Invoices Query ====================
         * </pre>
         */
        public void listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getListInvoicesByDeviceMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * ==================== Tax Rates (tarifa_impuesto) ====================
         * </pre>
         */
        public void saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getSaveTaxRateMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getListTaxRatesMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         */
        public void getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request, io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> responseObserver) {
            io.grpc.stub.ClientCalls.asyncUnaryCall(getChannel().newCall(getGetTaxRateByRateMethod(), getCallOptions()), request, responseObserver);
        }
    }

    /**
     * A stub to allow clients to do synchronous rpc calls to service EcInvoicingService.
     */
    public static class EcInvoicingServiceBlockingStub extends io.grpc.stub.AbstractBlockingStub<EcInvoicingServiceBlockingStub> {

        private EcInvoicingServiceBlockingStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected EcInvoicingServiceBlockingStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new EcInvoicingServiceBlockingStub(channel, callOptions);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Factura (01)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGenerateInvoiceMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Crédito (04)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGenerateCreditNoteMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Débito (05)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGenerateDebitNoteMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Liquidación de Compra (03)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGeneratePurchaseLiquidationMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Comprobante de Retención (07)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGenerateWithholdMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Check authorization status of a previously sent document
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getCheckAuthorizationMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Cancel a document (verify it's no longer authorized)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getCancelDocumentMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Batch process pending documents (check authorization with SRI)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getProcessPendingDocumentsMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Generate access key only (without sending to SRI)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGenerateAccessKeyMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Only generate and sign XML (without sending to SRI)
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGenerateSignedXmlMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Save or update company configuration
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getSaveCompanyMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Upload PCKS12 (.p12) digital certificate for a company
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getUploadCertificateMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * ==================== Emission Point Configuration ====================
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getSaveEmissionPointMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * Get company info by device ID
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGetCompanyByDeviceMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * ==================== Products CRUD ====================
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getSaveProductMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGetProductMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGetProductByBarcodeMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getListProductsMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getDeleteProductMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * ==================== Clients CRUD ====================
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getSaveClientMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGetClientMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getListClientsMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getDeleteClientMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * ==================== Client Prices CRUD ====================
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getSetClientProductPriceMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getListPricesByClientMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getRemoveClientProductPriceMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * ==================== Invoices Query ====================
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getListInvoicesByDeviceMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * ==================== Tax Rates (tarifa_impuesto) ====================
         * </pre>
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getSaveTaxRateMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getListTaxRatesMethod(), getCallOptions(), request);
        }

        /**
         */
        public com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request) {
            return io.grpc.stub.ClientCalls.blockingUnaryCall(getChannel(), getGetTaxRateByRateMethod(), getCallOptions(), request);
        }
    }

    /**
     * A stub to allow clients to do ListenableFuture-style rpc calls to service EcInvoicingService.
     */
    public static class EcInvoicingServiceFutureStub extends io.grpc.stub.AbstractFutureStub<EcInvoicingServiceFutureStub> {

        private EcInvoicingServiceFutureStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @java.lang.Override
        protected EcInvoicingServiceFutureStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new EcInvoicingServiceFutureStub(channel, callOptions);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Factura (01)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateInvoice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGenerateInvoiceMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Crédito (04)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateCreditNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGenerateCreditNoteMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Nota de Débito (05)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateDebitNote(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGenerateDebitNoteMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Liquidación de Compra (03)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generatePurchaseLiquidation(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGeneratePurchaseLiquidationMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Generate, sign, send and authorize a Comprobante de Retención (07)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse> generateWithhold(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGenerateWithholdMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Check authorization status of a previously sent document
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse> checkAuthorization(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getCheckAuthorizationMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Cancel a document (verify it's no longer authorized)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse> cancelDocument(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getCancelDocumentMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Batch process pending documents (check authorization with SRI)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse> processPendingDocuments(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getProcessPendingDocumentsMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Generate access key only (without sending to SRI)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse> generateAccessKey(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGenerateAccessKeyMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Only generate and sign XML (without sending to SRI)
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse> generateSignedXml(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGenerateSignedXmlMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Save or update company configuration
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse> saveCompany(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getSaveCompanyMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Upload PCKS12 (.p12) digital certificate for a company
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse> uploadCertificate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getUploadCertificateMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * ==================== Emission Point Configuration ====================
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse> saveEmissionPoint(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getSaveEmissionPointMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * Get company info by device ID
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse> getCompanyByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGetCompanyByDeviceMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * ==================== Products CRUD ====================
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse> saveProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getSaveProductMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGetProductMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse> getProductByBarcode(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGetProductByBarcodeMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse> listProducts(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getListProductsMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse> deleteProduct(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getDeleteProductMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * ==================== Clients CRUD ====================
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse> saveClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getSaveClientMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse> getClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGetClientMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse> listClients(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getListClientsMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse> deleteClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getDeleteClientMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * ==================== Client Prices CRUD ====================
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse> setClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getSetClientProductPriceMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse> listPricesByClient(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getListPricesByClientMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse> removeClientProductPrice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getRemoveClientProductPriceMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * ==================== Invoices Query ====================
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse> listInvoicesByDevice(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getListInvoicesByDeviceMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * ==================== Tax Rates (tarifa_impuesto) ====================
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse> saveTaxRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getSaveTaxRateMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse> listTaxRates(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getListTaxRatesMethod(), getCallOptions()), request);
        }

        /**
         */
        public com.google.common.util.concurrent.ListenableFuture<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse> getTaxRateByRate(com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest request) {
            return io.grpc.stub.ClientCalls.futureUnaryCall(getChannel().newCall(getGetTaxRateByRateMethod(), getCallOptions()), request);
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

        private final AsyncService serviceImpl;

        private final int methodId;

        MethodHandlers(AsyncService serviceImpl, int methodId) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                case METHODID_GENERATE_INVOICE:
                    serviceImpl.generateInvoice((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver);
                    break;
                case METHODID_GENERATE_CREDIT_NOTE:
                    serviceImpl.generateCreditNote((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver);
                    break;
                case METHODID_GENERATE_DEBIT_NOTE:
                    serviceImpl.generateDebitNote((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver);
                    break;
                case METHODID_GENERATE_PURCHASE_LIQUIDATION:
                    serviceImpl.generatePurchaseLiquidation((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver);
                    break;
                case METHODID_GENERATE_WITHHOLD:
                    serviceImpl.generateWithhold((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>) responseObserver);
                    break;
                case METHODID_CHECK_AUTHORIZATION:
                    serviceImpl.checkAuthorization((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse>) responseObserver);
                    break;
                case METHODID_CANCEL_DOCUMENT:
                    serviceImpl.cancelDocument((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse>) responseObserver);
                    break;
                case METHODID_PROCESS_PENDING_DOCUMENTS:
                    serviceImpl.processPendingDocuments((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse>) responseObserver);
                    break;
                case METHODID_GENERATE_ACCESS_KEY:
                    serviceImpl.generateAccessKey((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse>) responseObserver);
                    break;
                case METHODID_GENERATE_SIGNED_XML:
                    serviceImpl.generateSignedXml((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse>) responseObserver);
                    break;
                case METHODID_SAVE_COMPANY:
                    serviceImpl.saveCompany((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse>) responseObserver);
                    break;
                case METHODID_UPLOAD_CERTIFICATE:
                    serviceImpl.uploadCertificate((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse>) responseObserver);
                    break;
                case METHODID_SAVE_EMISSION_POINT:
                    serviceImpl.saveEmissionPoint((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse>) responseObserver);
                    break;
                case METHODID_GET_COMPANY_BY_DEVICE:
                    serviceImpl.getCompanyByDevice((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse>) responseObserver);
                    break;
                case METHODID_SAVE_PRODUCT:
                    serviceImpl.saveProduct((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse>) responseObserver);
                    break;
                case METHODID_GET_PRODUCT:
                    serviceImpl.getProduct((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>) responseObserver);
                    break;
                case METHODID_GET_PRODUCT_BY_BARCODE:
                    serviceImpl.getProductByBarcode((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>) responseObserver);
                    break;
                case METHODID_LIST_PRODUCTS:
                    serviceImpl.listProducts((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse>) responseObserver);
                    break;
                case METHODID_DELETE_PRODUCT:
                    serviceImpl.deleteProduct((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse>) responseObserver);
                    break;
                case METHODID_SAVE_CLIENT:
                    serviceImpl.saveClient((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse>) responseObserver);
                    break;
                case METHODID_GET_CLIENT:
                    serviceImpl.getClient((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse>) responseObserver);
                    break;
                case METHODID_LIST_CLIENTS:
                    serviceImpl.listClients((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse>) responseObserver);
                    break;
                case METHODID_DELETE_CLIENT:
                    serviceImpl.deleteClient((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse>) responseObserver);
                    break;
                case METHODID_SET_CLIENT_PRODUCT_PRICE:
                    serviceImpl.setClientProductPrice((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse>) responseObserver);
                    break;
                case METHODID_LIST_PRICES_BY_CLIENT:
                    serviceImpl.listPricesByClient((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse>) responseObserver);
                    break;
                case METHODID_REMOVE_CLIENT_PRODUCT_PRICE:
                    serviceImpl.removeClientProductPrice((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse>) responseObserver);
                    break;
                case METHODID_LIST_INVOICES_BY_DEVICE:
                    serviceImpl.listInvoicesByDevice((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse>) responseObserver);
                    break;
                case METHODID_SAVE_TAX_RATE:
                    serviceImpl.saveTaxRate((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse>) responseObserver);
                    break;
                case METHODID_LIST_TAX_RATES:
                    serviceImpl.listTaxRates((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse>) responseObserver);
                    break;
                case METHODID_GET_TAX_RATE_BY_RATE:
                    serviceImpl.getTaxRateByRate((com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest) request, (io.grpc.stub.StreamObserver<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse>) responseObserver);
                    break;
                default:
                    throw new AssertionError();
            }
        }

        @java.lang.Override
        @java.lang.SuppressWarnings("unchecked")
        public io.grpc.stub.StreamObserver<Req> invoke(io.grpc.stub.StreamObserver<Resp> responseObserver) {
            switch(methodId) {
                default:
                    throw new AssertionError();
            }
        }
    }

    public static io.grpc.ServerServiceDefinition bindService(AsyncService service) {
        return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor()).addMethod(getGenerateInvoiceMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.InvoiceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(service, METHODID_GENERATE_INVOICE))).addMethod(getGenerateCreditNoteMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CreditNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(service, METHODID_GENERATE_CREDIT_NOTE))).addMethod(getGenerateDebitNoteMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DebitNoteRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(service, METHODID_GENERATE_DEBIT_NOTE))).addMethod(getGeneratePurchaseLiquidationMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.PurchaseLiquidationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(service, METHODID_GENERATE_PURCHASE_LIQUIDATION))).addMethod(getGenerateWithholdMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.WithholdRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DocumentResponse>(service, METHODID_GENERATE_WITHHOLD))).addMethod(getCheckAuthorizationMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AuthorizationResponse>(service, METHODID_CHECK_AUTHORIZATION))).addMethod(getCancelDocumentMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CancelResponse>(service, METHODID_CANCEL_DOCUMENT))).addMethod(getProcessPendingDocumentsMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.BatchProcessResponse>(service, METHODID_PROCESS_PENDING_DOCUMENTS))).addMethod(getGenerateAccessKeyMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.AccessKeyResponse>(service, METHODID_GENERATE_ACCESS_KEY))).addMethod(getGenerateSignedXmlMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GenerateSignedXmlResponse>(service, METHODID_GENERATE_SIGNED_XML))).addMethod(getSaveCompanyMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveCompanyResponse>(service, METHODID_SAVE_COMPANY))).addMethod(getUploadCertificateMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.UploadCertificateResponse>(service, METHODID_UPLOAD_CERTIFICATE))).addMethod(getSaveEmissionPointMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveEmissionPointResponse>(service, METHODID_SAVE_EMISSION_POINT))).addMethod(getGetCompanyByDeviceMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetCompanyByDeviceResponse>(service, METHODID_GET_COMPANY_BY_DEVICE))).addMethod(getSaveProductMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveProductResponse>(service, METHODID_SAVE_PRODUCT))).addMethod(getGetProductMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>(service, METHODID_GET_PRODUCT))).addMethod(getGetProductByBarcodeMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductByBarcodeRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetProductResponse>(service, METHODID_GET_PRODUCT_BY_BARCODE))).addMethod(getListProductsMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListProductsResponse>(service, METHODID_LIST_PRODUCTS))).addMethod(getDeleteProductMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteProductResponse>(service, METHODID_DELETE_PRODUCT))).addMethod(getSaveClientMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveClientResponse>(service, METHODID_SAVE_CLIENT))).addMethod(getGetClientMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetClientResponse>(service, METHODID_GET_CLIENT))).addMethod(getListClientsMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListClientsResponse>(service, METHODID_LIST_CLIENTS))).addMethod(getDeleteClientMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.DeleteClientResponse>(service, METHODID_DELETE_CLIENT))).addMethod(getSetClientProductPriceMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SetClientProductPriceResponse>(service, METHODID_SET_CLIENT_PRODUCT_PRICE))).addMethod(getListPricesByClientMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListPricesByClientResponse>(service, METHODID_LIST_PRICES_BY_CLIENT))).addMethod(getRemoveClientProductPriceMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.RemoveClientProductPriceResponse>(service, METHODID_REMOVE_CLIENT_PRODUCT_PRICE))).addMethod(getListInvoicesByDeviceMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListInvoicesByDeviceResponse>(service, METHODID_LIST_INVOICES_BY_DEVICE))).addMethod(getSaveTaxRateMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.SaveTaxRateResponse>(service, METHODID_SAVE_TAX_RATE))).addMethod(getListTaxRatesMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.ListTaxRatesResponse>(service, METHODID_LIST_TAX_RATES))).addMethod(getGetTaxRateByRateMethod(), io.grpc.stub.ServerCalls.asyncUnaryCall(new MethodHandlers<com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateRequest, com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.GetTaxRateByRateResponse>(service, METHODID_GET_TAX_RATE_BY_RATE))).build();
    }

    private static abstract class EcInvoicingServiceBaseDescriptorSupplier implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {

        EcInvoicingServiceBaseDescriptorSupplier() {
        }

        @java.lang.Override
        public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
            return com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.EcEinvoicingProto.getDescriptor();
        }

        @java.lang.Override
        public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
            return getFileDescriptor().findServiceByName("EcInvoicingService");
        }
    }

    private static final class EcInvoicingServiceFileDescriptorSupplier extends EcInvoicingServiceBaseDescriptorSupplier {

        EcInvoicingServiceFileDescriptorSupplier() {
        }
    }

    private static final class EcInvoicingServiceMethodDescriptorSupplier extends EcInvoicingServiceBaseDescriptorSupplier implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {

        private final java.lang.String methodName;

        EcInvoicingServiceMethodDescriptorSupplier(java.lang.String methodName) {
            this.methodName = methodName;
        }

        @java.lang.Override
        public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
            return getServiceDescriptor().findMethodByName(methodName);
        }
    }

    private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

    public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        io.grpc.ServiceDescriptor result = serviceDescriptor;
        if (result == null) {
            synchronized (EcInvoicingServiceGrpc.class) {
                result = serviceDescriptor;
                if (result == null) {
                    serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME).setSchemaDescriptor(new EcInvoicingServiceFileDescriptorSupplier()).addMethod(getGenerateInvoiceMethod()).addMethod(getGenerateCreditNoteMethod()).addMethod(getGenerateDebitNoteMethod()).addMethod(getGeneratePurchaseLiquidationMethod()).addMethod(getGenerateWithholdMethod()).addMethod(getCheckAuthorizationMethod()).addMethod(getCancelDocumentMethod()).addMethod(getProcessPendingDocumentsMethod()).addMethod(getGenerateAccessKeyMethod()).addMethod(getGenerateSignedXmlMethod()).addMethod(getSaveCompanyMethod()).addMethod(getUploadCertificateMethod()).addMethod(getSaveEmissionPointMethod()).addMethod(getGetCompanyByDeviceMethod()).addMethod(getSaveProductMethod()).addMethod(getGetProductMethod()).addMethod(getGetProductByBarcodeMethod()).addMethod(getListProductsMethod()).addMethod(getDeleteProductMethod()).addMethod(getSaveClientMethod()).addMethod(getGetClientMethod()).addMethod(getListClientsMethod()).addMethod(getDeleteClientMethod()).addMethod(getSetClientProductPriceMethod()).addMethod(getListPricesByClientMethod()).addMethod(getRemoveClientProductPriceMethod()).addMethod(getListInvoicesByDeviceMethod()).addMethod(getSaveTaxRateMethod()).addMethod(getListTaxRatesMethod()).addMethod(getGetTaxRateByRateMethod()).build();
                }
            }
        }
        return result;
    }
}
