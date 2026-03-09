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
 * Builds XML for Ecuador Credit Note (notaCredito v1.1.0).
 */
public class CreditNoteXmlBuilder {

    public static class CreditNoteData {
        public Company company;
        public AccessKey accessKey;
        public Partner buyer;
        public String emissionAddress;
        public String issueDate;
        public String modifiedDocumentCode;
        public String modifiedDocumentNumber;
        public String modifiedDocumentDate;
        public String reason;
        public BigDecimal totalWithoutTax;
        public BigDecimal modificationValue;
        public List<InvoiceXmlBuilder.LineData> lines;
        public List<TaxInfo> taxTotals;
        public Map<String, String> additionalInfo;
    }

    public String build(CreditNoteData data) throws Exception {
        Document doc = createDocument();
        Element root = doc.createElement("notaCredito");
        root.setAttribute("id", "comprobante");
        root.setAttribute("version", "1.1.0");
        doc.appendChild(root);

        // infoTributaria
        root.appendChild(buildInfoTributaria(doc, data.company, data.accessKey, data.emissionAddress, null));

        // infoNotaCredito
        Element info = doc.createElement("infoNotaCredito");
        appendElement(doc, info, "fechaEmision", data.issueDate);
        appendElement(doc, info, "dirEstablecimiento", data.emissionAddress);

        if (data.company.getSpecialTaxpayerNumber() != null && !data.company.getSpecialTaxpayerNumber().isEmpty()) {
            appendElement(doc, info, "contribuyenteEspecial", data.company.getSpecialTaxpayerNumber());
        }

        appendElement(doc, info, "obligadoContabilidad", data.company.isForcedAccounting() ? "SI" : "NO");
        appendElement(doc, info, "tipoIdentificacionComprador", data.buyer.getSriCode());
        appendElement(doc, info, "razonSocialComprador", data.buyer.getName());
        appendElement(doc, info, "identificacionComprador", data.buyer.getVat());
        appendElement(doc, info, "codDocModificado", data.modifiedDocumentCode);
        appendElement(doc, info, "numDocModificado", data.modifiedDocumentNumber);
        appendElement(doc, info, "fechaEmisionDocSustento", data.modifiedDocumentDate);
        appendAmountElement(doc, info, "totalSinImpuestos", data.totalWithoutTax);
        appendAmountElement(doc, info, "valorModificacion", data.modificationValue);
        appendElement(doc, info, "moneda", "DOLAR");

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

        appendElement(doc, info, "motivo", data.reason);
        root.appendChild(info);

        // detalles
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

        // infoAdicional
        Element infoAd = buildInfoAdicional(doc, data.additionalInfo);
        if (infoAd != null)
            root.appendChild(infoAd);

        return serializeToString(doc);
    }
}
