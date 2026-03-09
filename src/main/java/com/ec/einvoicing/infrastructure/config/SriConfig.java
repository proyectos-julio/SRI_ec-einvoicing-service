package com.ec.einvoicing.infrastructure.config;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;
import io.smallrye.config.WithName;

/**
 * Configuration for SRI web services.
 */
@ConfigMapping(prefix = "sri")
public interface SriConfig {

    @WithName("environment")
    @WithDefault("TEST")
    String environment();

    @WithName("test.reception-url")
    String testReceptionUrl();

    @WithName("test.authorization-url")
    String testAuthorizationUrl();

    @WithName("production.reception-url")
    String productionReceptionUrl();

    @WithName("production.authorization-url")
    String productionAuthorizationUrl();

    @WithName("timeout-seconds")
    @WithDefault("20")
    int timeoutSeconds();

    default String getReceptionUrl(boolean production) {
        return production ? productionReceptionUrl() : testReceptionUrl();
    }

    default String getAuthorizationUrl(boolean production) {
        return production ? productionAuthorizationUrl() : testAuthorizationUrl();
    }
}
