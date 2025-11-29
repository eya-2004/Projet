package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendCallersEmail(EmailRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("noreply@example.com");
        message.setTo(request.getTo());
        message.setSubject(request.getSubject());
        
        // Création du contenu de l'email
        StringBuilder content = new StringBuilder();
        content.append("Bonjour,\n\n");
        content.append("Veuillez trouver ci-dessous la liste des appelants pour le client ")
              .append(request.getClientName())
              .append(":\n\n");
        
        // Ajout des informations des appelants
        content.append("Numéro Appelant | Numéro Appelé | Date | Durée (s) | Type\n");
        content.append("------------------------------------------------------------\n");
        
        for (EmailRequest.CallerInfo caller : request.getCallersList()) {
            content.append(String.format("%-15s | %-15s | %-20s | %-10s | %s%n",
                    caller.getNumeroAppelant(),
                    caller.getNumeroAppelee(),
                    caller.getDateAppel(),
                    caller.getDuree(),
                    caller.getTypeAppel() != null ? caller.getTypeAppel() : "Inconnu"));
        }
        
        content.append("\nCordialement,\n");
        content.append("L'équipe de support");
        
        message.setText(content.toString());
        
        // Envoi de l'email
        mailSender.send(message);
    }
}