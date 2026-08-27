package com.example.whatsapp.dto;

import com.fasterxml.jackson.databind.JsonNode;

public class WhatsAppWebhookRequest {

    private JsonNode payload;

    public WhatsAppWebhookRequest() {
    }

    public WhatsAppWebhookRequest(JsonNode payload) {
        this.payload = payload;
    }

    public JsonNode getPayload() {
        return payload;
    }

    public void setPayload(JsonNode payload) {
        this.payload = payload;
    }
}