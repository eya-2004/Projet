package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CallDetailsService {

    @Autowired
    private CallDetailsRepository repository;
    @Autowired
    private ContractRepository contractRepository;

    public List<CallDetails> getByNumeroAppelant(String numero) {
    	if (numero == null || numero.trim().isEmpty()) {
    	            throw new IllegalArgumentException("Le numéro d'appelant ne peut pas être vide");
    	        }
    	        return repository.findByNumeroAppelant(numero);
    }
    

    public List<CallDetails> getByNumeroAppelee(String numero) {
        return repository.findByNumeroAppelee(numero);
    }
    public List<CallDetails> getCallsByContractId(Long id_contrat) {
        // D'abord récupérer le contrat pour obtenir l'idnum
        Contract contract = contractRepository.findById(id_contrat).orElse(null);
        if (contract != null && contract.getIdnum() != null) {
            return repository.findByIdnum(contract.getIdnum());
        }
        return List.of(); // Retourner une liste vide si pas de contrat ou pas d'idnum
    }
    
    // Méthode pour récupérer les appels par ID de client
    public List<CallDetails> getCallsByClientId(Long clientId) {
        return repository.findByClientId(clientId);
    }
    
   
    public List<CallDetails> getAll() {
        return repository.findAll();
    }
}
