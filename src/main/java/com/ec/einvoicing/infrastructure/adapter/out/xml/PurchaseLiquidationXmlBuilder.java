package com.ec.einvoicing.infrastructure.adapter.out.xml;

import com.ec.einvoicing.domain.model.authorization.AccessKey;
import com.ec.einvoicing.domain.model.company.Company;
import com.ec.einvoicing.domain.model.partner.Partner;
import com.ec.einvoicing.domain.model.tax.TaxInfo;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static com.ec.einvoicing.infrastructure.adapter.out.xml.CommonXmlHelper.*;

/**
 * Builds XML for Ecuador Purchase Liquidation (liquidacionCompra v1.1.0).
 */
public class PurchaseLiquidationXmlBuilder {

    public static class PurchaseLiquidationData {
        public Company company;
        public AccessKey accessKey;
        public Partner supplier;
        public String emissionAddress;
        public String issueDate;
        public BigDecimal totalWithoutTax;
        public BigDecimal totalDiscount;
        public BigDecimal totalAmount;
        public List<InvoiceXmlBuilder.LineData> lines;
        public List<TaxInfo> taxTotals;
        public List<InvoiceXmlBuilder.PaymentData> payments;
        public Map<String, String> additionalInfo;
        public List<InvoiceXmlBuilder.ReimbursementData> reimbursements;
    }

    public String build(PurchaseLiquidationData data) throws Exception {
        Document doc = createDocument();
        Element root = doc.createElement("liquidacionCompra");
        root.setAttribute("id", "comprobante");
        root.setAttribute("version", "1.1.0");
        doc.appendChild(root);

        root.appendChild(buildInfoTributaria(doc, data.company, data.accessKey, data.emissionAddress, null));

        // infoLiquidacionCompra
        Element info = doc.createElement("infoLiquidacionCompra");
        appendElement(doc, info, "fechaEmision", data.issueDate);
        appendElement(doc, info, "dirEstablecimiento", data.emissionAddress);

        if (data.company.getSpecialTaxpayerNumber() != null && !data.company.getSpecialTaxpayerNumber().isEmpty()) {
            appendElement(doc, info, "contribuyenteEspecial", data.company.getSpecialTaxpayerNumber());
        }

        appendElement(doc, info, "obligadoContabilidad", data.company.isForcedAccounting() ? "SI" : "NO");
        appendElement(doc, info, "tipoIdentificacionProveedor", data.supplier.getSriCode());
        appendElement(doc, info, "razonSocialProveedor", data.supplier.getName());
        appendElement(doc, info, "identificacionProveedor", data.supplier.getVat());

        if (data.supplier.getAddress() != null && !data.supplier.getAddress().isEmpty()) {
            appendElement(doc, info, "direccionProveedor", data.supplier.getAddress());
        }

        appendAmountElement(doc, info, "totalSinImpuestos", data.totalWithoutTax);
        appendAmountElement(doc, info, "totalDescuento",
                data.totalDiscount != null ? data.totalDiscount : BigDecimal.ZERO);

        // totalConImpuestos
        Element totalConImpuestos = doc.createElement("totalConImpuestos");
        for (TaxInfo tax : data.taxTotals) {
            Element ti = doc.createElement("totalImpuesto");
            appendElement(doc, ti, "codigo", String.valueOf(tax.getTaxGroupCode()));
            appendElement(doc, ti, "codigoPorcentaje", String.valueOf(tax.getSubtaxCode()));
            appendAmountElement(doc, ti, "baseImponible", tax.getBaseAmount());
            appendAmountElement(doc, ti, "tarifa", tax.getRate());
            appendAmountElement(doc, ti, "valor", tax.getTaxAmount());
            totalConImpuestos.appendChild(ti);
        }
        info.appendChild(totalConImpuestos);

        appendAmountElement(doc, info, "importeTotal", data.totalAmount);
        appendElement(doc, info, "moneda", "DOLAR");

        // pagos
        if (data.payments != null && !data.payments.isEmpty()) {
            Element pagos = doc.createElement("pagos");
            for (InvoiceXmlBuilder.PaymentData p : data.payments) {
                Element pago = doc.createElement("pago");
                appendElement(doc, pago, "formaPago", p.methodCode);
                appendAmountElement(doc, pago, "total", p.amount);
                appendElement(doc, pago, "plazo", String.valueOf(p.termDays));
                appendElement(doc, pago, "unidadTiempo", p.timeUnit != null ? p.timeUnit : "dias");
                pagos.appendChild(pago);
            }
            info.appendChild(pagos);
        }

        root.appendChild(info);

        // detalles (same structure as invoice)
        Element detalles = doc.createElement("detalles");
        for (InvoiceXmlBuilder.LineData line : data.lines) {
            Element detalle = doc.createElement("detalle");
            appendElement(doc, detalle, "codigoPrincipal", line.productCode != null ? line.productCode : "N/A");
            appendElement(doc, detalle, "descripcion", line.description);
            appendQuantityElement(doc, detalle, "cantidad", line.quantity);
            appendPriceElement(doc, detalle, "precioUnitario", line.unitPrice);
            appendAmountElement(doc, detalle, "descuento", line.discount != null ? line.discount : BigDecimal.ZERO);
            appendAmountElement(doc, detalle, "precioTotalSinImpuesto", line.totalWithoutTax);

            if (line.taxes != null && !line.taxes.isEmpty()) {
                Element impuestos = doc.createElement("impuestos");
                for (TaxInfo tax : line.taxes) {
                    Element imp = doc.createElement("impuesto");
                    appendElement(doc, imp, "codigo", String.valueOf(tax.getTaxGroupCode()));
                    appendElement(doc, imp, "codigoPorcentaje", String.valueOf(tax.getSubtaxCode()));
                    appendAmountElement(doc, imp, "tarifa", tax.getRate());
                    appendAmountElement(doc, imp, "baseImponible", tax.getBaseAmount());
                    appendAmountElement(doc, imp, "valor", tax.getTaxAmount());
                    impuestos.appendChild(imp);
                }
                detalle.appendChild(impuestos);
            }
            detalles.appendChild(detalle);
        }
        root.appendChild(detalles);

        Element infoAd = buildInfoAdicional(doc, data.additionalInfo);
        if (infoAd != null)
            root.appendChild(infoAd);

        return serializeToString(doc);
    }
}
