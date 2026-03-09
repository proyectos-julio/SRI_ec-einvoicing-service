package com.ec.einvoicing.domain.port.out;

import com.ec.einvoicing.domain.model.authorization.AuthorizationResult;

/**
 * Outbound port for SRI SOAP web service communication.
 */
public interface SriClientPort {

    /**
     * Sends XML document to SRI for validation (Reception step).
     *
     * @param xmlBytes     signed XML document bytes
     * @param receptionUrl the SRI reception WSDL URL
     * @return reception result
     */
    AuthorizationResult sendDocument(byte[] xmlBytes, String receptionUrl);

    /**
     * Checks authorization status of a document by access key (Authorization step).
     *
     * @param accessKey        49-digit access key
     * @param authorizationUrl the SRI authorization WSDL URL
     * @return authorization result
     */
    AuthorizationResult checkAuthorization(String accessKey, String authorizationUrl);
}
