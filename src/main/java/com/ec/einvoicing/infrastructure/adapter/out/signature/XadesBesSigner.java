package com.ec.einvoicing.infrastructure.adapter.out.signature;

import com.ec.einvoicing.domain.port.out.XmlSignerPort;
import jakarta.enterprise.context.ApplicationScoped;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayInputStream;
import java.io.StringWriter;
import java.security.KeyStore;

import xades4j.algorithms.EnvelopedSignatureTransform;
import xades4j.production.DataObjectReference;
import xades4j.production.SignedDataObjects;
import xades4j.production.XadesBesSigningProfile;
import xades4j.production.XadesSigner;
import xades4j.properties.DataObjectFormatProperty;
import xades4j.providers.KeyingDataProvider;
import xades4j.providers.impl.KeyStoreKeyingDataProvider;

/**
 * XAdES-BES signing implementation using xades4j.
 * The SRI requires strict XAdES-BES structures which xades4j provides natively.
 */
@ApplicationScoped
public class XadesBesSigner implements XmlSignerPort {

    @Override
    public String signXml(String xml, byte[] pkcs12Data, String password, String keyAlias) {
        try {
            // Parse XML Document
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            Document doc = dbf.newDocumentBuilder().parse(new ByteArrayInputStream(xml.getBytes("UTF-8")));

            // The SRI expects the root element to have id="comprobante"
            Element rootElement = doc.getDocumentElement();
            rootElement.setAttribute("id", "comprobante");
            rootElement.setIdAttribute("id", true);

            // Create xades4j KeyingDataProvider from the PKCS12 bytes
            KeyingDataProvider kp = new CustomKeyingDataProvider(pkcs12Data, password, keyAlias);

            // Configure XAdES signer
            XadesSigner signer = new XadesBesSigningProfile(kp).newSigner();

            // We want to sign the #comprobante element
            xades4j.properties.DataObjectDesc objToSign = new DataObjectReference("#comprobante")
                    .withTransform(new EnvelopedSignatureTransform())
                    .withDataObjectFormat(new DataObjectFormatProperty("text/xml", "Comprobante electronico"));

            SignedDataObjects dataObjs = new SignedDataObjects(objToSign);

            // Sign directly into the root element (Enveloped signature)
            signer.sign(dataObjs, rootElement);

            // Convert back to String
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "no");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");

            StringWriter writer = new StringWriter();
            transformer.transform(new DOMSource(doc), new StreamResult(writer));

            return writer.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error signing XML with xades4j: " + e.getMessage(), e);
        }
    }

    // Removed FirstCertificateKeyingDataProvider since we now use
    // CustomKeyingDataProvider
}
