package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/api/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send-callers")
    public ResponseEntity<?> sendCallersEmail(@RequestBody EmailRequest request) {
        try {
            emailService.sendCallersEmail(request);
            return ResponseEntity.ok().body("{\"success\": true, \"message\": \"Email envoyé avec succès\"}");
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body("{\"success\": false, \"message\": \"Erreur lors de l'envoi de l'email: " + e.getMessage() + "\"}");
        }
    }
}