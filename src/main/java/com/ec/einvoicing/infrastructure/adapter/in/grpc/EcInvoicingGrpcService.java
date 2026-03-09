package com.ec.einvoicing.infrastructure.adapter.in.grpc;

import com.ec.einvoicing.domain.model.authorization.AccessKey;
import com.ec.einvoicing.domain.model.authorization.AuthorizationResult;
import com.ec.einvoicing.domain.model.company.Company;
import com.ec.einvoicing.domain.model.company.CompanyRegime;
import com.ec.einvoicing.domain.model.document.DocumentType;
import com.ec.einvoicing.domain.model.partner.IdentificationType;
import com.ec.einvoicing.domain.model.partner.Partner;
import com.ec.einvoicing.domain.model.tax.TaxInfo;
import com.ec.einvoicing.domain.model.tax.WithholdLineInfo;
import com.ec.einvoicing.domain.port.out.SriClientPort;
import com.ec.einvoicing.domain.port.out.XmlSignerPort;
import com.ec.einvoicing.domain.service.AccessKeyGenerator;
import com.ec.einvoicing.infrastructure.adapter.out.xml.*;

import io.grpc.stub.StreamObserver;
import io.quarkus.grpc.GrpcService;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import jakarta.transaction.Transactional;
import java.util.stream.Collectors;

import com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.*;

/**
 * gRPC service implementation for Ecuador Electronic Invoicing.
 * This is the main inbound adapter that receives gRPC requests,
 * transforms them to domain objects, orchestrates the business flow,
 * and returns responses.
 */
@GrpcService
public class EcInvoicingGrpcService extends EcInvoicingServiceGrpc.EcInvoicingServiceImplBase {

    private static final Logger LOG = Logger.getLogger(EcInvoicingGrpcService.class);

    @Inject
    AccessKeyGenerator accessKeyGenerator;

    @Inject
    XmlSignerPort xmlSigner;

    @Inject
    SriClientPort sriClient;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.EmpresaRepository empresaRepository;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.CertificadoDigitalRepository certificadoRepository;

    @Inject
    com.ec.einvoicing.application.service.ProductoService productoService;

    @Inject
    com.ec.einvoicing.application.service.ClienteService clienteService;

    @Inject
    com.ec.einvoicing.application.service.PrecioService precioService;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.PuntoEmisionRepository puntoEmisionRepository;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.DocumentoElectronicoRepository documentoRepository;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.DocumentoArchivoRepository archivoRepository;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.ConfSriRepository confSriRepository;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.SriErrorLogRepository errorLogRepository;

    @Inject
    com.ec.einvoicing.domain.service.RideGeneratorService rideGeneratorService;

    @Inject
    com.ec.einvoicing.domain.service.TarifaImpuestoService tarifaImpuestoService;

    @Inject
    com.ec.einvoicing.infrastructure.adapter.out.persistence.repository.TarifaImpuestoRepository tarifaImpuestoRepository;

    @Inject
    com.ec.einvoicing.domain.service.TipoIdentificacionService tipoIdentificacionService;

    // ==================== Invoice ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void generateInvoice(InvoiceRequest request, StreamObserver<DocumentResponse> responseObserver) {
        try {
            LOG.info("=== GENERATE INVOICE START ===");

            String existingAccessKey = request.getAccessKey();

            // ── RETRY FLOW: access_key provided → check SRI first ──
            if (existingAccessKey != null && !existingAccessKey.isEmpty()) {
                LOG.infof("Retry flow: access_key=%s provided, checking SRI authorization...", existingAccessKey);

                var empresaDb = empresaRepository.findByRuc(request.getCompany().getRuc())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Empresa not found for RUC: " + request.getCompany().getRuc()));
                var confSri = resolveSriConfig(empresaDb.ambiente);

                // 1. Check if already authorized at SRI
                AuthorizationResult authCheck = sriClient.checkAuthorization(existingAccessKey,
                        confSri.authorizationUrl);
                LOG.infof("SRI check result: state=%s, success=%s", authCheck.getState(), authCheck.isSuccess());

                if (authCheck.isSuccess()) {
                    // Already authorized → return success without resending
                    LOG.info("Document already AUTORIZADO at SRI, returning existing authorization");
                    DocumentResponse.Builder builder = DocumentResponse.newBuilder()
                            .setAccessKey(existingAccessKey)
                            .setSequential(request.getSequential());
                    applyAuthResult(builder, authCheck);

                    // Update DB record
                    var existingDoc = documentoRepository.findByClaveAcceso(existingAccessKey);
                    if (existingDoc.isPresent()) {
                        var doc = existingDoc.get();
                        doc.estado = "AUTORIZADO";
                        doc.numeroAutorizacion = authCheck.getAuthorizationNumber();
                        if (authCheck.getAuthorizationDate() != null && !authCheck.getAuthorizationDate().isEmpty()) {
                            try {
                                doc.fechaAutorizacion = LocalDateTime.parse(
                                        authCheck.getAuthorizationDate(),
                                        DateTimeFormatter.ofPattern("dd/MM/yyyy H:mm:ss"));
                            } catch (Exception e) {
                                /* ignore parse error */ }
                        }

                        // Generate PDF RIDE if not already generated
                        if (doc.archivo != null && doc.archivo.pdfRide == null) {
                            try {
                                byte[] pdfRide = rideGeneratorService.generateFacturaRide(doc);
                                doc.archivo.pdfRide = pdfRide;
                                LOG.info("PDF RIDE generated on retry for " + existingAccessKey);
                            } catch (Exception e) {
                                LOG.errorf(e, "Failed to generate PDF RIDE on retry for %s", existingAccessKey);
                            }
                        }

                        documentoRepository.persist(doc);
                        builder.setDocumentId(doc.id);
                    }

                    responseObserver.onNext(builder.build());
                    responseObserver.onCompleted();
                    return;
                }

                // Not authorized yet → resend from DB signed XML if available
                var existingDoc = documentoRepository.findByClaveAcceso(existingAccessKey);
                if (existingDoc.isPresent() && existingDoc.get().archivo != null
                        && existingDoc.get().archivo.xmlFirmado != null
                        && !existingDoc.get().archivo.xmlFirmado.isEmpty()) {

                    LOG.info("Resending existing signed XML to SRI...");
                    String signedXml = existingDoc.get().archivo.xmlFirmado;
                    AuthorizationResult authResult = sendAndAuthorize(signedXml, confSri.receptionUrl,
                            confSri.authorizationUrl, existingAccessKey);

                    DocumentResponse.Builder builder = DocumentResponse.newBuilder()
                            .setAccessKey(existingAccessKey)
                            .setSignedXml(signedXml)
                            .setSequential(request.getSequential());
                    applyAuthResult(builder, authResult);

                    // Update DB
                    var doc = existingDoc.get();
                    doc.estado = resolveEstado(authResult);
                    if (authResult.getAuthorizationNumber() != null) {
                        doc.numeroAutorizacion = authResult.getAuthorizationNumber();
                    }
                    if (authResult.getAuthorizationDate() != null && !authResult.getAuthorizationDate().isEmpty()) {
                        try {
                            doc.fechaAutorizacion = LocalDateTime.parse(
                                    authResult.getAuthorizationDate(),
                                    DateTimeFormatter.ofPattern("dd/MM/yyyy H:mm:ss"));
                        } catch (Exception e) {
                            /* ignore */ }
                    }
                    documentoRepository.persist(doc);
                    builder.setDocumentId(doc.id);

                    if (authResult != null && !authResult.getErrors().isEmpty()) {
                        persistSriErrors(doc, authResult, "AUTORIZACION");
                    }

                    documentoRepository.flush();
                    errorLogRepository.flush();

                    LOG.infof("=== RETRY INVOICE COMPLETE: state=%s ===", authResult.getState());
                    responseObserver.onNext(builder.build());
                    responseObserver.onCompleted();
                    return;
                }

                // No signed XML in DB → fall through to generate new (shouldn't happen
                // normally)
                LOG.warn("Access key provided but no signed XML in DB, falling through to new invoice flow");
            }

            // ── NEW INVOICE FLOW: no access_key → generate everything ──
            LOG.infof("Request company RUC: %s", request.getCompany().getRuc());
            LOG.infof("Request invoiceDate: %s", request.getInvoiceDate());
            LOG.infof("Request lines count: %d", request.getLinesCount());

            // 1. Map to domain objects
            Company company = mapCompany(request.getCompany());
            Partner buyer = mapPartner(request.getBuyer());

            // 1a. Validate buyer identification
            String codigoSriTipo = tipoIdentificacionService.mapProtoToCodigoSri(
                    request.getBuyer().getIdentificationTypeValue());
            String validationError = tipoIdentificacionService.validateIdentificacion(
                    codigoSriTipo, request.getBuyer().getVat());
            if (validationError != null) {
                throw new IllegalArgumentException("Identificación del comprador inválida: " + validationError);
            }

            // 1b. Override productionEnvironment from DB empresa
            var empresaDb = empresaRepository.findByRuc(request.getCompany().getRuc())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Empresa not found for RUC: " + request.getCompany().getRuc()));
            company.setProductionEnvironment(empresaDb.isProduccion());

            // 2. Always generate sequential from DB (ignore request sequential to prevent
            // duplicates)
            String sequential = request.getSequential();
            if (sequential == null || sequential.isEmpty()) {
                sequential = puntoEmisionRepository.nextSequential(
                        empresaDb.id,
                        request.getEmissionPoint().getEntity(),
                        request.getEmissionPoint().getEmission(),
                        request.getEmissionPoint().getDeviceId(),
                        "01"); // 01 = Factura
                LOG.infof("Generated sequential=%s from DB", sequential);
            } else {
                LOG.infof("Using sequential from request: %s", sequential);
            }

            // 3. Generate access key
            String dateForKey = convertDateFormat(request.getInvoiceDate());
            AccessKey accessKey = accessKeyGenerator.generate(
                    dateForKey, DocumentType.INVOICE, company.getRuc(),
                    company.isProductionEnvironment(),
                    request.getEmissionPoint().getEntity(),
                    request.getEmissionPoint().getEmission(),
                    sequential);
            LOG.infof("Generated accessKey=%s", accessKey.getValue());

            // 4. Build XML
            InvoiceXmlBuilder.InvoiceData invoiceData = new InvoiceXmlBuilder.InvoiceData();
            invoiceData.company = company;
            invoiceData.accessKey = accessKey;
            invoiceData.buyer = buyer;
            invoiceData.emissionAddress = request.getEmissionPoint().getEmissionAddress();
            invoiceData.invoiceDate = request.getInvoiceDate();
            invoiceData.totalWithoutTax = toBigDecimal(request.getTotalWithoutTax());
            invoiceData.totalDiscount = toBigDecimal(request.getTotalDiscount());
            invoiceData.totalAmount = toBigDecimal(request.getTotalAmount());
            invoiceData.lines = mapInvoiceLines(request.getLinesList());
            invoiceData.taxTotals = mapTaxLines(request.getTaxTotalsList());
            invoiceData.payments = mapPayments(request.getPaymentsList());
            invoiceData.additionalInfo = mapAdditionalInfo(request.getAdditionalInfoList());
            invoiceData.reimbursements = mapReimbursements(request.getReimbursementsList());

            String xml = new InvoiceXmlBuilder().build(invoiceData);

            // 5. Sign XML
            String signedXml;
            if (request.getCertificate() != null && !request.getCertificate().getPkcs12Data().isEmpty()) {
                signedXml = signXml(xml, request.getCertificate());
            } else {
                var certOpt = certificadoRepository.findActivoByEmpresaId(empresaDb.id);
                if (certOpt.isEmpty()) {
                    throw new IllegalArgumentException(
                            "No active certificate found for empresa RUC: " + request.getCompany().getRuc());
                }
                var dbCert = certOpt.get();
                signedXml = xmlSigner.signXml(xml, dbCert.certificadoP12, dbCert.passwordCifrado,
                        dbCert.keyAlias != null ? dbCert.keyAlias : "");
            }

            // 6. Send to SRI and persist
            AuthorizationResult authResult = null;
            DocumentResponse.Builder responseBuilder = DocumentResponse.newBuilder()
                    .setAccessKey(accessKey.getValue())
                    .setSignedXml(signedXml)
                    .setSequential(sequential);

            if (request.getSendToSri()) {
                var confSri = resolveSriConfig(empresaDb.ambiente);
                authResult = sendAndAuthorize(signedXml, confSri.receptionUrl,
                        confSri.authorizationUrl, accessKey.getValue());
                applyAuthResult(responseBuilder, authResult);
            } else {
                responseBuilder.setSuccess(true);
            }

            // 7. Persist document to DB
            String tipoIdReceptor = mapIdentificationTypeToCode(request.getBuyer().getIdentificationTypeValue());
            var docEntity = persistDocument(
                    company.getRuc(),
                    request.getEmissionPoint().getEntity(),
                    request.getEmissionPoint().getEmission(),
                    "01", accessKey.getValue(), sequential, request.getInvoiceDate(),
                    buyer.getVat(), buyer.getName(), tipoIdReceptor, buyer.getEmail(),
                    toBigDecimal(request.getTotalWithoutTax()),
                    toBigDecimal(request.getTotalDiscount()),
                    toBigDecimal(request.getTotalAmount()),
                    company.isProductionEnvironment(),
                    xml, signedXml, authResult,
                    request.getLinesList(), request.getTaxTotalsList(), request.getPaymentsList());

            if (docEntity != null) {
                responseBuilder.setDocumentId(docEntity.id);
                if (authResult != null && !authResult.getErrors().isEmpty()) {
                    persistSriErrors(docEntity, authResult, "AUTORIZACION");
                }

                // Generate PDF RIDE if authorized (Factura)
                if (authResult != null && authResult.isSuccess() && docEntity.archivo != null) {
                    try {
                        byte[] pdfRide = rideGeneratorService.generateFacturaRide(docEntity);
                        docEntity.archivo.pdfRide = pdfRide;
                        archivoRepository.persist(docEntity.archivo);
                        LOG.info("PDF RIDE generated successfully for invoice " + accessKey.getValue());
                    } catch (Exception e) {
                        LOG.errorf(e, "Failed to generate PDF RIDE for invoice %s", accessKey.getValue());
                    }
                }
            }

            documentoRepository.flush();
            errorLogRepository.flush();

            LOG.info("=== GENERATE INVOICE SUCCESS ===");
            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();

        } catch (Throwable e) {
            LOG.errorf(e, "=== GENERATE INVOICE ERROR === %s: %s", e.getClass().getName(), e.getMessage());
            responseObserver.onNext(DocumentResponse.newBuilder()
                    .setSuccess(false)
                    .addErrors(e.getMessage() != null ? e.getMessage() : e.getClass().getName())
                    .build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Credit Note ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void generateCreditNote(CreditNoteRequest request, StreamObserver<DocumentResponse> responseObserver) {
        try {
            Company company = mapCompany(request.getCompany());
            Partner buyer = mapPartner(request.getBuyer());

            // Override productionEnvironment from DB
            var empresaCn = empresaRepository.findByRuc(company.getRuc())
                    .orElseThrow(() -> new IllegalArgumentException("Empresa not found for RUC: " + company.getRuc()));
            company.setProductionEnvironment(empresaCn.isProduccion());

            String sequential = getNextSequential(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    request.getEmissionPoint().getDeviceId(), "04");

            String dateForKey = convertDateFormat(request.getIssueDate());
            AccessKey accessKey = accessKeyGenerator.generate(dateForKey, DocumentType.CREDIT_NOTE, company.getRuc(),
                    company.isProductionEnvironment(), request.getEmissionPoint().getEntity(),
                    request.getEmissionPoint().getEmission(), sequential);

            CreditNoteXmlBuilder.CreditNoteData data = new CreditNoteXmlBuilder.CreditNoteData();
            data.company = company;
            data.accessKey = accessKey;
            data.buyer = buyer;
            data.emissionAddress = request.getEmissionPoint().getEmissionAddress();
            data.issueDate = request.getIssueDate();
            data.modifiedDocumentCode = request.getModifiedDocumentCode();
            data.modifiedDocumentNumber = request.getModifiedDocumentNumber();
            data.modifiedDocumentDate = request.getModifiedDocumentDate();
            data.reason = request.getReason();
            data.totalWithoutTax = toBigDecimal(request.getTotalWithoutTax());
            data.modificationValue = toBigDecimal(request.getModificationValue());
            data.lines = mapInvoiceLines(request.getLinesList());
            data.taxTotals = mapTaxLines(request.getTaxTotalsList());
            data.additionalInfo = mapAdditionalInfo(request.getAdditionalInfoList());

            String xml = new CreditNoteXmlBuilder().build(data);
            String signedXml = signXml(xml, request.getCertificate());

            AuthorizationResult authResult = null;
            DocumentResponse.Builder responseBuilder = DocumentResponse.newBuilder()
                    .setAccessKey(accessKey.getValue())
                    .setSignedXml(signedXml)
                    .setSequential(sequential);

            if (request.getSendToSri()) {
                var confSriCn = resolveSriConfig(empresaCn.ambiente);
                authResult = sendAndAuthorize(signedXml, confSriCn.receptionUrl, confSriCn.authorizationUrl,
                        accessKey.getValue());
                applyAuthResult(responseBuilder, authResult);
            } else {
                responseBuilder.setSuccess(true);
            }

            // Persist document
            String tipoIdReceptor = mapIdentificationTypeToCode(request.getBuyer().getIdentificationTypeValue());
            var docEntity = persistDocument(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    "04", accessKey.getValue(), sequential, request.getIssueDate(),
                    buyer.getVat(), buyer.getName(), tipoIdReceptor, buyer.getEmail(),
                    toBigDecimal(request.getTotalWithoutTax()), BigDecimal.ZERO,
                    toBigDecimal(request.getModificationValue()),
                    company.isProductionEnvironment(), xml, signedXml, authResult,
                    request.getLinesList(), request.getTaxTotalsList(), Collections.emptyList());

            if (docEntity != null) {
                responseBuilder.setDocumentId(docEntity.id);
                if (authResult != null && !authResult.getErrors().isEmpty()) {
                    persistSriErrors(docEntity, authResult, "AUTORIZACION");
                }
            }

            documentoRepository.flush();
            errorLogRepository.flush();

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error generating credit note");
            responseObserver.onNext(
                    DocumentResponse.newBuilder().setSuccess(false).addErrors("Error: " + e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Debit Note ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void generateDebitNote(DebitNoteRequest request, StreamObserver<DocumentResponse> responseObserver) {
        try {
            Company company = mapCompany(request.getCompany());
            Partner buyer = mapPartner(request.getBuyer());

            // Override productionEnvironment from DB
            var empresaDn = empresaRepository.findByRuc(company.getRuc())
                    .orElseThrow(() -> new IllegalArgumentException("Empresa not found for RUC: " + company.getRuc()));
            company.setProductionEnvironment(empresaDn.isProduccion());

            String sequential = getNextSequential(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    request.getEmissionPoint().getDeviceId(), "05");

            String dateForKey = convertDateFormat(request.getIssueDate());
            AccessKey accessKey = accessKeyGenerator.generate(dateForKey, DocumentType.DEBIT_NOTE, company.getRuc(),
                    company.isProductionEnvironment(), request.getEmissionPoint().getEntity(),
                    request.getEmissionPoint().getEmission(), sequential);

            DebitNoteXmlBuilder.DebitNoteData data = new DebitNoteXmlBuilder.DebitNoteData();
            data.company = company;
            data.accessKey = accessKey;
            data.buyer = buyer;
            data.emissionAddress = request.getEmissionPoint().getEmissionAddress();
            data.issueDate = request.getIssueDate();
            data.modifiedDocumentCode = request.getModifiedDocumentCode();
            data.modifiedDocumentNumber = request.getModifiedDocumentNumber();
            data.modifiedDocumentDate = request.getModifiedDocumentDate();
            data.totalWithoutTax = toBigDecimal(request.getTotalWithoutTax());
            data.totalValue = toBigDecimal(request.getTotalValue());
            data.reasons = request.getReasonsList().stream().map(r -> {
                DebitNoteXmlBuilder.ReasonData rd = new DebitNoteXmlBuilder.ReasonData();
                rd.reason = r.getReason();
                rd.value = toBigDecimal(r.getValue());
                return rd;
            }).collect(Collectors.toList());
            data.taxTotals = mapTaxLines(request.getTaxTotalsList());
            data.payments = mapPayments(request.getPaymentsList());
            data.additionalInfo = mapAdditionalInfo(request.getAdditionalInfoList());

            String xml = new DebitNoteXmlBuilder().build(data);
            String signedXml = signXml(xml, request.getCertificate());

            AuthorizationResult authResult = null;
            DocumentResponse.Builder responseBuilder = DocumentResponse.newBuilder()
                    .setAccessKey(accessKey.getValue())
                    .setSignedXml(signedXml)
                    .setSequential(sequential);

            if (request.getSendToSri()) {
                var confSriDn = resolveSriConfig(empresaDn.ambiente);
                authResult = sendAndAuthorize(signedXml, confSriDn.receptionUrl, confSriDn.authorizationUrl,
                        accessKey.getValue());
                applyAuthResult(responseBuilder, authResult);
            } else {
                responseBuilder.setSuccess(true);
            }

            // Persist document
            String tipoIdReceptor = mapIdentificationTypeToCode(request.getBuyer().getIdentificationTypeValue());
            var docEntity = persistDocument(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    "05", accessKey.getValue(), sequential, request.getIssueDate(),
                    buyer.getVat(), buyer.getName(), tipoIdReceptor, buyer.getEmail(),
                    toBigDecimal(request.getTotalWithoutTax()), BigDecimal.ZERO,
                    toBigDecimal(request.getTotalValue()),
                    company.isProductionEnvironment(), xml, signedXml, authResult,
                    Collections.emptyList(), request.getTaxTotalsList(), request.getPaymentsList());

            if (docEntity != null) {
                responseBuilder.setDocumentId(docEntity.id);
                if (authResult != null && !authResult.getErrors().isEmpty()) {
                    persistSriErrors(docEntity, authResult, "AUTORIZACION");
                }
            }

            documentoRepository.flush();
            errorLogRepository.flush();

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error generating debit note");
            responseObserver.onNext(
                    DocumentResponse.newBuilder().setSuccess(false).addErrors("Error: " + e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Purchase Liquidation ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void generatePurchaseLiquidation(PurchaseLiquidationRequest request,
            StreamObserver<DocumentResponse> responseObserver) {
        try {
            Company company = mapCompany(request.getCompany());
            Partner supplier = mapPartner(request.getSupplier());

            // Override productionEnvironment from DB
            var empresaLc = empresaRepository.findByRuc(company.getRuc())
                    .orElseThrow(() -> new IllegalArgumentException("Empresa not found for RUC: " + company.getRuc()));
            company.setProductionEnvironment(empresaLc.isProduccion());

            String sequential = getNextSequential(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    request.getEmissionPoint().getDeviceId(), "03");

            String dateForKey = convertDateFormat(request.getIssueDate());
            AccessKey accessKey = accessKeyGenerator.generate(dateForKey, DocumentType.PURCHASE_LIQUIDATION,
                    company.getRuc(),
                    company.isProductionEnvironment(), request.getEmissionPoint().getEntity(),
                    request.getEmissionPoint().getEmission(), sequential);

            PurchaseLiquidationXmlBuilder.PurchaseLiquidationData data = new PurchaseLiquidationXmlBuilder.PurchaseLiquidationData();
            data.company = company;
            data.accessKey = accessKey;
            data.supplier = supplier;
            data.emissionAddress = request.getEmissionPoint().getEmissionAddress();
            data.issueDate = request.getIssueDate();
            data.totalWithoutTax = toBigDecimal(request.getTotalWithoutTax());
            data.totalDiscount = toBigDecimal(request.getTotalDiscount());
            data.totalAmount = toBigDecimal(request.getTotalAmount());
            data.lines = mapInvoiceLines(request.getLinesList());
            data.taxTotals = mapTaxLines(request.getTaxTotalsList());
            data.payments = mapPayments(request.getPaymentsList());
            data.additionalInfo = mapAdditionalInfo(request.getAdditionalInfoList());
            data.reimbursements = mapReimbursements(request.getReimbursementsList());

            String xml = new PurchaseLiquidationXmlBuilder().build(data);
            String signedXml = signXml(xml, request.getCertificate());

            AuthorizationResult authResult = null;
            DocumentResponse.Builder responseBuilder = DocumentResponse.newBuilder()
                    .setAccessKey(accessKey.getValue())
                    .setSignedXml(signedXml)
                    .setSequential(sequential);

            if (request.getSendToSri()) {
                var confSriLc = resolveSriConfig(empresaLc.ambiente);
                authResult = sendAndAuthorize(signedXml, confSriLc.receptionUrl, confSriLc.authorizationUrl,
                        accessKey.getValue());
                applyAuthResult(responseBuilder, authResult);
            } else {
                responseBuilder.setSuccess(true);
            }

            // Persist document
            String tipoIdReceptor = mapIdentificationTypeToCode(request.getSupplier().getIdentificationTypeValue());
            var docEntity = persistDocument(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    "03", accessKey.getValue(), sequential, request.getIssueDate(),
                    supplier.getVat(), supplier.getName(), tipoIdReceptor, supplier.getEmail(),
                    toBigDecimal(request.getTotalWithoutTax()),
                    toBigDecimal(request.getTotalDiscount()),
                    toBigDecimal(request.getTotalAmount()),
                    company.isProductionEnvironment(), xml, signedXml, authResult,
                    request.getLinesList(), request.getTaxTotalsList(), request.getPaymentsList());

            if (docEntity != null) {
                responseBuilder.setDocumentId(docEntity.id);
                if (authResult != null && !authResult.getErrors().isEmpty()) {
                    persistSriErrors(docEntity, authResult, "AUTORIZACION");
                }
            }

            documentoRepository.flush();
            errorLogRepository.flush();

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error generating purchase liquidation");
            responseObserver.onNext(
                    DocumentResponse.newBuilder().setSuccess(false).addErrors("Error: " + e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Withhold ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void generateWithhold(WithholdRequest request, StreamObserver<DocumentResponse> responseObserver) {
        try {
            Company company = mapCompany(request.getCompany());
            Partner subject = mapPartner(request.getSubject());

            // Override productionEnvironment from DB
            var empresaRet = empresaRepository.findByRuc(company.getRuc())
                    .orElseThrow(() -> new IllegalArgumentException("Empresa not found for RUC: " + company.getRuc()));
            company.setProductionEnvironment(empresaRet.isProduccion());

            String sequential = getNextSequential(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    request.getEmissionPoint().getDeviceId(), "07");

            String dateForKey = convertDateFormat(request.getIssueDate());
            AccessKey accessKey = accessKeyGenerator.generate(dateForKey, DocumentType.WITHHOLD, company.getRuc(),
                    company.isProductionEnvironment(), request.getEmissionPoint().getEntity(),
                    request.getEmissionPoint().getEmission(), sequential);

            WithholdXmlBuilder.WithholdData data = new WithholdXmlBuilder.WithholdData();
            data.company = company;
            data.accessKey = accessKey;
            data.subject = subject;
            data.emissionAddress = request.getEmissionPoint().getEmissionAddress();
            data.issueDate = request.getIssueDate();
            data.fiscalPeriod = request.getFiscalPeriod();
            data.additionalInfo = mapAdditionalInfo(request.getAdditionalInfoList());
            data.taxSupportDetails = mapTaxSupportDetails(request.getTaxSupportDetailsList());

            if (request.hasForeignData()) {
                data.foreignData = mapForeignData(request.getForeignData());
            }

            String xml = new WithholdXmlBuilder().build(data);
            String signedXml = signXml(xml, request.getCertificate());

            AuthorizationResult authResult = null;
            DocumentResponse.Builder responseBuilder = DocumentResponse.newBuilder()
                    .setAccessKey(accessKey.getValue())
                    .setSignedXml(signedXml)
                    .setSequential(sequential);

            if (request.getSendToSri()) {
                var confSriRet = resolveSriConfig(empresaRet.ambiente);
                authResult = sendAndAuthorize(signedXml, confSriRet.receptionUrl, confSriRet.authorizationUrl,
                        accessKey.getValue());
                applyAuthResult(responseBuilder, authResult);
            } else {
                responseBuilder.setSuccess(true);
            }

            // Persist document (withhold has no lines/taxes in the same format)
            String tipoIdReceptor = mapIdentificationTypeToCode(request.getSubject().getIdentificationTypeValue());
            var docEntity = persistDocument(company.getRuc(),
                    request.getEmissionPoint().getEntity(), request.getEmissionPoint().getEmission(),
                    "07", accessKey.getValue(), sequential, request.getIssueDate(),
                    subject.getVat(), subject.getName(), tipoIdReceptor, subject.getEmail(),
                    BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                    company.isProductionEnvironment(), xml, signedXml, authResult,
                    Collections.emptyList(), Collections.emptyList(), Collections.emptyList());

            if (docEntity != null) {
                responseBuilder.setDocumentId(docEntity.id);
                if (authResult != null && !authResult.getErrors().isEmpty()) {
                    persistSriErrors(docEntity, authResult, "AUTORIZACION");
                }
            }

            documentoRepository.flush();
            errorLogRepository.flush();

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error generating withhold");
            responseObserver.onNext(
                    DocumentResponse.newBuilder().setSuccess(false).addErrors("Error: " + e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Authorization Check ====================

    @Override
    public void checkAuthorization(AuthorizationRequest request,
            StreamObserver<AuthorizationResponse> responseObserver) {
        try {
            // Extract RUC from access key (positions 10-23) to find empresa
            String rucFromKey = request.getAccessKey().substring(10, 23);
            var empresaAuth = empresaRepository.findByRuc(rucFromKey)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Empresa not found for RUC from access key: " + rucFromKey));
            var confSriAuth = resolveSriConfig(empresaAuth.ambiente);
            AuthorizationResult result = sriClient.checkAuthorization(request.getAccessKey(),
                    confSriAuth.authorizationUrl);
            AuthorizationResponse.Builder response = AuthorizationResponse.newBuilder()
                    .setSuccess(result.isSuccess())
                    .setState(result.getState() != null ? result.getState() : "")
                    .setAuthorizationNumber(
                            result.getAuthorizationNumber() != null ? result.getAuthorizationNumber() : "")
                    .setAuthorizationDate(result.getAuthorizationDate() != null ? result.getAuthorizationDate() : "")
                    .addAllErrors(result.getErrors())
                    .addAllWarnings(result.getWarnings());
            responseObserver.onNext(response.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error checking authorization");
            responseObserver.onNext(
                    AuthorizationResponse.newBuilder().setSuccess(false).addErrors("Error: " + e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Cancel ====================

    @Override
    public void cancelDocument(CancelRequest request, StreamObserver<CancelResponse> responseObserver) {
        try {
            String rucFromCancelKey = request.getAccessKey().substring(10, 23);
            var empresaCancel = empresaRepository.findByRuc(rucFromCancelKey)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Empresa not found for RUC from access key: " + rucFromCancelKey));
            var confSriCancel = resolveSriConfig(empresaCancel.ambiente);
            AuthorizationResult result = sriClient.checkAuthorization(request.getAccessKey(),
                    confSriCancel.authorizationUrl);
            CancelResponse response = CancelResponse.newBuilder()
                    .setSuccess(true)
                    .setStillAuthorized("AUTORIZADO".equals(result.getState()))
                    .addAllErrors(result.getErrors())
                    .build();
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onNext(
                    CancelResponse.newBuilder().setSuccess(false).addErrors("Error: " + e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Batch Authorization Processing ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    public void processPendingDocuments(BatchProcessRequest request,
            StreamObserver<BatchProcessResponse> responseObserver) {
        try {
            List<DocumentStatusResult> results = new ArrayList<>();
            for (String accessKey : request.getAccessKeysList()) {
                DocumentStatusResult result = syncDocumentAuthorizationWithSri(accessKey);
                results.add(result);
            }
            responseObserver.onNext(BatchProcessResponse.newBuilder().addAllResults(results).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error batch processing documents");
            responseObserver.onError(io.grpc.Status.INTERNAL.withDescription(e.getMessage()).asException());
        }
    }

    /**
     * Sycnhronizes a document authorization status with SRI.
     * Reusable across the application.
     */
    @Transactional
    public DocumentStatusResult syncDocumentAuthorizationWithSri(String accessKey) {
        DocumentStatusResult.Builder builder = DocumentStatusResult.newBuilder().setAccessKey(accessKey);

        var doc = documentoRepository.find("claveAcceso", accessKey).firstResult();
        if (doc == null) {
            return builder.setSuccess(false)
                    .setState("NO ENCONTRADO")
                    .setMessage("Documento no encontrado en base de datos local")
                    .build();
        }

        if ("AUTORIZADO".equals(doc.estado)) {
            return builder.setSuccess(true)
                    .setState(doc.estado)
                    .setMessage("Ya estaba autorizada")
                    .setAuthorizationNumber(doc.numeroAutorizacion != null ? doc.numeroAutorizacion : "")
                    .setAuthorizationDate(doc.fechaAutorizacion != null
                            ? doc.fechaAutorizacion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy H:mm:ss"))
                            : "")
                    .build();
        }

        try {
            String authUrl = resolveSriConfig(doc.empresa.ambiente).authorizationUrl;
            AuthorizationResult result = sriClient.checkAuthorization(accessKey, authUrl);

            if (result.isSuccess() && "AUTORIZADO".equals(result.getState())) {
                doc.estado = "AUTORIZADO";
                doc.numeroAutorizacion = result.getAuthorizationNumber();
                if (result.getAuthorizationDate() != null && !result.getAuthorizationDate().isEmpty()) {
                    try {
                        doc.fechaAutorizacion = LocalDateTime.parse(
                                result.getAuthorizationDate(),
                                DateTimeFormatter.ofPattern("dd/MM/yyyy H:mm:ss"));
                    } catch (Exception e) {
                        LOG.warnf("Could not parse auth date: %s", result.getAuthorizationDate());
                    }
                }
                if (doc.archivo != null && result.getAuthorizationXml() != null) {
                    doc.archivo.xmlAutorizacion = result.getAuthorizationXml();
                }

                // Generate and save PDF RIDE automatically if Factura
                if ("01".equals(doc.tipoDocumento) && doc.archivo != null) {
                    try {
                        byte[] pdfRide = rideGeneratorService.generateFacturaRide(doc);
                        doc.archivo.pdfRide = pdfRide;
                        LOG.info("PDF RIDE successfully generated and attached to DocumentoArchivoEntity.");
                    } catch (Exception e) {
                        LOG.error("Failed to generate PDF RIDE: " + e.getMessage(), e);
                    }
                }

                documentoRepository.persistAndFlush(doc);

                return builder.setSuccess(true)
                        .setState(doc.estado)
                        .setMessage("Autorizada exitosamente")
                        .setAuthorizationNumber(doc.numeroAutorizacion)
                        .setAuthorizationDate(result.getAuthorizationDate())
                        .build();
            } else {
                doc.estado = resolveEstado(result);
                documentoRepository.persistAndFlush(doc);
                if (result.getErrors() != null && !result.getErrors().isEmpty()) {
                    persistSriErrors(doc, result, "AUTORIZACION");
                    errorLogRepository.flush();
                }
                return builder.setSuccess(false)
                        .setState(doc.estado)
                        .setMessage("Rechazada o en proceso por SRI")
                        .addAllErrors(result.getErrors() != null ? result.getErrors() : Collections.emptyList())
                        .build();
            }
        } catch (Exception e) {
            LOG.errorf(e, "Error syncing document %s", accessKey);
            return builder.setSuccess(false)
                    .setState(doc.estado)
                    .setMessage("Error interno al consultar SRI: " + e.getMessage())
                    .build();
        }
    }

    // ==================== Generate Access Key ====================

    @Override
    public void generateAccessKey(AccessKeyRequest request, StreamObserver<AccessKeyResponse> responseObserver) {
        try {
            AccessKey key = accessKeyGenerator.generate(
                    request.getDate(), request.getDocumentCode(), request.getRuc(),
                    request.getProduction(), request.getEntity(), request.getEmission(), request.getSequential());
            responseObserver.onNext(AccessKeyResponse.newBuilder().setAccessKey(key.getValue()).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(io.grpc.Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asException());
        }
    }

    // ==================== Generate Signed XML ====================

    @Override
    public void generateSignedXml(GenerateSignedXmlRequest request,
            StreamObserver<GenerateSignedXmlResponse> responseObserver) {
        try {
            // Delegate based on document type
            switch (request.getDocumentCase()) {
                case INVOICE:
                    handleSignedXmlForInvoice(request.getInvoice(), responseObserver);
                    break;
                case CREDIT_NOTE:
                    handleSignedXmlForCreditNote(request.getCreditNote(), responseObserver);
                    break;
                case DEBIT_NOTE:
                    handleSignedXmlForDebitNote(request.getDebitNote(), responseObserver);
                    break;
                case PURCHASE_LIQUIDATION:
                    handleSignedXmlForPurchaseLiquidation(request.getPurchaseLiquidation(), responseObserver);
                    break;
                case WITHHOLD:
                    handleSignedXmlForWithhold(request.getWithhold(), responseObserver);
                    break;
                default:
                    responseObserver.onNext(GenerateSignedXmlResponse.newBuilder()
                            .setSuccess(false).addErrors("No document type specified").build());
                    responseObserver.onCompleted();
            }
        } catch (Exception e) {
            responseObserver.onNext(GenerateSignedXmlResponse.newBuilder()
                    .setSuccess(false).addErrors("Error: " + e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Emission Point Configuration ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void saveEmissionPoint(SaveEmissionPointRequest request,
            StreamObserver<SaveEmissionPointResponse> responseObserver) {
        try {
            var empresaOpt = empresaRepository.findByRuc(request.getRucEmpresa());
            if (empresaOpt.isEmpty()) {
                throw new IllegalArgumentException("No se encontró empresa con el RUC especificado.");
            }

            var peOpt = puntoEmisionRepository.findByEmpresaAndCodigos(
                    empresaOpt.get().id, request.getEstablecimiento(), request.getPuntoEmision(),
                    request.getDeviceId());

            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity pe;
            if (peOpt.isPresent()) {
                pe = peOpt.get();
            } else {
                pe = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity();
                pe.empresa = empresaOpt.get();
                pe.establecimiento = request.getEstablecimiento();
                pe.puntoEmision = request.getPuntoEmision();
                pe.deviceId = request.getDeviceId();
                pe.secuenciales = "{}";
            }

            // Save user_id (Keycloak UUID)
            if (request.getUserId() != null && !request.getUserId().isEmpty()) {
                pe.idUser = request.getUserId();
            }

            if (request.getDireccionEmision() != null && !request.getDireccionEmision().isEmpty()) {
                pe.direccionEmision = request.getDireccionEmision();
            }
            pe.activo = request.getActivo();

            // Setup sequence map
            java.util.Map<String, Object> seqMap = new java.util.HashMap<>();
            com.fasterxml.jackson.databind.ObjectMapper om = new com.fasterxml.jackson.databind.ObjectMapper();

            // If it's an update, preserve existing sequences not mentioned in the request
            if (pe.secuenciales != null && !pe.secuenciales.isEmpty() && !pe.secuenciales.equals("{}")) {
                try {
                    seqMap = om.readValue(pe.secuenciales,
                            new com.fasterxml.jackson.core.type.TypeReference<java.util.Map<String, Object>>() {
                            });
                } catch (Exception ignored) {
                }
            }

            // Apply requested sequences
            for (DocumentSequence seq : request.getSequencesList()) {
                seqMap.put(seq.getDocumentCode(), seq.getInitialSequence());
            }

            pe.secuenciales = om.writeValueAsString(seqMap);
            puntoEmisionRepository.persistAndFlush(pe);

            responseObserver.onNext(SaveEmissionPointResponse.newBuilder()
                    .setSuccess(true)
                    .setEmissionPointId(pe.id)
                    .setMessage("Punto de emisión configurado exitosamente.")
                    .build());
            responseObserver.onCompleted();

        } catch (Exception e) {
            LOG.errorf(e, "Error configurando punto de emisión");
            responseObserver.onNext(SaveEmissionPointResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage(e.getMessage() != null ? e.getMessage() : "Error desconocido")
                    .build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Get Company By Device ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    public void getCompanyByDevice(GetCompanyByDeviceRequest request,
            StreamObserver<GetCompanyByDeviceResponse> responseObserver) {
        try {
            if (request.getDeviceId().isEmpty()) {
                throw new IllegalArgumentException("device_id es requerido.");
            }

            // Validate user is not already configured on another device
            String userId = request.getUserId();
            if (userId != null && !userId.isEmpty()) {
                var conflicting = puntoEmisionRepository.findByUserIdAndNotDeviceId(userId, request.getDeviceId());
                if (conflicting.isPresent()) {
                    var conflict = conflicting.get();
                    responseObserver.onNext(GetCompanyByDeviceResponse.newBuilder()
                            .setSuccess(false)
                            .setMessage(
                                    "El usuario ya tiene un punto de emisión configurado en otro dispositivo (device_id: "
                                            + conflict.deviceId + ")")
                            .build());
                    responseObserver.onCompleted();
                    return;
                }
            }

            var peOpt = puntoEmisionRepository.findByDeviceId(request.getDeviceId());
            if (peOpt.isEmpty()) {
                responseObserver.onNext(GetCompanyByDeviceResponse.newBuilder()
                        .setSuccess(false)
                        .setMessage("No se encontró un punto de emisión para el device_id: " + request.getDeviceId())
                        .build());
                responseObserver.onCompleted();
                return;
            }

            var pe = peOpt.get();
            var empresa = pe.empresa;

            // Parse sequences from JSONB
            var responseBuilder = GetCompanyByDeviceResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage("OK")
                    .setRuc(empresa.ruc != null ? empresa.ruc : "")
                    .setRazonSocial(empresa.razonSocial != null ? empresa.razonSocial : "")
                    .setNombreComercial(empresa.nombreComercial != null ? empresa.nombreComercial : "")
                    .setDireccionMatriz(empresa.direccionMatriz != null ? empresa.direccionMatriz : "")
                    .setDireccionEstablecimiento(pe.direccionEmision != null ? pe.direccionEmision : "")
                    .setCodEstablecimiento(pe.establecimiento != null ? pe.establecimiento : "")
                    .setPuntoEmision(pe.puntoEmision != null ? pe.puntoEmision : "")
                    .setObligadoContabilidad(
                            empresa.obligadoContabilidad != null && empresa.obligadoContabilidad ? 1 : 0)
                    .setContribuyenteEspecial(
                            empresa.contribuyenteEspecial != null ? empresa.contribuyenteEspecial : "")
                    .setAmbiente(empresa.ambiente != null ? empresa.ambiente : "")
                    .setTipoEmision("1")
                    .setRegimenMicroempresa(empresa.regimen != null ? empresa.regimen : "")
                    .setEmail(empresa.email != null ? empresa.email : "")
                    .setTelefono(empresa.telefono != null ? empresa.telefono : "")
                    .setDeviceId(pe.deviceId != null ? pe.deviceId : "")
                    .setCompanyId(empresa.id);

            // Parse sequences
            if (pe.secuenciales != null && !pe.secuenciales.isEmpty() && !pe.secuenciales.equals("{}")) {
                try {
                    com.fasterxml.jackson.databind.ObjectMapper om = new com.fasterxml.jackson.databind.ObjectMapper();
                    @SuppressWarnings("unchecked")
                    java.util.Map<String, Object> seqMap = om.readValue(pe.secuenciales, java.util.Map.class);
                    for (var entry : seqMap.entrySet()) {
                        int seqVal = 0;
                        if (entry.getValue() instanceof Number) {
                            seqVal = ((Number) entry.getValue()).intValue();
                        }
                        responseBuilder.addSequences(DocumentSequence.newBuilder()
                                .setDocumentCode(entry.getKey())
                                .setInitialSequence(seqVal)
                                .build());
                    }
                } catch (Exception e) {
                    LOG.warnf("Error parsing sequences for device %s: %s", request.getDeviceId(), e.getMessage());
                }
            }

            // Lookup active certificate
            var certOpt = certificadoRepository.findActivoByEmpresaId(empresa.id);
            if (certOpt.isPresent()) {
                var cert = certOpt.get();
                responseBuilder.setHasCertificate(true)
                        .setCertificateFileName(cert.nombreAlias != null ? cert.nombreAlias : "")
                        .setCertificatePassword(cert.passwordCifrado != null ? cert.passwordCifrado : "");
            } else {
                responseBuilder.setHasCertificate(false);
            }

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();

        } catch (Exception e) {
            LOG.errorf(e, "Error getting company by device_id");
            responseObserver.onNext(GetCompanyByDeviceResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage(e.getMessage() != null ? e.getMessage() : "Error desconocido")
                    .build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Company Management ====================

    @Override
    @jakarta.transaction.Transactional
    public void saveCompany(SaveCompanyRequest request, StreamObserver<SaveCompanyResponse> responseObserver) {
        try {
            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.EmpresaEntity entity;
            if (request.getId() > 0) {
                entity = empresaRepository.findById(request.getId());
                if (entity == null) {
                    throw new IllegalArgumentException("Company with ID " + request.getId() + " not found");
                }
            } else {
                entity = empresaRepository.findByRuc(request.getRuc())
                        .orElse(new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.EmpresaEntity());
            }

            entity.ruc = request.getRuc();
            entity.razonSocial = request.getRazonSocial();
            entity.nombreComercial = request.getNombreComercial();
            entity.direccionMatriz = request.getDireccionMatriz();
            entity.ambiente = request.getAmbiente();
            entity.contribuyenteEspecial = request.getContribuyenteEspecial();
            entity.obligadoContabilidad = request.getObligadoContabilidad() == 1;
            entity.regimen = request.getRegimenMicroempresa().isEmpty() ? "REGULAR" : request.getRegimenMicroempresa();
            entity.email = request.getEmail();
            entity.telefono = request.getTelefono();

            // Add or update the default emission point if needed
            if (!request.getCodEstablecimiento().isEmpty() && !request.getPuntoEmision().isEmpty()) {
                if (entity.puntosEmision == null) {
                    entity.puntosEmision = new ArrayList<>();
                }

                boolean found = false;
                String deviceId = request.getDeviceId().isEmpty() ? "default" : request.getDeviceId();
                com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity targetPe = null;
                for (com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity pe : entity.puntosEmision) {
                    if (pe.establecimiento.equals(request.getCodEstablecimiento())
                            && pe.puntoEmision.equals(request.getPuntoEmision())
                            && pe.deviceId.equals(deviceId)) {
                        pe.direccionEmision = request.getDireccionEstablecimiento();
                        // Update user_id if provided
                        if (!request.getUserId().isEmpty()) {
                            pe.idUser = request.getUserId();
                        }
                        targetPe = pe;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity newPe = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity();
                    newPe.empresa = entity;
                    newPe.establecimiento = request.getCodEstablecimiento();
                    newPe.puntoEmision = request.getPuntoEmision();
                    newPe.deviceId = deviceId;
                    newPe.direccionEmision = request.getDireccionEstablecimiento();
                    // Set user_id from request
                    if (!request.getUserId().isEmpty()) {
                        newPe.idUser = request.getUserId();
                    }
                    entity.puntosEmision.add(newPe);
                    targetPe = newPe;
                }

                // Apply initial sequences if provided
                if (targetPe != null && request.getSequencesCount() > 0) {
                    try {
                        com.fasterxml.jackson.databind.ObjectMapper om = new com.fasterxml.jackson.databind.ObjectMapper();
                        java.util.Map<String, Object> seqMap = new java.util.HashMap<>();
                        if (targetPe.secuenciales != null && !targetPe.secuenciales.isEmpty()
                                && !targetPe.secuenciales.equals("{}")) {
                            seqMap = om.readValue(targetPe.secuenciales,
                                    new com.fasterxml.jackson.core.type.TypeReference<java.util.Map<String, Object>>() {
                                    });
                        }
                        for (DocumentSequence seq : request.getSequencesList()) {
                            seqMap.put(seq.getDocumentCode(), seq.getInitialSequence());
                        }
                        targetPe.secuenciales = om.writeValueAsString(seqMap);
                    } catch (Exception e) {
                        LOG.warnf("Could not apply sequences: %s", e.getMessage());
                    }
                }
            }

            empresaRepository.persist(entity);

            responseObserver.onNext(SaveCompanyResponse.newBuilder()
                    .setSuccess(true)
                    .setCompanyId(entity.id)
                    .setMessage("Company saved successfully")
                    .build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error saving company");
            responseObserver.onNext(SaveCompanyResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage("Error: " + e.getMessage())
                    .build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Certificate Management ====================

    @Override
    @jakarta.transaction.Transactional
    public void uploadCertificate(UploadCertificateRequest request,
            StreamObserver<UploadCertificateResponse> responseObserver) {
        try {
            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.EmpresaEntity empresa = empresaRepository
                    .findByRuc(request.getRuc())
                    .orElseThrow(
                            () -> new IllegalArgumentException("Company with RUC " + request.getRuc() + " not found"));

            // Deactivate previous certificates
            if (empresa.certificados != null) {
                empresa.certificados.forEach(c -> c.activo = false);
            } else {
                empresa.certificados = new ArrayList<>();
            }

            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.CertificadoDigitalEntity cert = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.CertificadoDigitalEntity();
            cert.empresa = empresa;
            cert.nombreAlias = request.getFileName();
            cert.certificadoP12 = request.getP12Data().toByteArray();
            cert.passwordCifrado = request.getPassword(); // Assuming it's already encrypted correctly or will be
            String alias = request.getKeyAlias();
            cert.keyAlias = (alias == null || alias.isEmpty() || alias.equals("default")) ? null : alias;
            cert.activo = true;

            empresa.certificados.add(cert);
            certificadoRepository.persist(cert);

            responseObserver.onNext(UploadCertificateResponse.newBuilder()
                    .setSuccess(true)
                    .setCertificateId(cert.id)
                    .setMessage("Certificate uploaded successfully")
                    .build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error uploading certificate");
            responseObserver.onNext(UploadCertificateResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage("Error: " + e.getMessage())
                    .build());
            responseObserver.onCompleted();
        }
    }

    private void handleSignedXmlForInvoice(InvoiceRequest request,
            StreamObserver<GenerateSignedXmlResponse> responseObserver) throws Exception {
        Company company = mapCompany(request.getCompany());

        // Override productionEnvironment from DB
        var empresaXml = empresaRepository.findByRuc(company.getRuc())
                .orElseThrow(() -> new IllegalArgumentException("Empresa not found for RUC: " + company.getRuc()));
        company.setProductionEnvironment(empresaXml.isProduccion());

        String dateForKey = convertDateFormat(request.getInvoiceDate());
        AccessKey accessKey = accessKeyGenerator.generate(dateForKey, DocumentType.INVOICE, company.getRuc(),
                company.isProductionEnvironment(), request.getEmissionPoint().getEntity(),
                request.getEmissionPoint().getEmission(), request.getSequential());

        InvoiceXmlBuilder.InvoiceData invoiceData = new InvoiceXmlBuilder.InvoiceData();
        invoiceData.company = company;
        invoiceData.accessKey = accessKey;
        invoiceData.buyer = mapPartner(request.getBuyer());
        invoiceData.emissionAddress = request.getEmissionPoint().getEmissionAddress();
        invoiceData.invoiceDate = request.getInvoiceDate();
        invoiceData.totalWithoutTax = toBigDecimal(request.getTotalWithoutTax());
        invoiceData.totalDiscount = toBigDecimal(request.getTotalDiscount());
        invoiceData.totalAmount = toBigDecimal(request.getTotalAmount());
        invoiceData.lines = mapInvoiceLines(request.getLinesList());
        invoiceData.taxTotals = mapTaxLines(request.getTaxTotalsList());
        invoiceData.payments = mapPayments(request.getPaymentsList());
        invoiceData.additionalInfo = mapAdditionalInfo(request.getAdditionalInfoList());

        String xml = new InvoiceXmlBuilder().build(invoiceData);
        String signedXml = signXml(xml, request.getCertificate());

        responseObserver.onNext(GenerateSignedXmlResponse.newBuilder()
                .setSuccess(true).setSignedXml(signedXml).setAccessKey(accessKey.getValue()).build());
        responseObserver.onCompleted();
    }

    // Simplified handlers for other document types (delegate to main methods)
    private void handleSignedXmlForCreditNote(CreditNoteRequest request,
            StreamObserver<GenerateSignedXmlResponse> observer) throws Exception {
        // Reuse generateCreditNote but without sending to SRI
        CreditNoteRequest modified = CreditNoteRequest.newBuilder(request).setSendToSri(false).build();
        generateCreditNote(modified, new DelegatingObserver<>(observer));
    }

    private void handleSignedXmlForDebitNote(DebitNoteRequest request,
            StreamObserver<GenerateSignedXmlResponse> observer) throws Exception {
        DebitNoteRequest modified = DebitNoteRequest.newBuilder(request).setSendToSri(false).build();
        generateDebitNote(modified, new DelegatingObserver<>(observer));
    }

    private void handleSignedXmlForPurchaseLiquidation(PurchaseLiquidationRequest request,
            StreamObserver<GenerateSignedXmlResponse> observer) throws Exception {
        PurchaseLiquidationRequest modified = PurchaseLiquidationRequest.newBuilder(request).setSendToSri(false)
                .build();
        generatePurchaseLiquidation(modified, new DelegatingObserver<>(observer));
    }

    private void handleSignedXmlForWithhold(WithholdRequest request, StreamObserver<GenerateSignedXmlResponse> observer)
            throws Exception {
        WithholdRequest modified = WithholdRequest.newBuilder(request).setSendToSri(false).build();
        generateWithhold(modified, new DelegatingObserver<>(observer));
    }

    /**
     * Adapter that converts DocumentResponse to GenerateSignedXmlResponse.
     */
    private static class DelegatingObserver<R> implements StreamObserver<DocumentResponse> {
        private final StreamObserver<GenerateSignedXmlResponse> delegate;

        DelegatingObserver(StreamObserver<GenerateSignedXmlResponse> delegate) {
            this.delegate = delegate;
        }

        @Override
        public void onNext(DocumentResponse value) {
            delegate.onNext(GenerateSignedXmlResponse.newBuilder()
                    .setSuccess(value.getSuccess())
                    .setSignedXml(value.getSignedXml())
                    .setAccessKey(value.getAccessKey())
                    .addAllErrors(value.getErrorsList())
                    .build());
        }

        @Override
        public void onError(Throwable t) {
            delegate.onError(t);
        }

        @Override
        public void onCompleted() {
            delegate.onCompleted();
        }
    }

    // ==================== Product Management ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void saveProduct(SaveProductRequest request, StreamObserver<SaveProductResponse> responseObserver) {
        try {
            com.ec.einvoicing.domain.model.Producto p = new com.ec.einvoicing.domain.model.Producto();
            p.setId(request.getProduct().getId() > 0 ? request.getProduct().getId() : null);
            p.setEmpresaId(request.getProduct().getEmpresaId());
            p.setCodigoPrincipal(request.getProduct().getCodigoPrincipal());
            p.setCodigoAuxiliar(request.getProduct().getCodigoAuxiliar());
            p.setNombre(request.getProduct().getNombre());
            p.setPrecioUnitario(request.getProduct().getPrecioUnitario());
            p.setTipoProducto(request.getProduct().getTipoProducto());
            p.setCodigoPorcentajeIva(request.getProduct().getCodigoPorcentajeIva());
            p.setTarifaIva(request.getProduct().getTarifaIva());
            p.setCodBarra(request.getProduct().getCodBarra());
            p.setActivo(request.getProduct().getActivo());

            p = productoService.save(p);

            responseObserver.onNext(SaveProductResponse.newBuilder().setSuccess(true).setProductId(p.getId()).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error saving product");
            responseObserver
                    .onNext(SaveProductResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void getProduct(GetProductRequest request, StreamObserver<GetProductResponse> responseObserver) {
        try {
            com.ec.einvoicing.domain.model.Producto p = null;
            if (request.getProductId() > 0) {
                p = productoService.getById(request.getProductId());
            } else if (!request.getCodigoPrincipal().isEmpty()) {
                p = productoService.getByEmpresaAndCodigo(request.getEmpresaId(), request.getCodigoPrincipal());
            }

            if (p != null) {
                responseObserver
                        .onNext(GetProductResponse.newBuilder().setSuccess(true).setProduct(mapProduct(p)).build());
            } else {
                responseObserver.onNext(
                        GetProductResponse.newBuilder().setSuccess(false).setMessage("Product not found").build());
            }
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error getting product");
            responseObserver
                    .onNext(GetProductResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void getProductByBarcode(GetProductByBarcodeRequest request,
            StreamObserver<GetProductResponse> responseObserver) {
        try {
            com.ec.einvoicing.domain.model.Producto p = null;
            if (request.getEmpresaId() > 0 && request.getCodBarra() != null && !request.getCodBarra().isEmpty()) {
                p = productoService.getByEmpresaAndCodBarra(request.getEmpresaId(), request.getCodBarra());
            }

            if (p != null) {
                responseObserver
                        .onNext(GetProductResponse.newBuilder().setSuccess(true).setProduct(mapProduct(p)).build());
            } else {
                responseObserver.onNext(
                        GetProductResponse.newBuilder().setSuccess(false).setMessage("Product not found").build());
            }
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error getting product by barcode");
            responseObserver
                    .onNext(GetProductResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void listProducts(ListProductsRequest request, StreamObserver<ListProductsResponse> responseObserver) {
        try {
            int page = request.getPage() > 0 ? request.getPage() : 0;
            int size = request.getSize() > 0 ? request.getSize() : 5;

            var result = productoService.listByEmpresa(request.getEmpresaId(), request.getOnlyActive(), page, size);

            ListProductsResponse.Builder builder = ListProductsResponse.newBuilder()
                    .setSuccess(true)
                    .setTotalElements((int) result.getTotalElements())
                    .setTotalPages(result.getTotalPages())
                    .setCurrentPage(result.getCurrentPage());

            for (com.ec.einvoicing.domain.model.Producto p : result.getData()) {
                builder.addProducts(mapProduct(p));
            }
            responseObserver.onNext(builder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error listing products");
            responseObserver
                    .onNext(ListProductsResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void deleteProduct(DeleteProductRequest request, StreamObserver<DeleteProductResponse> responseObserver) {
        try {
            productoService.delete(request.getProductId());
            responseObserver.onNext(DeleteProductResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error deleting product");
            responseObserver
                    .onNext(DeleteProductResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    private ProductInfo mapProduct(com.ec.einvoicing.domain.model.Producto p) {
        ProductInfo.Builder b = ProductInfo.newBuilder()
                .setId(p.getId())
                .setEmpresaId(p.getEmpresaId() != null ? p.getEmpresaId() : 0)
                .setCodigoPrincipal(p.getCodigoPrincipal() != null ? p.getCodigoPrincipal() : "")
                .setCodigoAuxiliar(p.getCodigoAuxiliar() != null ? p.getCodigoAuxiliar() : "")
                .setNombre(p.getNombre() != null ? p.getNombre() : "")
                .setPrecioUnitario(p.getPrecioUnitario() != null ? p.getPrecioUnitario() : 0.0)
                .setTipoProducto(p.getTipoProducto() != null ? p.getTipoProducto() : "")
                .setCodigoPorcentajeIva(p.getCodigoPorcentajeIva() != null ? p.getCodigoPorcentajeIva() : "")
                .setTarifaIva(p.getTarifaIva() != null ? p.getTarifaIva() : 0.0)
                .setActivo(p.getActivo() != null ? p.getActivo() : true)
                .setCodBarra(p.getCodBarra() != null ? p.getCodBarra() : "");
        return b.build();
    }

    // ==================== Client Management ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void saveClient(SaveClientRequest request, StreamObserver<SaveClientResponse> responseObserver) {
        try {
            com.ec.einvoicing.domain.model.Cliente c = new com.ec.einvoicing.domain.model.Cliente();
            c.setId(request.getClient().getId() > 0 ? request.getClient().getId() : null);
            c.setEmpresaId(request.getClient().getEmpresaId());
            c.setTipoIdentificacion(request.getClient().getTipoIdentificacion());
            c.setIdentificacion(request.getClient().getIdentificacion());
            c.setRazonSocial(request.getClient().getRazonSocial());
            c.setDireccion(request.getClient().getDireccion());
            c.setTelefono(request.getClient().getTelefono());
            c.setEmail(request.getClient().getEmail());
            c.setObligadoContabilidad(request.getClient().getObligadoContabilidad());
            c.setActivo(request.getClient().getActivo());

            c = clienteService.save(c);

            responseObserver.onNext(SaveClientResponse.newBuilder().setSuccess(true).setClientId(c.getId()).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error saving client");
            responseObserver
                    .onNext(SaveClientResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void getClient(GetClientRequest request, StreamObserver<GetClientResponse> responseObserver) {
        try {
            com.ec.einvoicing.domain.model.Cliente c = null;
            if (request.getClientId() > 0) {
                c = clienteService.getById(request.getClientId());
            } else if (!request.getIdentificacion().isEmpty()) {
                c = clienteService.getByEmpresaAndIdentificacion(request.getEmpresaId(), request.getIdentificacion());
            }

            if (c != null) {
                responseObserver
                        .onNext(GetClientResponse.newBuilder().setSuccess(true).setClient(mapClient(c)).build());
            } else {
                responseObserver.onNext(
                        GetClientResponse.newBuilder().setSuccess(false).setMessage("Client not found").build());
            }
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error getting client");
            responseObserver
                    .onNext(GetClientResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void listClients(ListClientsRequest request, StreamObserver<ListClientsResponse> responseObserver) {
        try {
            List<com.ec.einvoicing.domain.model.Cliente> clients = clienteService.listByEmpresa(request.getEmpresaId(),
                    request.getOnlyActive());
            ListClientsResponse.Builder builder = ListClientsResponse.newBuilder().setSuccess(true);
            for (com.ec.einvoicing.domain.model.Cliente c : clients) {
                builder.addClients(mapClient(c));
            }
            responseObserver.onNext(builder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error listing clients");
            responseObserver
                    .onNext(ListClientsResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void deleteClient(DeleteClientRequest request, StreamObserver<DeleteClientResponse> responseObserver) {
        try {
            clienteService.delete(request.getClientId());
            responseObserver.onNext(DeleteClientResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error deleting client");
            responseObserver
                    .onNext(DeleteClientResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    private ClientInfo mapClient(com.ec.einvoicing.domain.model.Cliente c) {
        return ClientInfo.newBuilder()
                .setId(c.getId())
                .setEmpresaId(c.getEmpresaId() != null ? c.getEmpresaId() : 0)
                .setTipoIdentificacion(c.getTipoIdentificacion() != null ? c.getTipoIdentificacion() : "")
                .setIdentificacion(c.getIdentificacion() != null ? c.getIdentificacion() : "")
                .setRazonSocial(c.getRazonSocial() != null ? c.getRazonSocial() : "")
                .setDireccion(c.getDireccion() != null ? c.getDireccion() : "")
                .setTelefono(c.getTelefono() != null ? c.getTelefono() : "")
                .setEmail(c.getEmail() != null ? c.getEmail() : "")
                .setObligadoContabilidad(c.getObligadoContabilidad() != null ? c.getObligadoContabilidad() : false)
                .setActivo(c.getActivo() != null ? c.getActivo() : true)
                .build();
    }

    // ==================== Client Price List Management ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void setClientProductPrice(SetClientProductPriceRequest request,
            StreamObserver<SetClientProductPriceResponse> responseObserver) {
        try {
            precioService.setClientProductPrice(request.getClienteId(), request.getProductoId(), request.getPrecio());
            responseObserver.onNext(SetClientProductPriceResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onNext(
                    SetClientProductPriceResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void listPricesByClient(ListPricesByClientRequest request,
            StreamObserver<ListPricesByClientResponse> responseObserver) {
        try {
            List<com.ec.einvoicing.domain.model.ClientePrecioProducto> prices = precioService
                    .listPricesByClient(request.getClienteId());
            ListPricesByClientResponse.Builder builder = ListPricesByClientResponse.newBuilder()
                    .setSuccess(true);
            for (com.ec.einvoicing.domain.model.ClientePrecioProducto p : prices) {
                builder.addPrices(ClientPriceInfo.newBuilder()
                        .setClienteId(p.getClienteId())
                        .setProductoId(p.getProductoId())
                        .setPrecio(p.getPrecio())
                        .setProductoCodigo(p.getProductoCodigo() != null ? p.getProductoCodigo() : "")
                        .setProductoNombre(p.getProductoNombre() != null ? p.getProductoNombre() : "")
                        .build());
            }
            responseObserver.onNext(builder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onNext(
                    ListPricesByClientResponse.newBuilder().setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void removeClientProductPrice(RemoveClientProductPriceRequest request,
            StreamObserver<RemoveClientProductPriceResponse> responseObserver) {
        try {
            precioService.removeClientProductPrice(request.getClienteId(), request.getProductoId());
            responseObserver.onNext(RemoveClientProductPriceResponse.newBuilder().setSuccess(true).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onNext(RemoveClientProductPriceResponse.newBuilder().setSuccess(false)
                    .setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Mapping Helpers ====================

    private Company mapCompany(CompanyInfo info) {
        Company c = new Company();
        c.setRuc(info.getRuc());
        c.setLegalName(info.getLegalName());
        c.setCommercialName(info.getCommercialName());
        c.setMainAddress(info.getMainAddress());
        c.setProductionEnvironment(info.getProductionEnvironment());
        c.setSpecialTaxpayerNumber(info.getSpecialTaxpayerNumber());
        c.setWithholdAgentNumber(info.getWithholdAgentNumber());
        c.setForcedAccounting(info.getForcedAccounting());
        c.setRegime(info.getRegime() == com.ec.einvoicing.infrastructure.adapter.in.grpc.proto.CompanyRegime.RIMPE
                ? CompanyRegime.RIMPE
                : CompanyRegime.REGULAR);
        return c;
    }

    private Partner mapPartner(PartnerInfo info) {
        Partner p = new Partner();
        p.setVat(info.getVat());
        p.setName(info.getName());
        p.setAddress(info.getAddress());
        p.setEmail(info.getEmail());
        p.setPhone(info.getPhone());
        p.setCountryCode(info.getCountryCode());
        p.setRelatedParty(info.getRelatedParty());
        switch (info.getIdentificationType()) {
            case RUC:
                p.setIdentificationType(IdentificationType.RUC);
                break;
            case CEDULA:
                p.setIdentificationType(IdentificationType.CEDULA);
                break;
            case PASSPORT:
                p.setIdentificationType(IdentificationType.PASSPORT);
                break;
            case FOREIGN:
                p.setIdentificationType(IdentificationType.FOREIGN);
                break;
            case FINAL_CONSUMER:
                p.setIdentificationType(IdentificationType.FINAL_CONSUMER);
                break;
            default:
                p.setIdentificationType(IdentificationType.RUC);
                break;
        }
        return p;
    }

    private List<TaxInfo> mapTaxLines(List<TaxLine> lines) {
        return lines.stream().map(tl -> {
            TaxInfo ti = new TaxInfo();
            switch (tl.getTaxGroupCode()) {
                case IVA:
                    ti.setTaxGroupCode(2);
                    break;
                case ICE:
                    ti.setTaxGroupCode(3);
                    break;
                case IRBPNR:
                    ti.setTaxGroupCode(5);
                    break;
                default:
                    ti.setTaxGroupCode(2);
                    break;
            }
            // Auto-correct subtaxCode using DB-backed tarifa_impuesto table
            ti.setSubtaxCode(tarifaImpuestoService.resolveSubtaxCode(
                    ti.getTaxGroupCode(), tl.getSubtaxCode(), tl.getRate()));
            ti.setRate(toBigDecimal(tl.getRate()));
            ti.setBaseAmount(toBigDecimal(tl.getBaseAmount()));
            ti.setTaxAmount(toBigDecimal(tl.getTaxAmount()));
            return ti;
        }).collect(Collectors.toList());
    }

    private List<InvoiceXmlBuilder.LineData> mapInvoiceLines(List<DocumentLine> lines) {
        return lines.stream().map(dl -> {
            InvoiceXmlBuilder.LineData ld = new InvoiceXmlBuilder.LineData();
            ld.productCode = dl.getProductCode();
            ld.auxiliaryCode = dl.getAuxiliaryCode();
            ld.description = dl.getDescription();
            ld.quantity = toBigDecimal(dl.getQuantity());
            ld.unitPrice = toBigDecimal(dl.getUnitPrice());
            ld.discount = toBigDecimal(dl.getDiscount());
            ld.totalWithoutTax = toBigDecimal(dl.getTotalWithoutTax());
            ld.taxes = mapTaxLines(dl.getTaxesList());
            return ld;
        }).collect(Collectors.toList());
    }

    private List<InvoiceXmlBuilder.PaymentData> mapPayments(List<PaymentInfo> payments) {
        return payments.stream().map(pi -> {
            InvoiceXmlBuilder.PaymentData pd = new InvoiceXmlBuilder.PaymentData();
            pd.methodCode = pi.getPaymentMethodCode();
            pd.amount = toBigDecimal(pi.getAmount());
            pd.termDays = pi.getTermDays();
            pd.timeUnit = pi.getTimeUnit().isEmpty() ? "dias" : pi.getTimeUnit();
            return pd;
        }).collect(Collectors.toList());
    }

    private Map<String, String> mapAdditionalInfo(List<AdditionalInfo> infoList) {
        Map<String, String> map = new LinkedHashMap<>();
        for (AdditionalInfo ai : infoList) {
            map.put(ai.getName(), ai.getValue());
        }
        return map;
    }

    private List<InvoiceXmlBuilder.ReimbursementData> mapReimbursements(List<ReimbursementLine> lines) {
        return lines.stream().map(r -> {
            InvoiceXmlBuilder.ReimbursementData rd = new InvoiceXmlBuilder.ReimbursementData();
            rd.supplierIdType = r.getSupplierIdentificationType();
            rd.supplierId = r.getSupplierIdentification();
            rd.supplierCountryCode = r.getSupplierCountryCode();
            rd.supplierType = r.getSupplierType();
            rd.documentTypeCode = r.getDocumentTypeCode();
            rd.entityNumber = r.getEntityNumber();
            rd.emissionNumber = r.getEmissionNumber();
            rd.sequentialNumber = r.getSequentialNumber();
            rd.issueDate = r.getIssueDate();
            rd.authorizationNumber = r.getAuthorizationNumber();
            if (r.hasTaxDetail()) {
                rd.taxCode = r.getTaxDetail().getTaxCode();
                rd.percentageCode = r.getTaxDetail().getPercentageCode();
                rd.taxRate = toBigDecimal(r.getTaxDetail().getRate());
                rd.taxBase = toBigDecimal(r.getTaxDetail().getTaxBase());
                rd.taxAmount = toBigDecimal(r.getTaxDetail().getTaxAmount());
            }
            return rd;
        }).collect(Collectors.toList());
    }

    private List<WithholdXmlBuilder.TaxSupportDetailData> mapTaxSupportDetails(List<TaxSupportDetail> details) {
        return details.stream().map(d -> {
            WithholdXmlBuilder.TaxSupportDetailData dd = new WithholdXmlBuilder.TaxSupportDetailData();
            dd.taxSupportCode = d.getTaxSupportCode();
            dd.sourceDocumentCode = d.getSourceDocumentCode();
            dd.sourceDocumentNumber = d.getSourceDocumentNumber();
            dd.sourceDocumentDate = d.getSourceDocumentDate();
            dd.totalWithoutTax = toBigDecimal(d.getTotalWithoutTax());
            dd.totalAmount = toBigDecimal(d.getTotalAmount());
            dd.sourceTaxes = mapTaxLines(d.getSourceTaxesList());
            dd.withholdLines = d.getWithholdLinesList().stream().map(wl -> {
                WithholdLineInfo wli = new WithholdLineInfo();
                wli.setTaxTypeCode(wl.getTaxTypeCode());
                wli.setTaxCode(wl.getTaxCode());
                wli.setBaseAmount(toBigDecimal(wl.getBaseAmount()));
                wli.setRate(toBigDecimal(wl.getRate()));
                wli.setWithheldAmount(toBigDecimal(wl.getWithheldAmount()));
                return wli;
            }).collect(Collectors.toList());
            if (d.hasPayment()) {
                dd.payment = mapPayments(java.util.List.of(d.getPayment())).get(0);
            }
            dd.reimbursements = mapReimbursements(d.getReimbursementsList());
            return dd;
        }).collect(Collectors.toList());
    }

    private WithholdXmlBuilder.ForeignPartnerData mapForeignData(ForeignData fd) {
        WithholdXmlBuilder.ForeignPartnerData fpd = new WithholdXmlBuilder.ForeignPartnerData();
        fpd.paymentLocality = fd.getPaymentLocality();
        fpd.regimeType = fd.getRegimeType();
        fpd.payingCountryCode = fd.getPayingCountryCode();
        fpd.doubleTaxation = fd.getDoubleTaxation();
        fpd.subjectWithhold = fd.getSubjectWithhold();
        fpd.fiscalPayment = fd.getFiscalPayment();
        return fpd;
    }

    /**
     * Resolves SRI configuration (URLs) from the conf_sri table by the
     * empresa's ambiente code.
     */
    private com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.ConfSriEntity resolveSriConfig(
            String ambienteCodigo) {
        return confSriRepository.findByCodigo(ambienteCodigo)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No SRI configuration found for ambiente: " + ambienteCodigo
                                + ". Please create a record in conf_sri with codigo='" + ambienteCodigo + "'"));
    }

    private String signXml(String xml, CertificateInfo certInfo) {
        if (certInfo == null || certInfo.getPkcs12Data().isEmpty()) {
            return xml; // Return unsigned if no certificate
        }
        return xmlSigner.signXml(xml, certInfo.getPkcs12Data().toByteArray(),
                certInfo.getPassword(), certInfo.getKeyAlias());
    }

    private AuthorizationResult sendAndAuthorize(String signedXml, String receptionUrl, String authorizationUrl,
            String accessKey) {
        // Step 1: Send (reception)
        AuthorizationResult receptionResult = sriClient
                .sendDocument(signedXml.getBytes(java.nio.charset.StandardCharsets.UTF_8), receptionUrl);

        // Check if error (70) CLAVE EN PROCESAMIENTO — document already received by SRI
        boolean claveEnProcesamiento = receptionResult.getErrors().stream()
                .anyMatch(e -> e.contains("(70)") || e.contains("CLAVE DE ACCESO EN PROCESAMIENTO"));

        if (!receptionResult.getErrors().isEmpty() && !claveEnProcesamiento) {
            // Real error — return immediately
            return receptionResult;
        }

        if (claveEnProcesamiento) {
            LOG.info("Error (70): Access key already at SRI, proceeding to check authorization...");
        }

        // Step 2: Check authorization (with retry)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        AuthorizationResult authResult = sriClient.checkAuthorization(accessKey, authorizationUrl);

        // If still pending, retry once more
        if (authResult.isPending()) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            authResult = sriClient.checkAuthorization(accessKey, authorizationUrl);
        }

        authResult.setSignedXml(signedXml);
        return authResult;
    }

    private void applyAuthResult(DocumentResponse.Builder builder, AuthorizationResult result) {
        builder.setSuccess(result.isSuccess());
        if (result.getAuthorizationNumber() != null)
            builder.setAuthorizationNumber(result.getAuthorizationNumber());
        if (result.getAuthorizationDate() != null)
            builder.setAuthorizationDate(result.getAuthorizationDate());
        if (result.getAuthorizationXml() != null)
            builder.setAuthorizationXml(result.getAuthorizationXml());
        builder.addAllErrors(result.getErrors());
        builder.addAllWarnings(result.getWarnings());
    }

    /**
     * Converts dd/MM/yyyy to ddMMyyyy for access key generation.
     */
    private String convertDateFormat(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return LocalDate.now().format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        }
        return dateStr.replace("/", "");
    }

    private BigDecimal toBigDecimal(double value) {
        return BigDecimal.valueOf(value);
    }

    // ==================== Persistence Helpers ====================

    /**
     * Auto-generates the next sequential number for a given document type
     * by reading and incrementing the JSONB `secuenciales` in punto_emision.
     */
    private String getNextSequential(String ruc, String establecimiento, String puntoEmision, String deviceId,
            String tipoDocumento) {
        // Find empresa
        var empresaOpt = empresaRepository.findByRuc(ruc);
        if (empresaOpt.isEmpty()) {
            throw new IllegalArgumentException("Empresa not found for RUC: " + ruc);
        }

        // Find punto de emision
        var peOpt = puntoEmisionRepository.findByEmpresaAndCodigos(empresaOpt.get().id, establecimiento, puntoEmision,
                deviceId);
        if (peOpt.isEmpty()) {
            throw new IllegalArgumentException(String.format(
                    "Punto de emisión no configurado (%s-%s). Utilice el método SaveEmissionPoint antes de emitir comprobantes.",
                    establecimiento, puntoEmision));
        }

        com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.PuntoEmisionEntity pe = peOpt.get();

        // Parse and increment JSONB
        try {
            com.fasterxml.jackson.databind.ObjectMapper om = new com.fasterxml.jackson.databind.ObjectMapper();
            @SuppressWarnings("unchecked")
            java.util.Map<String, Object> seqMap = om.readValue(
                    pe.secuenciales != null ? pe.secuenciales : "{}", java.util.Map.class);

            int currentSeq = 0;
            Object val = seqMap.get(tipoDocumento);
            if (val instanceof Number) {
                currentSeq = ((Number) val).intValue();
            } else if (val instanceof String) {
                currentSeq = Integer.parseInt((String) val);
            }

            if (currentSeq == 0) {
                throw new IllegalArgumentException(String.format(
                        "Secuencial no configurado para el tipo de documento %s en el punto de emisión %s-%s",
                        tipoDocumento, establecimiento, puntoEmision));
            }

            int nextSeq = currentSeq + 1;
            seqMap.put(tipoDocumento, nextSeq);
            pe.secuenciales = om.writeValueAsString(seqMap);
            puntoEmisionRepository.persist(pe);

            LOG.infof("Auto-generated sequential: tipo=%s, next=%d", tipoDocumento, nextSeq);
            return String.format("%09d", nextSeq);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error generating sequential: " + e.getMessage(), e);
        }
    }

    /**
     * Persists a DocumentoElectronicoEntity with all child entities to the DB.
     * Returns the persisted entity (with generated ID).
     */
    private com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoElectronicoEntity persistDocument(
            String ruc, String establecimiento, String puntoEmisionCode,
            String tipoDocumento, String claveAcceso, String secuencial, String fechaEmisionStr,
            String rucReceptor, String razonSocialReceptor, String tipoIdReceptor, String emailReceptor,
            BigDecimal subtotalSinImpuestos, BigDecimal totalDescuento, BigDecimal importeTotal,
            boolean ambienteProduccion,
            String xml, String signedXml,
            AuthorizationResult authResult,
            List<DocumentLine> lines, List<TaxLine> taxTotals, List<PaymentInfo> payments) {

        var empresaOpt = empresaRepository.findByRuc(ruc);
        if (empresaOpt.isEmpty()) {
            LOG.warn("Cannot persist document: empresa not found for RUC: " + ruc);
            return null;
        }

        // Check if document already exists by clave_acceso
        var existingOpt = documentoRepository.findByClaveAcceso(claveAcceso);
        if (existingOpt.isPresent()) {
            // Update existing document
            var existing = existingOpt.get();
            if (authResult != null) {
                existing.estado = resolveEstado(authResult);
                if (authResult.getAuthorizationNumber() != null && !authResult.getAuthorizationNumber().isEmpty()) {
                    existing.numeroAutorizacion = authResult.getAuthorizationNumber();
                }
                if (authResult.getAuthorizationDate() != null && !authResult.getAuthorizationDate().isEmpty()) {
                    try {
                        existing.fechaAutorizacion = LocalDateTime.parse(
                                authResult.getAuthorizationDate(),
                                DateTimeFormatter.ofPattern("dd/MM/yyyy H:mm:ss"));
                    } catch (Exception e) {
                        LOG.warnf("Could not parse auth date: %s", authResult.getAuthorizationDate());
                    }
                }
            }
            documentoRepository.persist(existing);

            // Update archivo
            if (existing.archivo != null) {
                if (signedXml != null)
                    existing.archivo.xmlFirmado = signedXml;
                if (authResult != null && authResult.getAuthorizationXml() != null) {
                    existing.archivo.xmlAutorizacion = authResult.getAuthorizationXml();
                }
            }
            LOG.infof("Updated existing document id=%d, estado=%s", existing.id, existing.estado);
            return existing;
        }

        // Create new document
        var doc = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoElectronicoEntity();
        doc.empresa = empresaOpt.get();

        // Try to link punto_emision
        // Use 'default' device_id for persistence linkage
        var peList = puntoEmisionRepository.list("empresa.id = ?1 AND establecimiento = ?2 AND puntoEmision = ?3",
                empresaOpt.get().id, establecimiento, puntoEmisionCode);
        if (!peList.isEmpty()) {
            doc.puntoEmision = peList.get(0);
        }

        doc.tipoDocumento = tipoDocumento;
        doc.claveAcceso = claveAcceso;
        doc.secuencial = secuencial;
        doc.ambienteProduccion = ambienteProduccion;

        // Parse fecha emision
        try {
            doc.fechaEmision = LocalDate.parse(fechaEmisionStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (Exception e) {
            doc.fechaEmision = LocalDate.now();
        }

        doc.rucReceptor = rucReceptor;
        doc.razonSocialReceptor = razonSocialReceptor;
        doc.tipoIdentificacionReceptor = tipoIdReceptor;
        doc.emailReceptor = emailReceptor;
        doc.subtotalSinImpuestos = subtotalSinImpuestos;
        doc.totalDescuento = totalDescuento;
        doc.importeTotal = importeTotal;

        if (authResult != null) {
            doc.estado = resolveEstado(authResult);
            if (authResult.getAuthorizationNumber() != null) {
                doc.numeroAutorizacion = authResult.getAuthorizationNumber();
            }
            if (authResult.getAuthorizationDate() != null && !authResult.getAuthorizationDate().isEmpty()) {
                try {
                    doc.fechaAutorizacion = LocalDateTime.parse(
                            authResult.getAuthorizationDate(),
                            DateTimeFormatter.ofPattern("dd/MM/yyyy H:mm:ss"));
                } catch (Exception e) {
                    LOG.warnf("Could not parse auth date: %s", authResult.getAuthorizationDate());
                }
            }
        } else {
            doc.estado = "FIRMADO";
        }

        // Initialize child collections
        doc.detalles = new ArrayList<>();
        doc.impuestos = new ArrayList<>();
        doc.pagos = new ArrayList<>();

        // Persist detail lines
        if (lines != null) {
            for (DocumentLine dl : lines) {
                var det = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoDetalleEntity();
                det.documento = doc;
                det.codigoPrincipal = dl.getProductCode();
                det.codigoAuxiliar = dl.getAuxiliaryCode();
                det.descripcion = dl.getDescription();
                det.cantidad = toBigDecimal(dl.getQuantity());
                det.precioUnitario = toBigDecimal(dl.getUnitPrice());
                det.descuento = toBigDecimal(dl.getDiscount());
                det.totalSinImpuesto = toBigDecimal(dl.getTotalWithoutTax());
                // Store line taxes as JSON
                try {
                    com.fasterxml.jackson.databind.ObjectMapper om = new com.fasterxml.jackson.databind.ObjectMapper();
                    List<Map<String, Object>> taxList = new ArrayList<>();
                    for (TaxLine tl : dl.getTaxesList()) {
                        Map<String, Object> tax = new LinkedHashMap<>();
                        tax.put("codigo", tl.getTaxGroupCodeValue());
                        int resolvedCode = tarifaImpuestoService.resolveSubtaxCode(
                                tl.getTaxGroupCodeValue() == 0 ? 2 : tl.getTaxGroupCodeValue(),
                                tl.getSubtaxCode(), tl.getRate());
                        tax.put("codigoPorcentaje", resolvedCode);
                        tax.put("tarifa", tl.getRate());
                        tax.put("baseImponible", tl.getBaseAmount());
                        tax.put("valor", tl.getTaxAmount());
                        taxList.add(tax);
                    }
                    det.impuestosLinea = om.writeValueAsString(taxList);
                } catch (Exception e) {
                    det.impuestosLinea = "[]";
                }
                doc.detalles.add(det);
            }
        }

        // Persist tax totals
        if (taxTotals != null) {
            for (TaxLine tl : taxTotals) {
                var imp = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoImpuestoEntity();
                imp.documento = doc;
                imp.codigoImpuesto = String.valueOf(tl.getTaxGroupCodeValue());
                imp.codigoPorcentaje = String.valueOf(
                        tarifaImpuestoService.resolveSubtaxCode(
                                tl.getTaxGroupCodeValue() == 0 ? 2 : tl.getTaxGroupCodeValue(),
                                tl.getSubtaxCode(), tl.getRate()));
                imp.tarifa = toBigDecimal(tl.getRate());
                imp.baseImponible = toBigDecimal(tl.getBaseAmount());
                imp.valorImpuesto = toBigDecimal(tl.getTaxAmount());
                doc.impuestos.add(imp);
            }
        }

        // Persist payments
        if (payments != null) {
            for (PaymentInfo pi : payments) {
                var pago = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoPagoEntity();
                pago.documento = doc;
                pago.formaPago = pi.getPaymentMethodCode();
                pago.monto = toBigDecimal(pi.getAmount());
                pago.plazoDias = pi.getTermDays();
                pago.unidadTiempo = pi.getTimeUnit().isEmpty() ? "dias" : pi.getTimeUnit();
                doc.pagos.add(pago);
            }
        }

        // Persist archivo (XML files)
        var archivo = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoArchivoEntity();
        archivo.documento = doc;
        archivo.xmlGenerado = xml;
        archivo.xmlFirmado = signedXml;
        if (authResult != null && authResult.getAuthorizationXml() != null) {
            archivo.xmlAutorizacion = authResult.getAuthorizationXml();
        }
        doc.archivo = archivo;

        documentoRepository.persist(doc);
        LOG.infof("Persisted document id=%d, claveAcceso=%s, estado=%s", doc.id, doc.claveAcceso, doc.estado);
        return doc;
    }

    /**
     * Persists SRI errors to the sri_error_log table.
     */
    private void persistSriErrors(
            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoElectronicoEntity doc,
            AuthorizationResult authResult, String tipoError) {
        if (doc == null || authResult == null)
            return;

        for (String errorMsg : authResult.getErrors()) {
            var log = new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.SriErrorLogEntity();
            log.documento = doc;
            log.tipoError = tipoError;
            log.mensajeError = errorMsg;

            // Try to extract error code from pattern like "(70)"
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\((\\d+)\\)").matcher(errorMsg);
            if (m.find()) {
                log.codigoError = m.group(1);
            }

            errorLogRepository.persist(log);
            LOG.infof("Persisted SRI error: tipo=%s, codigo=%s, msg=%s", tipoError, log.codigoError, errorMsg);
        }
    }

    private String resolveEstado(AuthorizationResult result) {
        if (result.isSuccess())
            return "AUTORIZADO";
        if (result.isPending())
            return "PENDIENTE";
        String state = result.getState();
        if ("NO AUTORIZADO".equals(state))
            return "RECHAZADO";
        if (state != null && !state.isEmpty())
            return state;
        // If there are errors but no explicit state
        if (!result.getErrors().isEmpty())
            return "RECHAZADO";
        return "ENVIADO";
    }

    /**
     * Maps SRI IdentificationType enum ordinal to SRI code string.
     * Uses the int value from the proto enum to avoid cross-package resolution
     * issues.
     */
    private String mapIdentificationTypeToCode(int typeValue) {
        // Proto enum values: RUC=0, CEDULA=1, PASSPORT=2, FOREIGN=3, FINAL_CONSUMER=4
        // SRI codes: 04, 05, 06, 08, 07
        switch (typeValue) {
            case 0:
                return "04"; // RUC
            case 1:
                return "05"; // CEDULA
            case 2:
                return "06"; // PASSPORT
            case 3:
                return "08"; // FOREIGN (Id. del Exterior)
            case 4:
                return "07"; // FINAL_CONSUMER (Consumidor Final)
            default:
                return "05";
        }
    }

    // ==================== List Invoices By Device ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void listInvoicesByDevice(ListInvoicesByDeviceRequest request,
            StreamObserver<ListInvoicesByDeviceResponse> responseObserver) {
        try {
            String deviceId = request.getDeviceId();
            if (deviceId == null || deviceId.isEmpty()) {
                responseObserver.onNext(ListInvoicesByDeviceResponse.newBuilder()
                        .setSuccess(false)
                        .setMessage("device_id es requerido")
                        .build());
                responseObserver.onCompleted();
                return;
            }

            int page = request.getPage() < 0 ? 0 : request.getPage();
            int size = request.getSize() <= 0 ? 10 : request.getSize();

            // Build JPQL where clause with optional filters
            StringBuilder whereClause = new StringBuilder(
                    "WHERE d.puntoEmision.deviceId = :deviceId " +
                            "AND d.tipoDocumento = '01'");

            java.util.Map<String, Object> params = new java.util.HashMap<>();
            params.put("deviceId", deviceId);

            if (request.getEstado() != null && !request.getEstado().isEmpty()) {
                whereClause.append(" AND d.estado = :estado");
                params.put("estado", request.getEstado());
            }

            if (request.getFechaDesde() != null && !request.getFechaDesde().isEmpty()) {
                whereClause.append(" AND d.fechaEmision >= :fechaDesde");
                params.put("fechaDesde", java.time.LocalDate.parse(
                        request.getFechaDesde(),
                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }

            if (request.getFechaHasta() != null && !request.getFechaHasta().isEmpty()) {
                whereClause.append(" AND d.fechaEmision <= :fechaHasta");
                params.put("fechaHasta", java.time.LocalDate.parse(
                        request.getFechaHasta(),
                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            }

            // Count query
            String countJpql = "SELECT COUNT(d) FROM DocumentoElectronicoEntity d " + whereClause.toString();
            var countQuery = documentoRepository.getEntityManager().createQuery(countJpql, Long.class);
            params.forEach(countQuery::setParameter);
            long totalElements = countQuery.getSingleResult();

            String jpql = "SELECT d FROM DocumentoElectronicoEntity d " + whereClause.toString()
                    + " ORDER BY d.id DESC";
            var query = documentoRepository.getEntityManager()
                    .createQuery(jpql,
                            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.DocumentoElectronicoEntity.class);
            params.forEach(query::setParameter);

            query.setFirstResult(page * size);
            query.setMaxResults(size);

            var docs = query.getResultList();

            int totalPages = size > 0 ? (int) Math.ceil((double) totalElements / size) : 0;

            ListInvoicesByDeviceResponse.Builder responseBuilder = ListInvoicesByDeviceResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage("Found " + totalElements + " invoices")
                    .setTotalElements((int) totalElements)
                    .setTotalPages(totalPages)
                    .setCurrentPage(page);

            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();

            for (var doc : docs) {
                InvoiceSummary.Builder summary = InvoiceSummary.newBuilder()
                        .setDocumentId(doc.id)
                        .setSequential(doc.secuencial != null ? doc.secuencial : "")
                        .setAccessKey(doc.claveAcceso != null ? doc.claveAcceso : "")
                        .setEstado(doc.estado != null ? doc.estado : "")
                        .setBuyerVat(doc.rucReceptor != null ? doc.rucReceptor : "")
                        .setBuyerName(doc.razonSocialReceptor != null ? doc.razonSocialReceptor : "")
                        .setBuyerIdentificationType(
                                doc.tipoIdentificacionReceptor != null ? doc.tipoIdentificacionReceptor : "")
                        .setBuyerEmail(doc.emailReceptor != null ? doc.emailReceptor : "")
                        .setTotalWithoutTax(
                                doc.subtotalSinImpuestos != null ? doc.subtotalSinImpuestos.doubleValue() : 0)
                        .setTotalDiscount(doc.totalDescuento != null ? doc.totalDescuento.doubleValue() : 0)
                        .setTotalAmount(doc.importeTotal != null ? doc.importeTotal.doubleValue() : 0)
                        .setAuthorizationNumber(doc.numeroAutorizacion != null ? doc.numeroAutorizacion : "")
                        .setHasPdf(doc.archivo != null && doc.archivo.pdfRide != null);

                // Try to extract address from infoAdicional
                try {
                    if (doc.infoAdicional != null && !doc.infoAdicional.isEmpty()) {
                        com.fasterxml.jackson.databind.JsonNode rootNode = mapper.readTree(doc.infoAdicional);
                        if (rootNode.has("Dirección")) {
                            summary.setBuyerAddress(rootNode.get("Dirección").asText());
                        } else if (rootNode.has("Direccion")) {
                            summary.setBuyerAddress(rootNode.get("Direccion").asText());
                        } else if (rootNode.has("direccion")) {
                            summary.setBuyerAddress(rootNode.get("direccion").asText());
                        }
                    }
                } catch (Exception e) {
                    LOG.warnf("Could not parse infoAdicional to extract address for doc %d", doc.id);
                }

                if (doc.fechaEmision != null) {
                    summary.setInvoiceDate(doc.fechaEmision.format(
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                }
                if (doc.fechaAutorizacion != null) {
                    summary.setAuthorizationDate(doc.fechaAutorizacion.format(
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
                }
                if (doc.puntoEmision != null) {
                    summary.setEntity(doc.puntoEmision.establecimiento != null ? doc.puntoEmision.establecimiento : "");
                    summary.setEmission(doc.puntoEmision.puntoEmision != null ? doc.puntoEmision.puntoEmision : "");
                }

                // Calculate Subtotals from impuestos
                double subtotal0 = 0.0;
                double subtotalIva = 0.0;
                double totalIva = 0.0;

                if (doc.impuestos != null) {
                    for (var impuesto : doc.impuestos) {
                        if ("2".equals(impuesto.codigoImpuesto)) {
                            if ("0".equals(impuesto.codigoPorcentaje)) {
                                subtotal0 += impuesto.baseImponible != null ? impuesto.baseImponible.doubleValue() : 0;
                            } else {
                                subtotalIva += impuesto.baseImponible != null ? impuesto.baseImponible.doubleValue()
                                        : 0;
                                totalIva += impuesto.valorImpuesto != null ? impuesto.valorImpuesto.doubleValue() : 0;
                            }
                        }
                    }
                }
                summary.setSubtotal0(subtotal0);
                summary.setSubtotalIva(subtotalIva);
                summary.setTotalIva(totalIva);

                // Add products
                if (doc.detalles != null) {
                    for (var detalle : doc.detalles) {
                        InvoiceProductItem productItem = InvoiceProductItem.newBuilder()
                                .setDescription(detalle.descripcion != null ? detalle.descripcion : "")
                                .setQuantity(detalle.cantidad != null ? detalle.cantidad.doubleValue() : 0)
                                .setUnitPrice(detalle.precioUnitario != null ? detalle.precioUnitario.doubleValue() : 0)
                                .setTotal(detalle.totalSinImpuesto != null
                                        ? detalle.totalSinImpuesto.doubleValue()
                                        : 0)
                                .build();
                        summary.addProducts(productItem);
                    }
                }

                responseBuilder.addInvoices(summary.build());
            }

            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();

        } catch (Exception e) {
            LOG.errorf(e, "Error listing invoices by device: %s", e.getMessage());
            responseObserver.onNext(ListInvoicesByDeviceResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage("Error: " + e.getMessage())
                    .build());
            responseObserver.onCompleted();
        }
    }

    // ==================== Tax Rate Management ====================

    @Override
    @io.smallrye.common.annotation.Blocking
    @Transactional
    public void saveTaxRate(SaveTaxRateRequest request, StreamObserver<SaveTaxRateResponse> responseObserver) {
        try {
            TaxRateInfo info = request.getTaxRate();
            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.TarifaImpuestoEntity entity;

            if (info.getId() > 0) {
                // Update existing
                entity = tarifaImpuestoRepository.findById(info.getId());
                if (entity == null) {
                    responseObserver.onNext(SaveTaxRateResponse.newBuilder()
                            .setSuccess(false).setMessage("Tax rate not found with id: " + info.getId()).build());
                    responseObserver.onCompleted();
                    return;
                }
            } else {
                // Check if exists by codigo_impuesto + codigo_porcentaje
                var existing = tarifaImpuestoRepository.findByCodigoImpuestoAndCodigoPorcentaje(
                        info.getCodigoImpuesto(), info.getCodigoPorcentaje());
                entity = existing.orElse(
                        new com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.TarifaImpuestoEntity());
            }

            entity.codigoImpuesto = info.getCodigoImpuesto();
            entity.codigoPorcentaje = info.getCodigoPorcentaje();
            entity.descripcion = info.getDescripcion();
            entity.tarifa = toBigDecimal(info.getTarifa());
            entity.vigente = info.getVigente();

            if (!info.getFechaInicio().isEmpty()) {
                try {
                    entity.fechaInicio = LocalDate.parse(info.getFechaInicio(),
                            DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                } catch (Exception e) {
                    /* ignore */ }
            }
            if (!info.getFechaFin().isEmpty()) {
                try {
                    entity.fechaFin = LocalDate.parse(info.getFechaFin(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                } catch (Exception e) {
                    /* ignore */ }
            }

            tarifaImpuestoRepository.persist(entity);

            // Reload cache after save
            tarifaImpuestoService.reloadCache();

            responseObserver.onNext(SaveTaxRateResponse.newBuilder()
                    .setSuccess(true).setTaxRateId(entity.id).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error saving tax rate");
            responseObserver.onNext(SaveTaxRateResponse.newBuilder()
                    .setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void listTaxRates(ListTaxRatesRequest request, StreamObserver<ListTaxRatesResponse> responseObserver) {
        try {
            var rates = request.getOnlyVigentes()
                    ? tarifaImpuestoService.getVigentes()
                    : tarifaImpuestoService.getAll();

            ListTaxRatesResponse.Builder builder = ListTaxRatesResponse.newBuilder().setSuccess(true);
            for (var t : rates) {
                builder.addTaxRates(mapTaxRateInfo(t));
            }
            responseObserver.onNext(builder.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error listing tax rates");
            responseObserver.onNext(ListTaxRatesResponse.newBuilder()
                    .setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    @Override
    @io.smallrye.common.annotation.Blocking
    public void getTaxRateByRate(GetTaxRateByRateRequest request,
            StreamObserver<GetTaxRateByRateResponse> responseObserver) {
        try {
            var opt = tarifaImpuestoRepository.findByCodigoImpuestoAndTarifa(
                    request.getCodigoImpuesto(), request.getTarifa());
            if (opt.isPresent()) {
                responseObserver.onNext(GetTaxRateByRateResponse.newBuilder()
                        .setSuccess(true).setTaxRate(mapTaxRateInfo(opt.get())).build());
            } else {
                responseObserver.onNext(GetTaxRateByRateResponse.newBuilder()
                        .setSuccess(false).setMessage("No vigente tax rate found for tarifa: " + request.getTarifa())
                        .build());
            }
            responseObserver.onCompleted();
        } catch (Exception e) {
            LOG.errorf(e, "Error getting tax rate by rate");
            responseObserver.onNext(GetTaxRateByRateResponse.newBuilder()
                    .setSuccess(false).setMessage(e.getMessage()).build());
            responseObserver.onCompleted();
        }
    }

    private TaxRateInfo mapTaxRateInfo(
            com.ec.einvoicing.infrastructure.adapter.out.persistence.entity.TarifaImpuestoEntity t) {
        TaxRateInfo.Builder b = TaxRateInfo.newBuilder()
                .setId(t.id)
                .setCodigoImpuesto(t.codigoImpuesto != null ? t.codigoImpuesto : "")
                .setCodigoPorcentaje(t.codigoPorcentaje != null ? t.codigoPorcentaje : 0)
                .setDescripcion(t.descripcion != null ? t.descripcion : "")
                .setTarifa(t.tarifa != null ? t.tarifa.doubleValue() : 0.0)
                .setVigente(Boolean.TRUE.equals(t.vigente));
        if (t.fechaInicio != null) {
            b.setFechaInicio(t.fechaInicio.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
        if (t.fechaFin != null) {
            b.setFechaFin(t.fechaFin.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
        return b.build();
    }
}
