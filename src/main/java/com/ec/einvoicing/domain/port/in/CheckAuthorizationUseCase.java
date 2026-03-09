package com.ec.einvoicing.domain.port.in;

import com.ec.einvoicing.domain.model.authorization.AuthorizationResult;

/**
 * Inbound port: Check authorization status of a document.
 */
public interface CheckAuthorizationUseCase {
    AuthorizationResult checkAuthorization(String accessKey, boolean production);
}
