package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/clients")
public class ClientController {
 
    @Autowired
    private ClientService clientService;

    @PostMapping("/create")
    public Client createClient(@RequestBody Client client) {
        return clientService.saveClient(client);
    }
    @DeleteMapping("/delete/{id_client}")
    public ResponseEntity<Map<String, String>> deleteClient(@PathVariable Long id_client) {
        try {
            clientService.deleteClient(id_client);
            return ResponseEntity.ok(Map.of("message", "Client supprimé avec succès"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Erreur lors de la suppression: " + e.getMessage()));
        }
    }
    @GetMapping("/search")
    public List<Client> searchClients(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String prenom,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String numclient 
    ) {
        return clientService.searchClients(nom, prenom, region, numclient);
    }    // Ajout de cet endpoint pour récupérer tous les clients
    @GetMapping("/list")
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }
    @GetMapping("/by-num/{numclient}")
    	public ResponseEntity<Client> getNumclient(@PathVariable String numclient) {
    	return  clientService.getNumclient( numclient);
    }
    
}

