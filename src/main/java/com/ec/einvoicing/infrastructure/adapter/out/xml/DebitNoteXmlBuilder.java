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
 * Builds XML for Ecuador Debit Note (notaDebito v1.0.0).
 */
public class DebitNoteXmlBuilder {

    public static class DebitNoteData {
        public Company company;
        public AccessKey accessKey;
        public Partner buyer;
        public String emissionAddress;
        public String issueDate;
        public String modifiedDocumentCode;
        public String modifiedDocumentNumber;
        public String modifiedDocumentDate;
        public BigDecimal totalWithoutTax;
        public BigDecimal totalValue;
        public List<ReasonData> reasons;
        public List<TaxInfo> taxTotals;
        public List<InvoiceXmlBuilder.PaymentData> payments;
        public Map<String, String> additionalInfo;
    }

    public static class ReasonData {
        public String reason;
        public BigDecimal value;
    }

    public String build(DebitNoteData data) throws Exception {
        Document doc = createDocument();
        Element root = doc.createElement("notaDebito");
        root.setAttribute("id", "comprobante");
        root.setAttribute("version", "1.0.0");
        doc.appendChild(root);

        root.appendChild(buildInfoTributaria(doc, data.company, data.accessKey, data.emissionAddress, null));

        // infoNotaDebito
        Element info = doc.createElement("infoNotaDebito");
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

        // impuestos
        Element impuestos = doc.createElement("impuestos");
        for (TaxInfo tax : data.taxTotals) {
            Element imp = doc.createElement("impuesto");
            appendElement(doc, imp, "codigo", String.valueOf(tax.getTaxGroupCode()));
            appendElement(doc, imp, "codigoPorcentaje", String.valueOf(tax.getSubtaxCode()));
            appendAmountElement(doc, imp, "tarifa", tax.getRate());
            appendAmountElement(doc, imp, "baseImponible", tax.getBaseAmount());
            appendAmountElement(doc, imp, "valor", tax.getTaxAmount());
            impuestos.appendChild(imp);
        }
        info.appendChild(impuestos);

        appendAmountElement(doc, info, "valorTotal", data.totalValue);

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

        // motivos
        Element motivos = doc.createElement("motivos");
        for (ReasonData r : data.reasons) {
            Element motivo = doc.createElement("motivo");
            appendElement(doc, motivo, "razon", r.reason);
            appendAmountElement(doc, motivo, "valor", r.value);
            motivos.appendChild(motivo);
        }
        root.appendChild(motivos);

        Element infoAd = buildInfoAdicional(doc, data.additionalInfo);
        if (infoAd != null)
            root.appendChild(infoAd);

        return serializeToString(doc);
    }
}
