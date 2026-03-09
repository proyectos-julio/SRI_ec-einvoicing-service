package com.ec.einvoicing.infrastructure.adapter.out.xml;

import com.ec.einvoicing.domain.model.authorization.AccessKey;
import com.ec.einvoicing.domain.model.company.Company;
import com.ec.einvoicing.domain.model.partner.Partner;
import com.ec.einvoicing.domain.model.tax.TaxInfo;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.ec.einvoicing.infrastructure.adapter.out.xml.CommonXmlHelper.*;

/**
 * Builds XML for Ecuador Invoice (factura v2.1.0).
 * Ported from Odoo _l10n_ec_get_invoice_edi_data and related templates.
 */
public class InvoiceXmlBuilder {

    /**
     * Data needed to generate an invoice XML.
     */
    public static class InvoiceData {
        public Company company;
        public AccessKey accessKey;
        public Partner buyer;
        public String emissionAddress;
        public String invoiceDate; // dd/MM/yyyy
        public BigDecimal totalWithoutTax;
        public BigDecimal totalDiscount;
        public BigDecimal totalAmount;
        public BigDecimal tip; // propina
        public List<LineData> lines;
        public List<TaxInfo> taxTotals;
        public List<PaymentData> payments;
        public Map<String, String> additionalInfo;
        public List<ReimbursementData> reimbursements;
    }

    public static class LineData {
        public String productCode;
        public String auxiliaryCode;
        public String description;
        public BigDecimal quantity;
        public BigDecimal unitPrice;
        public BigDecimal discount;
        public BigDecimal totalWithoutTax;
        public List<TaxInfo> taxes;
    }

    public static class PaymentData {
        public String methodCode;
        public BigDecimal amount;
        public int termDays;
        public String timeUnit;
    }

    public static class ReimbursementData {
        public String supplierIdType;
        public String supplierId;
        public String supplierCountryCode;
        public String supplierType;
        public String documentTypeCode;
        public String entityNumber;
        public String emissionNumber;
        public String sequentialNumber;
        public String issueDate;
        public String authorizationNumber;
        public String taxCode;
        public int percentageCode;
        public BigDecimal taxRate;
        public BigDecimal taxBase;
        public BigDecimal taxAmount;
    }

    /**
     * Generates the complete invoice XML.
     */
    public String build(InvoiceData data) throws Exception {
        Document doc = createDocument();
        Element root = doc.createElement("factura");
        root.setAttribute("id", "comprobante");
        root.setAttribute("version", "2.1.0");
        doc.appendChild(root);

        // 1. infoTributaria
        Element infoTrib = buildInfoTributaria(doc, data.company, data.accessKey,
                data.emissionAddress, data.accessKey.getSequential());
        root.appendChild(infoTrib);

        // 2. infoFactura
        Element infoFactura = buildInfoFactura(doc, data);
        root.appendChild(infoFactura);

        // 3. detalles
        Element detalles = buildDetalles(doc, data.lines);
        root.appendChild(detalles);

        // 4. reembolsos (if any)
        if (data.reimbursements != null && !data.reimbursements.isEmpty()) {
            Element reembolsos = buildReembolsos(doc, data.reimbursements);
            root.appendChild(reembolsos);
        }

        // 5. infoAdicional
        Element infoAd = buildInfoAdicional(doc, data.additionalInfo);
        if (infoAd != null)
            root.appendChild(infoAd);

        return serializeToString(doc);
    }

    private Element buildInfoFactura(Document doc, InvoiceData data) {
        Element info = doc.createElement("infoFactura");

        appendElement(doc, info, "fechaEmision", data.invoiceDate);
        appendElement(doc, info, "dirEstablecimiento", data.emissionAddress);

        // Special taxpayer
        if (data.company.getSpecialTaxpayerNumber() != null && !data.company.getSpecialTaxpayerNumber().isEmpty()) {
            appendElement(doc, info, "contribuyenteEspecial", data.company.getSpecialTaxpayerNumber());
        }

        appendElement(doc, info, "obligadoContabilidad", data.company.isForcedAccounting() ? "SI" : "NO");
        appendElement(doc, info, "tipoIdentificacionComprador", data.buyer.getSriCode());
        appendElement(doc, info, "razonSocialComprador", data.buyer.getName());
        appendElement(doc, info, "identificacionComprador", data.buyer.getVat());

        if (data.buyer.getAddress() != null && !data.buyer.getAddress().isEmpty()) {
            appendElement(doc, info, "direccionComprador", data.buyer.getAddress());
        }

        // totalSinImpuestos
        appendAmountElement(doc, info, "totalSinImpuestos", data.totalWithoutTax);

        // totalDescuento
        appendAmountElement(doc, info, "totalDescuento",
                data.totalDiscount != null ? data.totalDiscount : BigDecimal.ZERO);

        // totalConImpuestos
        Element totalConImpuestos = doc.createElement("totalConImpuestos");
        for (TaxInfo tax : data.taxTotals) {
            Element totalImpuesto = doc.createElement("totalImpuesto");
            appendElement(doc, totalImpuesto, "codigo", String.valueOf(tax.getTaxGroupCode()));
            appendElement(doc, totalImpuesto, "codigoPorcentaje", String.valueOf(tax.getSubtaxCode()));
            appendAmountElement(doc, totalImpuesto, "baseImponible", tax.getBaseAmount());
            appendAmountElement(doc, totalImpuesto, "tarifa", tax.getRate());
            appendAmountElement(doc, totalImpuesto, "valor", tax.getTaxAmount());
            totalConImpuestos.appendChild(totalImpuesto);
        }
        info.appendChild(totalConImpuestos);

        // propina
        appendAmountElement(doc, info, "propina", data.tip != null ? data.tip : BigDecimal.ZERO);

        // importeTotal
        appendAmountElement(doc, info, "importeTotal", data.totalAmount);

        // moneda
        appendElement(doc, info, "moneda", "DOLAR");

        // pagos
        if (data.payments != null && !data.payments.isEmpty()) {
            Element pagos = doc.createElement("pagos");
            for (PaymentData payment : data.payments) {
                Element pago = doc.createElement("pago");
                appendElement(doc, pago, "formaPago", payment.methodCode);
                appendAmountElement(doc, pago, "total", payment.amount);
                appendElement(doc, pago, "plazo", String.valueOf(payment.termDays));
                appendElement(doc, pago, "unidadTiempo", payment.timeUnit != null ? payment.timeUnit : "dias");
                pagos.appendChild(pago);
            }
            info.appendChild(pagos);
        }

        return info;
    }

    private Element buildDetalles(Document doc, List<LineData> lines) {
        Element detalles = doc.createElement("detalles");

        for (LineData line : lines) {
            Element detalle = doc.createElement("detalle");

            appendElement(doc, detalle, "codigoPrincipal", line.productCode != null ? line.productCode : "N/A");
            if (line.auxiliaryCode != null && !line.auxiliaryCode.isEmpty()) {
                appendElement(doc, detalle, "codigoAuxiliar", line.auxiliaryCode);
            }
            appendElement(doc, detalle, "descripcion", line.description);
            appendQuantityElement(doc, detalle, "cantidad", line.quantity);
            appendPriceElement(doc, detalle, "precioUnitario", line.unitPrice);
            appendAmountElement(doc, detalle, "descuento", line.discount != null ? line.discount : BigDecimal.ZERO);
            appendAmountElement(doc, detalle, "precioTotalSinImpuesto", line.totalWithoutTax);

            // impuestos
            if (line.taxes != null && !line.taxes.isEmpty()) {
                Element impuestos = doc.createElement("impuestos");
                for (TaxInfo tax : line.taxes) {
                    Element impuesto = doc.createElement("impuesto");
                    appendElement(doc, impuesto, "codigo", String.valueOf(tax.getTaxGroupCode()));
                    appendElement(doc, impuesto, "codigoPorcentaje", String.valueOf(tax.getSubtaxCode()));
                    appendAmountElement(doc, impuesto, "tarifa", tax.getRate());
                    appendAmountElement(doc, impuesto, "baseImponible", tax.getBaseAmount());
                    appendAmountElement(doc, impuesto, "valor", tax.getTaxAmount());
                    impuestos.appendChild(impuesto);
                }
                detalle.appendChild(impuestos);
            }

            detalles.appendChild(detalle);
        }

        return detalles;
    }

    private Element buildReembolsos(Document doc, List<ReimbursementData> reimbursements) {
        Element reembolsos = doc.createElement("reembolsos");

        for (ReimbursementData r : reimbursements) {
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

            // detalleImpuestos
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

        return reembolsos;
    }
}
