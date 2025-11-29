package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;


@Service
public class ContractService {
    @Autowired
    private ContractRepository contractRepository; 
    
    @Autowired
    private ContratServicesRepository repository;
    
    @Autowired
    private ServicesRepository servicesRepository;
    @Autowired
    private ClientRepository clientRepository;
   
    @Autowired
    private LigneTelephoniqueRepository ligneTelephoniqueRepository;
    public Contract save(Contract contract) {
        System.out.println("Début de la sauvegarde du contrat");
        try {
            // 1. Vérifier client
            String numClient = contract.getClient().getNumclient();
            Client client = clientRepository.findByNumclient(numClient);
            if (client == null) {
                throw new RuntimeException("Client avec le numéro " + numClient + " introuvable");
            }
            contract.setClient(client);

            // 2. Vérifier ligne téléphonique
            if (contract.getIdnum() == null) {
                throw new RuntimeException("idnum (ligne téléphonique) est obligatoire");
            }
            LigneTelephonique ligne = ligneTelephoniqueRepository.findById(contract.getIdnum())
                    .orElseThrow(() -> new RuntimeException("Ligne téléphonique avec idnum " + contract.getIdnum() + " introuvable"));

            if (!"non assigné".equalsIgnoreCase(ligne.getStatut())) {
                throw new RuntimeException("La ligne " + ligne.getNumTel() + " est déjà assignée");
            }

            // 3. Sauvegarder le contrat
            Contract savedContract = contractRepository.save(contract);

            // 4. Associer services
            if (contract.getIdServices() != null && contract.getOffre() != null) {
                Long idOffre = contract.getOffre().getId_offre();
                List<Services> servicesOffre = servicesRepository.findByOffreId(idOffre);

                List<Long> servicesAutorises = servicesOffre.stream()
                        .map(Services::getId_service)
                        .toList();

                for (Long idService : contract.getIdServices()) {
                    if (servicesAutorises.contains(idService)) {
                        ContratService cs = new ContratService(savedContract, idService);
                        repository.save(cs);
                    } else {
                        throw new IllegalArgumentException("Service " + idService + " n'est pas associé à l'offre " + idOffre);
                    }
                }
            }

            // 5. Marquer la ligne comme assignée
            ligne.setStatut("assigné");
            ligneTelephoniqueRepository.save(ligne);

            return savedContract;
        } catch (Exception e) {
            System.err.println("Erreur lors de la sauvegarde du contrat: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public Contract getContractById(Long id_contract) {
    	return contractRepository.findContractById(id_contract);
    }
    public List<Contract> getAllContract() {
        return contractRepository.findAll();
    }
    // Méthode pour trouver les contrats par offre
    public List<Contract> getContractsByOffre(Long id_offre) {
        return contractRepository.findByIdOffre(id_offre);
    }
    
    public String deleteContract(Long id_contrat) {
        contractRepository.deleteById(id_contrat);
        return "contrat supprime avec succes";
    }
    
    public Contract getContractByNum(String numContrat) {
        return contractRepository.findByNumContrat(numContrat);
    }
    
    public List<Contract> getContractsByStatut(String statut) {
        return contractRepository.findByStatut(statut);
    }
    
    public List<Contract> getContractByClient(Long id_client) {
        return contractRepository.getContractByClienId(id_client);
    }
    
    public List<Map<String, String>> getContractDirectory() {
        return contractRepository.getContractDirectory();
    }
}