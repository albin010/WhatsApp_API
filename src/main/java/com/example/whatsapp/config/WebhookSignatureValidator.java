package com.example.whatsapp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import java.nio.charset.StandardCharsets;

@Component
public class WebhookSignatureValidator {

    @Value("${whatsapp.app-secret}")
    private String appSecret;

    public boolean isValid(
            String payload,
            String signature) {

        if (signature == null
                || !signature.startsWith("sha256=")) {

            return false;
        }

        try {

            String expectedSignature =
                    "sha256="
                            + calculateHmac(payload);

            return constantTimeEquals(
                    expectedSignature,
                    signature
            );

        } catch (Exception e) {

            return false;
        }
    }

    private String calculateHmac(
            String payload) throws Exception {

        Mac mac =
                Mac.getInstance("HmacSHA256");

        SecretKeySpec secretKey =
                new SecretKeySpec(
                        appSecret.getBytes(
                                StandardCharsets.UTF_8
                        ),
                        "HmacSHA256"
                );

        mac.init(secretKey);

        byte[] hash =
                mac.doFinal(
                        payload.getBytes(
                                StandardCharsets.UTF_8
                        )
                );

        StringBuilder result =
                new StringBuilder();

        for (byte b : hash) {

            result.append(
                    String.format(
                            "%02x",
                            b
                    )
            );
        }

        return result.toString();
    }

    private boolean constantTimeEquals(
            String a,
            String b) {

        if (a == null || b == null) {
            return false;
        }

        return java.security.MessageDigest
                .isEqual(
                        a.getBytes(StandardCharsets.UTF_8),
                        b.getBytes(StandardCharsets.UTF_8)
                );
    }
}