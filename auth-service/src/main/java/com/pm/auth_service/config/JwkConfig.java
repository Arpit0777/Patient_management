
package com.pm.auth_service.config;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.Key;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;

@Configuration
public class JwkConfig {

    @Value("${security.jwt.keystore-path}")
    private String keystorePath;

    @Value("${security.jwt.keystore-password}")
    private String keystorePassword;

    @Value("${security.jwt.key-alias}")
    private String keyAlias;

    @Value("${security.jwt.key-id}")
    private String keyId;

    @Bean
    public JWKSource<SecurityContext> jwkSource() {

        try {
            KeyStore keyStore = KeyStore.getInstance("PKCS12");

            try (InputStream inputStream =
                         Files.newInputStream(Path.of(keystorePath))) {
                keyStore.load(inputStream, keystorePassword.toCharArray());
            }

            Key key = keyStore.getKey(
                    keyAlias,
                    keystorePassword.toCharArray()
            );

            if (!(key instanceof RSAPrivateKey privateKey)) {
                throw new IllegalStateException(
                        "RSA private key not found in keystore"
                );
            }

            Certificate certificate = keyStore.getCertificate(keyAlias);

            if (certificate == null ||
                    !(certificate.getPublicKey() instanceof RSAPublicKey publicKey)) {
                throw new IllegalStateException(
                        "RSA public key certificate not found in keystore"
                );
            }

            RSAKey rsaKey = new RSAKey.Builder(publicKey)
                    .privateKey(privateKey)
                    .keyID(keyId)
                    .build();

            JWKSet jwkSet = new JWKSet(rsaKey);

            return new ImmutableJWKSet<>(jwkSet);

        } catch (Exception ex) {
            throw new IllegalStateException(
                    "Failed to load MediCore RSA signing key",
                    ex
            );
        }
    }

    @Bean
    public JwtDecoder jwtDecoder(
            JWKSource<SecurityContext> jwkSource
    ) {
        return OAuth2AuthorizationServerConfiguration
                .jwtDecoder(jwkSource);
    }

    @Bean
    public AuthorizationServerSettings authorizationServerSettings() {
        return AuthorizationServerSettings.builder()
                .issuer("http://localhost:4003")
                .build();
    }
}
