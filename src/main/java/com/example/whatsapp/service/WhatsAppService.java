package com.example.whatsapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.HashMap;
import java.util.Map;

@Service
public class WhatsAppService {

    private final RestClient restClient;

    public WhatsAppService(RestClient restClient) {
        this.restClient = restClient;
    }
    @Value("${whatsapp.api.url}")
    private String apiUrl;

    @Value("${whatsapp.phone-number-id}")
    private String phoneNumberId;

    @Value("${whatsapp.access-token}")
    private String accessToken;


    public String sendTextMessage(String phoneNumber, String message) {

        String url = apiUrl
                + "/"
                + phoneNumberId
                + "/messages";

        Map<String, Object> text = new HashMap<>();

        text.put("body", message);

        Map<String, Object> body = new HashMap<>();

        body.put("messaging_product", "whatsapp");
        body.put("recipient_type", "individual");
        body.put("to", phoneNumber);
        body.put("type", "text");
        body.put("text", text);

        return restClient
                .post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .header(
                        "Authorization",
                        "Bearer " + accessToken
                )
                .body(body)
                .retrieve()
                .body(String.class);
    }
}