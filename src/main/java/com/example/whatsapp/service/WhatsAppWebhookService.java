package com.example.whatsapp.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Service;

@Service
public class WhatsAppWebhookService {

    private final ObjectMapper objectMapper;
    private final LoyaltyService loyaltyService;
    private final WhatsAppService whatsAppService;

    public WhatsAppWebhookService(
            ObjectMapper objectMapper,
            LoyaltyService loyaltyService,
            WhatsAppService whatsAppService) {

        this.objectMapper = objectMapper;
        this.loyaltyService = loyaltyService;
        this.whatsAppService = whatsAppService;
    }

    public void processWebhook(String payload) {

        try {

            JsonNode root =
                    objectMapper.readTree(payload);

            JsonNode entries =
                    root.path("entry");

            if (!entries.isArray()) {
                return;
            }

            for (JsonNode entry : entries) {

                JsonNode changes =
                        entry.path("changes");

                if (!changes.isArray()) {
                    continue;
                }

                for (JsonNode change : changes) {

                    JsonNode value =
                            change.path("value");

                    JsonNode messages =
                            value.path("messages");

                    if (!messages.isArray()) {
                        continue;
                    }

                    for (JsonNode message : messages) {

                        processMessage(message);
                    }
                }
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to process WhatsApp webhook",
                    e
            );
        }
    }

    private void processMessage(JsonNode message) {

        String from =
                message.path("from").asText(null);

        String type =
                message.path("type").asText(null);

        if (from == null) {
            return;
        }

        if (!"text".equals(type)) {
            return;
        }

        String text =
                message
                        .path("text")
                        .path("body")
                        .asText("")
                        .trim();

        System.out.println(
                "Incoming WhatsApp message from "
                        + from
                        + ": "
                        + text
        );

        String response;

        switch (text.toLowerCase()) {

            case "hi":
            case "hello":
            case "menu":

                response =
                        loyaltyService
                                .getCustomerMenu(from);

                break;

            case "1":

                response =
                        loyaltyService
                                .getPoints(from);

                break;

            default:

                response = """
                        Sorry, I didn't understand that.

                        Please send:

                        1️⃣ My Points
                        2️⃣ Rewards
                        3️⃣ Offers
                        4️⃣ Membership
                        """;
        }

        whatsAppService.sendTextMessage(
                from,
                response
        );
    }
}