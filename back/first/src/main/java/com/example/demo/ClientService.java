package com.example.demo;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }
    @Transactional
    public void deleteClient(Long id_client) {
        if (!clientRepository.existsById(id_client)) {
            throw new RuntimeException("Client avec l'ID " + id_client + " n'existe pas");
        }
        clientRepository.deleteById(id_client);
    }


    public List<Client> searchClients(String nom, String prenom, String region, String numclient) {
        // Convertir les chaînes vides en null
        nom = (nom == null || nom.trim().isEmpty()) ? null : nom.trim();
        prenom = (prenom == null || prenom.trim().isEmpty()) ? null : prenom.trim();
        region = (region == null || region.trim().isEmpty()) ? null : region.trim();
        numclient = (numclient == null || numclient.trim().isEmpty()) ? null : numclient.trim();

        return clientRepository.searchClients(nom, prenom, region, numclient);
    }
    // Ajout de cette méthode
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
    public ResponseEntity<Client> getNumclient(String numclient) {
        Client client = clientRepository.findByNumclient(numclient);
        if (client == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(client);
    
    }
}



