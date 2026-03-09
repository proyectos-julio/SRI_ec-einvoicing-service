package com.ec.einvoicing.infrastructure.adapter.out.xml;

import com.ec.einvoicing.domain.model.authorization.AccessKey;
import com.ec.einvoicing.domain.model.company.Company;
import com.ec.einvoicing.domain.model.partner.Partner;
import com.ec.einvoicing.domain.model.tax.TaxInfo;
import com.ec.einvoicing.domain.model.tax.WithholdLineInfo;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static com.ec.einvoicing.infrastructure.adapter.out.xml.CommonXmlHelper.*;

/**
 * Builds XML for Ecuador Withhold (comprobanteRetencion v2.0.0).
 * Ported from Odoo's withhold XML template.
 * Structure: infoTributaria + infoCompRetencion + docsSustento (nested with
 * impuestos + retenciones)
 */
public class WithholdXmlBuilder {

    public static class WithholdData {
        public Company company;
        public AccessKey accessKey;
        public Partner subject;
        public String emissionAddress;
        public String issueDate;
        public String fiscalPeriod; // MM/yyyy
        public List<TaxSupportDetailData> taxSupportDetails;
        public Map<String, String> additionalInfo;
        // Foreign partner data
        public ForeignPartnerData foreignData;
    }

    public static class TaxSupportDetailData {
        public String taxSupportCode; // 01-15, 00
        public String sourceDocumentCode; // tipo documento sustento
        public String sourceDocumentNumber; // 15 digits
        public String sourceDocumentDate; // dd/MM/yyyy
        public BigDecimal totalWithoutTax;
        public BigDecimal totalAmount;
        public List<TaxInfo> sourceTaxes; // impuestos del doc sustento
        public List<WithholdLineInfo> withholdLines;
        public InvoiceXmlBuilder.PaymentData payment;
        public List<InvoiceXmlBuilder.ReimbursementData> reimbursements;
    }

    public static class ForeignPartnerData {
        public String paymentLocality; // 01=local, 02=foreign
        public String regimeType; // 01, 02, 03
        public String payingCountryCode;
        public String doubleTaxation; // SI / NO
        public String subjectWithhold; // SI / NO
        public String fiscalPayment; // SI / NO
    }

    public String build(WithholdData data) throws Exception {
        Document doc = createDocument();
        Element root = doc.createElement("comprobanteRetencion");
        root.setAttribute("id", "comprobante");
        root.setAttribute("version", "2.0.0");
        doc.appendChild(root);

        // 1. infoTributaria
        root.appendChild(buildInfoTributaria(doc, data.company, data.accessKey, data.emissionAddress, null));

        // 2. infoCompRetencion
        Element infoRet = doc.createElement("infoCompRetencion");
        appendElement(doc, infoRet, "fechaEmision", data.issueDate);
        appendElement(doc, infoRet, "dirEstablecimiento", data.emissionAddress);

        if (data.company.getSpecialTaxpayerNumber() != null && !data.company.getSpecialTaxpayerNumber().isEmpty()) {
            appendElement(doc, infoRet, "contribuyenteEspecial", data.company.getSpecialTaxpayerNumber());
        }

        appendElement(doc, infoRet, "obligadoContabilidad", data.company.isForcedAccounting() ? "SI" : "NO");
        appendElement(doc, infoRet, "tipoIdentificacionSujetoRetenido", data.subject.getSriCode());

        // Foreign partner data
        if (data.foreignData != null) {
            appendElement(doc, infoRet, "tipoSujetoRetenido", data.foreignData.paymentLocality);
            appendElement(doc, infoRet, "parteRel", data.subject.isRelatedParty() ? "SI" : "NO");
        }

        appendElement(doc, infoRet, "razonSocialSujetoRetenido", data.subject.getName());
        appendElement(doc, infoRet, "identificacionSujetoRetenido", data.subject.getVat());
        appendElement(doc, infoRet, "periodoFiscal", data.fiscalPeriod);
        root.appendChild(infoRet);

        // 3. docsSustento
        Element docsSustento = doc.createElement("docsSustento");
        for (TaxSupportDetailData detail : data.taxSupportDetails) {
            Element docSustento = doc.createElement("docSustento");

            appendElement(doc, docSustento, "codSustento", detail.taxSupportCode);
            appendElement(doc, docSustento, "codDocSustento", detail.sourceDocumentCode);
            appendElement(doc, docSustento, "numDocSustento", detail.sourceDocumentNumber);
            appendElement(doc, docSustento, "fechaEmisionDocSustento", detail.sourceDocumentDate);

            // Foreign withhold fields
            if (data.foreignData != null) {
                appendElement(doc, docSustento, "fechaRegistroContable", detail.sourceDocumentDate);
                appendElement(doc, docSustento, "numAutDocSustento", "9999999999");
                appendElement(doc, docSustento, "pagoLocExt", data.foreignData.paymentLocality);
                if ("02".equals(data.foreignData.paymentLocality)) {
                    appendElement(doc, docSustento, "tipoRegi", data.foreignData.regimeType);
                    appendElement(doc, docSustento, "paisEfecPago", data.foreignData.payingCountryCode);
                    appendElement(doc, docSustento, "aplicConvDobTworb", data.foreignData.doubleTaxation);
                    appendElement(doc, docSustento, "pagExtSujRetNorLeg", data.foreignData.subjectWithhold);
                    appendElement(doc, docSustento, "pagoRegFis", data.foreignData.fiscalPayment);
                }
            }

            appendAmountElement(doc, docSustento, "totalSinImpuestos", detail.totalWithoutTax);
            appendAmountElement(doc, docSustento, "totalComprobantesReembolso",
                    detail.reimbursements != null && !detail.reimbursements.isEmpty()
                            ? detail.totalAmount
                            : BigDecimal.ZERO);

            // impuestosDocSustento (taxes from source document)
            if (detail.sourceTaxes != null && !detail.sourceTaxes.isEmpty()) {
                Element impuestosDoc = doc.createElement("impuestosDocSustento");
                for (TaxInfo tax : detail.sourceTaxes) {
                    Element impDoc = doc.createElement("impuestoDocSustento");
                    appendElement(doc, impDoc, "codImpuestoDocSustento", String.valueOf(tax.getTaxGroupCode()));
                    appendElement(doc, impDoc, "codigoPorcentaje", String.valueOf(tax.getSubtaxCode()));
                    appendAmountElement(doc, impDoc, "baseImponible", tax.getBaseAmount());
                    appendAmountElement(doc, impDoc, "tarifa", tax.getRate());
                    appendAmountElement(doc, impDoc, "valorImpuesto", tax.getTaxAmount());
                    impuestosDoc.appendChild(impDoc);
                }
                docSustento.appendChild(impuestosDoc);
            }

            // retenciones (withhold lines)
            if (detail.withholdLines != null && !detail.withholdLines.isEmpty()) {
                Element retenciones = doc.createElement("retenciones");
                for (WithholdLineInfo wl : detail.withholdLines) {
                    Element retencion = doc.createElement("retencion");
                    appendElement(doc, retencion, "codigo", String.valueOf(wl.getTaxTypeCode()));
                    appendElement(doc, retencion, "codigoRetencion", wl.getTaxCode());
                    appendAmountElement(doc, retencion, "baseImponible", wl.getBaseAmount());
                    appendAmountElement(doc, retencion, "porcentajeRetener", wl.getRate());
                    appendAmountElement(doc, retencion, "valorRetenido", wl.getWithheldAmount());
                    retenciones.appendChild(retencion);
                }
                docSustento.appendChild(retenciones);
            }

            // pagos
            if (detail.payment != null) {
                Element pagos = doc.createElement("pagos");
                Element pago = doc.createElement("pago");
                appendElement(doc, pago, "formaPago", detail.payment.methodCode);
                appendAmountElement(doc, pago, "total", detail.payment.amount);
                pagos.appendChild(pago);
                docSustento.appendChild(pagos);
            }

            // reembolsos (if any)
            if (detail.reimbursements != null && !detail.reimbursements.isEmpty()) {
                Element reembolsos = doc.createElement("reembolsos");
                for (InvoiceXmlBuilder.ReimbursementData r : detail.reimbursements) {
                    Element reembolsoDetalle = doc.createElement("reembolsoDetalle");
                    appendElement(doc, reembolsoDetalle, "tipoIdentificacionProveedorReembolso", r.supplierIdType);
                    appendElement(doc, reembolsoDetalle, "identificacionProveedorReembolso", r.supplierId);
                    appendElement(doc, reembolsoDetalle, "codPaisPagoProveedorReembolso", r.supplierCountryCode);
                    appendElement(doc, reembolsoDetalle, "tipoProveedorReembolso", r.supplierType);
                    appendElement(doc, reembolsoDetalle, "codDocReembolso", r.documentTypeCode);
                    appendElement(doc, reembolsoDetalle, "estabDocReembolso", r.entityNumber);
                    appendElement(doc, reembolsoDetalle, "ptoEmiDocReembolso", r.emissionNumber);
                    appendElement(doc, reembolsoDetalle, "secuencialDocReembolso", r.sequentialNumber);
                    appendElement(doc, reembolsoDetalle, "fechaEmisionDocReembolso", r.issueDate);
                    appendElement(doc, reembolsoDetalle, "numeroautorizacionDocReemb", r.authorizationNumber);

                    Element detalleImpuestos = doc.createElement("detalleImpuestos");
                    Element detalleImpuesto = doc.createElement("detalleImpuesto");
                    appendElement(doc, detalleImpuesto, "codigo", r.taxCode);
                    appendElement(doc, detalleImpuesto, "codigoPorcentaje", String.valueOf(r.percentageCode));
                    appendAmountElement(doc, detalleImpuesto, "tarifa", r.taxRate);
                    appendAmountElement(doc, detalleImpuesto, "baseImponibleReembolso", r.taxBase);
                    appendAmountElement(doc, detalleImpuesto, "impuestoReembolso", r.taxAmount);
                    detalleImpuestos.appendChild(detalleImpuesto);
                    reembolsoDetalle.appendChild(detalleImpuestos);

                    reembolsos.appendChild(reembolsoDetalle);
                }
                docSustento.appendChild(reembolsos);
            }

            docsSustento.appendChild(docSustento);
        }
        root.appendChild(docsSustento);

        // 4. infoAdicional
        Element infoAd = buildInfoAdicional(doc, data.additionalInfo);
        if (infoAd != null)
            root.appendChild(infoAd);

        return serializeToString(doc);
    }
}
