package com.ec.einvoicing.infrastructure.adapter.out.sri;

import com.ec.einvoicing.domain.model.authorization.AuthorizationResult;
import com.ec.einvoicing.domain.port.out.SriClientPort;
import jakarta.enterprise.context.ApplicationScoped;
import org.jboss.logging.Logger;

import javax.xml.namespace.QName;
import jakarta.xml.soap.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/**
 * SRI SOAP Web Service client.
 * Implements the 2-step flow: Reception (validarComprobante) → Authorization
 * (autorizacionComprobante).
 * URLs are provided per-call from the database (per empresa).
 */
@ApplicationScoped
public class SriSoapClient implements SriClientPort {

    private static final Logger LOG = Logger.getLogger(SriSoapClient.class);

    @Override
    public AuthorizationResult sendDocument(byte[] xmlBytes, String receptionUrl) {
        AuthorizationResult result = new AuthorizationResult();

        try {
            LOG.infof("Sending document to SRI reception: %s", receptionUrl);

            // Step 1: Send to reception service (validarComprobante)
            String xmlBase64 = Base64.getEncoder().encodeToString(xmlBytes);

            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();

            try {
                // Build SOAP request for validarComprobante
                MessageFactory messageFactory = MessageFactory.newInstance();
                SOAPMessage soapMessage = messageFactory.createMessage();
                SOAPPart soapPart = soapMessage.getSOAPPart();
                SOAPEnvelope envelope = soapPart.getEnvelope();
                SOAPBody body = envelope.getBody();

                QName validarQName = new QName("http://ec.gob.sri.ws.recepcion", "validarComprobante");
                SOAPBodyElement validarElement = body.addBodyElement(validarQName);
                SOAPElement xmlElement = validarElement.addChildElement(new QName("", "xml"));
                xmlElement.setTextContent(xmlBase64);
                soapMessage.saveChanges();

                // Call reception service
                SOAPMessage response = soapConnection.call(soapMessage, new URL(receptionUrl));
                SOAPBody responseBody = response.getSOAPBody();

                // Parse reception response
                if (responseBody.hasFault()) {
                    result.getErrors().add("SOAP Fault: " + responseBody.getFault().getFaultString());
                    return result;
                }

                String estado = extractTextContent(responseBody, "estado");
                LOG.infof("SRI reception response: estado=%s", estado);

                if ("RECIBIDA".equals(estado)) {
                    result.setState("RECIBIDA");
                } else if ("DEVUELTA".equals(estado)) {
                    result.setState("DEVUELTA");
                    List<String> messages = extractMessages(responseBody);
                    result.setErrors(messages);
                } else {
                    result.setState(estado != null ? estado : "UNKNOWN");
                    result.getErrors().add("Unexpected reception state: " + estado);
                }
            } finally {
                soapConnection.close();
            }

        } catch (Exception e) {
            LOG.errorf(e, "Error sending document to SRI");
            result.getErrors().add("Error connecting to SRI: " + e.getMessage());
        }

        return result;
    }

    @Override
    public AuthorizationResult checkAuthorization(String accessKey, String authorizationUrl) {
        AuthorizationResult result = new AuthorizationResult();

        try {
            LOG.infof("Checking authorization at SRI: %s for key: %s", authorizationUrl, accessKey);

            SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
            SOAPConnection soapConnection = soapConnectionFactory.createConnection();

            try {
                MessageFactory messageFactory = MessageFactory.newInstance();
                SOAPMessage soapMessage = messageFactory.createMessage();
                SOAPPart soapPart = soapMessage.getSOAPPart();
                SOAPEnvelope envelope = soapPart.getEnvelope();
                SOAPBody body = envelope.getBody();

                QName autorizarQName = new QName("http://ec.gob.sri.ws.autorizacion", "autorizacionComprobante");
                SOAPBodyElement autorizarElement = body.addBodyElement(autorizarQName);
                SOAPElement claveElement = autorizarElement.addChildElement(new QName("", "claveAccesoComprobante"));
                claveElement.setTextContent(accessKey);
                soapMessage.saveChanges();

                SOAPMessage response = soapConnection.call(soapMessage, new URL(authorizationUrl));
                SOAPBody responseBody = response.getSOAPBody();

                if (responseBody.hasFault()) {
                    result.getErrors().add("SOAP Fault: " + responseBody.getFault().getFaultString());
                    return result;
                }

                // Parse authorization response
                String estado = extractTextContent(responseBody, "estado");
                result.setState(estado);

                if ("AUTORIZADO".equals(estado)) {
                    result.setAuthorizationNumber(extractTextContent(responseBody, "numeroAutorizacion"));
                    result.setAuthorizationDate(extractTextContent(responseBody, "fechaAutorizacion"));
                    result.setAuthorizationXml(extractTextContent(responseBody, "comprobante"));
                } else if ("EN PROCESO".equals(estado)) {
                    result.getWarnings().add("Document is still being processed by SRI");
                } else {
                    List<String> messages = extractMessages(responseBody);
                    result.setErrors(messages);
                }

                LOG.infof("SRI authorization response: estado=%s", estado);

            } finally {
                soapConnection.close();
            }

        } catch (Exception e) {
            LOG.errorf(e, "Error checking authorization at SRI");
            result.getErrors().add("Error connecting to SRI: " + e.getMessage());
        }

        return result;
    }

    private String extractTextContent(SOAPBody body, String tagName) {
        try {
            var nodeList = body.getElementsByTagName(tagName);
            if (nodeList.getLength() > 0) {
                return nodeList.item(0).getTextContent();
            }
        } catch (Exception e) {
            LOG.warnf("Could not extract tag '%s': %s", tagName, e.getMessage());
        }
        return null;
    }

    private List<String> extractMessages(SOAPBody body) {
        List<String> messages = new ArrayList<>();
        try {
            var mensajeNodes = body.getElementsByTagName("mensaje");
            for (int i = 0; i < mensajeNodes.getLength(); i++) {
                var node = mensajeNodes.item(i);
                String tipo = getChildText(node, "tipo");
                String identificador = getChildText(node, "identificador");
                String mensaje = getChildText(node, "mensaje");
                String infoAdicional = getChildText(node, "informacionAdicional");

                StringBuilder sb = new StringBuilder();
                if (tipo != null)
                    sb.append("[").append(tipo).append("] ");
                if (identificador != null)
                    sb.append("(").append(identificador).append(") ");
                if (mensaje != null)
                    sb.append(mensaje);
                if (infoAdicional != null)
                    sb.append(" - ").append(infoAdicional);

                messages.add(sb.toString().trim());
            }
        } catch (Exception e) {
            LOG.warnf("Could not extract messages: %s", e.getMessage());
        }
        return messages;
    }

    private String getChildText(org.w3c.dom.Node parent, String childName) {
        var children = parent.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            if (childName.equals(children.item(i).getLocalName()) || childName.equals(children.item(i).getNodeName())) {
                return children.item(i).getTextContent();
            }
        }
        return null;
    }
}
