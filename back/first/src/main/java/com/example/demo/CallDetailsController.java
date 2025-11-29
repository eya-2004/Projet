package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/calls")
public class CallDetailsController {

    @Autowired
    private CallDetailsService service;

    // 🔍 Rechercher par numéro appelant
    @GetMapping("/appelant/{numero}")
    public ResponseEntity<?> getByNumeroAppelant(@PathVariable String numero) {
        try {
            List<CallDetails> calls = service.getByNumeroAppelant(numero);
            if (calls == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\": \"Aucun appel trouvé pour ce numéro\"}");
            }
            return ResponseEntity.ok(calls);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/appele/{numero}")
    public List<CallDetails> getByNumeroAppelee(@PathVariable String numero) {
        return service.getByNumeroAppelee(numero);
    }
    @GetMapping("/contract/{contractId}")
    public List<CallDetails> getCallsByContract(@PathVariable Long contractId) {
        return service.getCallsByContractId(contractId);
    }
    
    @GetMapping("/client/{clientId}")
    public List<CallDetails> getCallsByClient(@PathVariable Long clientId) {
        return service.getCallsByClientId(clientId);
    }

    // 📋 Voir tous les appels
    @GetMapping("/all")
    public List<CallDetails> getAllCalls() {
        return service.getAll();
    }
}
