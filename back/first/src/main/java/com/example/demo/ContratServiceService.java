package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContratServiceService {
    
    @Autowired
    private ContractRepository contractRepository;
    
    public Contract save(Contract contract) {
        Contract savedContract = contractRepository.save(contract);

     
        return savedContract;
    }
    // Récupérer tous les services d'un contrat

}