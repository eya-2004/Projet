package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LigneTelephoniqueService {
    
    @Autowired
    private LigneTelephoniqueRepository repository;
    
    public List<LigneTelephonique> getLignesAssignees() {
        // Supposons que "ASSIGNEE" est le statut pour les lignes assignées
        return repository.findByStatut("assigné");
    }
    
    public List<LigneTelephonique> getLignesNonAssignees() {
        List<LigneTelephonique> result = repository.findByStatut("non assigné");
        System.out.println("Résultat lignes non assignées : " + result.size());
        result.forEach(l -> System.out.println(l.getIdNum() + " - " + l.getNumTel() + " - " + l.getStatut()));
        return result;
    }

    
    public List<LigneTelephonique> getAllLignes() {
        return repository.findAll();
    }
    public  Long getNumero(Long numtel) {
    	return repository.findNum(numtel);
    }
    
    public LigneTelephonique save(LigneTelephonique ligne) {
        return repository.save(ligne);
    }
    public LigneTelephonique getLigneById(Long idnum) {
    	return repository.findLigne(idnum);
    }
}