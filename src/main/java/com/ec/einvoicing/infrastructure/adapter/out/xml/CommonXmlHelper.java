package com.ec.einvoicing.infrastructure.adapter.out.xml;

import com.ec.einvoicing.domain.model.company.Company;
import com.ec.einvoicing.domain.model.company.CompanyRegime;
import com.ec.einvoicing.domain.model.authorization.AccessKey;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Common XML helper methods for SRI electronic document generation.
 * Ported from Odoo's account_edi_format.py XML generation logic.
 */
public class CommonXmlHelper {

    private static final int DECIMAL_PLACES = 2;
    private static final int TAX_DECIMAL_PLACES = 2;
    private static final int QTY_DECIMAL_PLACES = 6;
    private static final int PRICE_DECIMAL_PLACES = 6;

    /**
     * Creates a new XML Document.
     */
    public static Document createDocument() throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.newDocument();
    }

    /**
     * Appends a child element with text content.
     */
    public static Element appendElement(Document doc, Element parent, String tagName, String value) {
        Element el = doc.createElement(tagName);
        if (value != null) {
            el.setTextContent(value);
        }
        parent.appendChild(el);
        return el;
    }

    /**
     * Appends a child element with a BigDecimal formatted to specified places.
     */
    public static Element appendDecimalElement(Document doc, Element parent, String tagName,
            BigDecimal value, int decimalPlaces) {
        return appendElement(doc, parent, tagName, formatDecimal(value, decimalPlaces));
    }

    /**
     * Appends a monetary amount element (2 decimal places).
     */
    public static Element appendAmountElement(Document doc, Element parent, String tagName, BigDecimal value) {
        return appendDecimalElement(doc, parent, tagName, value, DECIMAL_PLACES);
    }

    /**
     * Appends a quantity element (6 decimal places).
     */
    public static Element appendQuantityElement(Document doc, Element parent, String tagName, BigDecimal value) {
        return appendDecimalElement(doc, parent, tagName, value, QTY_DECIMAL_PLACES);
    }

    /**
     * Appends a price element (6 decimal places).
     */
    public static Element appendPriceElement(Document doc, Element parent, String tagName, BigDecimal value) {
        return appendDecimalElement(doc, parent, tagName, value, PRICE_DECIMAL_PLACES);
    }

    /**
     * Formats a BigDecimal to string with specified decimal places.
     */
    public static String formatDecimal(BigDecimal value, int decimalPlaces) {
        if (value == null)
            value = BigDecimal.ZERO;
        return value.setScale(decimalPlaces, RoundingMode.HALF_UP).toPlainString();
    }

    /**
     * Builds the infoTributaria section common to all SRI documents.
     * Ported from Odoo's _l10n_ec_get_info_tributaria.
     */
    public static Element buildInfoTributaria(Document doc, Company company, AccessKey accessKey,
            String emissionAddress, String sequentialLabel) {
        Element infoTrib = doc.createElement("infoTributaria");

        appendElement(doc, infoTrib, "ambiente", company.isProductionEnvironment() ? "2" : "1");
        appendElement(doc, infoTrib, "tipoEmision", "1"); // Normal emission
        appendElement(doc, infoTrib, "razonSocial", company.getLegalName());

        if (company.getCommercialName() != null && !company.getCommercialName().isEmpty()) {
            appendElement(doc, infoTrib, "nombreComercial", company.getCommercialName());
        }

        appendElement(doc, infoTrib, "ruc", company.getRuc());
        appendElement(doc, infoTrib, "claveAcceso", accessKey.getValue());
        appendElement(doc, infoTrib, "codDoc", accessKey.getDocumentCode());
        appendElement(doc, infoTrib, "estab", accessKey.getEntity());
        appendElement(doc, infoTrib, "ptoEmi", accessKey.getEmission());
        appendElement(doc, infoTrib, "secuencial", accessKey.getSequential());
        appendElement(doc, infoTrib, "dirMatriz", company.getMainAddress());

        // RIMPE regime
        if (company.getRegime() == CompanyRegime.RIMPE) {
            appendElement(doc, infoTrib, "contribuyenteRimpe", "CONTRIBUYENTE RÉGIMEN RIMPE");
        }

        // Withhold agent
        if (company.getWithholdAgentNumber() != null && !company.getWithholdAgentNumber().isEmpty()) {
            appendElement(doc, infoTrib, "agenteRetencion", company.getWithholdAgentNumber());
        }

        return infoTrib;
    }

    /**
     * Builds the infoAdicional section.
     */
    public static Element buildInfoAdicional(Document doc, java.util.Map<String, String> additionalInfo) {
        if (additionalInfo == null || additionalInfo.isEmpty())
            return null;

        Element infoAd = doc.createElement("infoAdicional");
        for (var entry : additionalInfo.entrySet()) {
            Element campoAd = doc.createElement("campoAdicional");
            campoAd.setAttribute("nombre", entry.getKey());
            campoAd.setTextContent(truncate(entry.getValue(), 300));
            infoAd.appendChild(campoAd);
        }
        return infoAd;
    }

    /**
     * Serializes the XML Document to string.
     */
    public static String serializeToString(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));
        return writer.toString();
    }

    /**
     * Serializes without pretty-print (for signature computation).
     */
    public static String serializeCompact(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "no");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));
        return writer.toString();
    }

    private static String truncate(String value, int maxLength) {
        if (value == null)
            return "";
        return value.length() > maxLength ? value.substring(0, maxLength) : value;
    }
}
