package com.ec.einvoicing.infrastructure.adapter.out.signature;

import xades4j.providers.KeyingDataProvider;
import xades4j.providers.SigningCertChainException;
import xades4j.providers.SigningKeyException;
import java.io.ByteArrayInputStream;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Enumeration;

public class CustomKeyingDataProvider implements KeyingDataProvider {
    
    private final PrivateKey signingKey;
    private final List<X509Certificate> signingCertificateChain;

    public CustomKeyingDataProvider(byte[] pkcs12Data, String password, String keyAlias) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        keyStore.load(new ByteArrayInputStream(pkcs12Data), password.toCharArray());
        
        String alias = keyAlias;
        if (alias == null || alias.isEmpty()) {
            Enumeration<String> aliases = keyStore.aliases();
            if (aliases.hasMoreElements()) {
                alias = aliases.nextElement();
            } else {
                throw new IllegalArgumentException("No keys found in keystore");
            }
        }
        
        this.signingKey = (PrivateKey) keyStore.getKey(alias, password.toCharArray());
        if (this.signingKey == null) {
            throw new IllegalArgumentException("Private key not found for alias: " + alias);
        }
        
        this.signingCertificateChain = new ArrayList<>();
        java.security.cert.Certificate[] chain = keyStore.getCertificateChain(alias);
        if (chain != null) {
            for (java.security.cert.Certificate cert : chain) {
                this.signingCertificateChain.add((X509Certificate) cert);
            }
        } else {
            X509Certificate cert = (X509Certificate) keyStore.getCertificate(alias);
            if (cert == null) {
                throw new IllegalArgumentException("Certificate not found for alias: " + alias);
            }
            this.signingCertificateChain.add(cert);
        }
    }

    @Override
    public List<X509Certificate> getSigningCertificateChain() throws SigningCertChainException {
        return this.signingCertificateChain;
    }

    @Override
    public PrivateKey getSigningKey(X509Certificate signingCert) throws SigningKeyException {
        return this.signingKey;
    }
}
