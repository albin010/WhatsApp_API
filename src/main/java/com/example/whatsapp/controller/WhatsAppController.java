package com.example.whatsapp.controller;

import com.example.whatsapp.dto.SendMessageRequest;
import com.example.whatsapp.service.WhatsAppService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/whatsapp")
public class WhatsAppController {

    private final WhatsAppService whatsAppService;

    public WhatsAppController(
            WhatsAppService whatsAppService) {

        this.whatsAppService = whatsAppService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(
            @Valid @RequestBody SendMessageRequest request) {

        String response =
                whatsAppService.sendTextMessage(
                        request.getPhoneNumber(),
                        request.getMessage()
                );

        return ResponseEntity.ok(response);
    }
}