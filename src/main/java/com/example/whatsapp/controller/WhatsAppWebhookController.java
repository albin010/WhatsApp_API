package com.example.whatsapp.controller;

import com.example.whatsapp.config.WebhookSignatureValidator;
import com.example.whatsapp.service.WhatsAppWebhookService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/whatsapp")
public class WhatsAppWebhookController {

    @Value("${whatsapp.verify-token}")
    private String verifyToken;

    private final WhatsAppWebhookService webhookService;
    private final WebhookSignatureValidator signatureValidator;

    public WhatsAppWebhookController(
            WhatsAppWebhookService webhookService,
            WebhookSignatureValidator signatureValidator) {

        this.webhookService = webhookService;
        this.signatureValidator = signatureValidator;
    }

    @GetMapping
    public ResponseEntity<String> verifyWebhook(

            @RequestParam(
                    name = "hub.mode",
                    required = false
            )
            String mode,

            @RequestParam(
                    name = "hub.verify_token",
                    required = false
            )
            String token,

            @RequestParam(
                    name = "hub.challenge",
                    required = false
            )
            String challenge) {

        if ("subscribe".equals(mode)
                && verifyToken.equals(token)) {

            return ResponseEntity.ok(challenge);
        }

        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body("Webhook verification failed");
    }

    @PostMapping
    public ResponseEntity<String> receiveWebhook(

            @RequestHeader(
                    value = "X-Hub-Signature-256",
                    required = false
            )
            String signature,

            @RequestBody String payload) {

        if (!signatureValidator.isValid(
                payload,
                signature)) {

            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("Invalid signature");
        }

        webhookService.processWebhook(payload);

        return ResponseEntity.ok("EVENT_RECEIVED");
    }
}