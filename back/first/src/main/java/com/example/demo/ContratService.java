package com.example.demo;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "contrat_service")
public class ContratService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contrat_service")
    private Long idContratService;
     
    
    
    @Column(name = "id_service")
    private Long idservice;
    
    @ManyToOne
    @JoinColumn(name = "id_contrat")
    @JsonBackReference
// ou "id_contrat" si c’est le nom exact dans la BDD
    private Contract contract;

    
    // Constructeurs
    public ContratService() {}
    
    public ContratService(Contract contract, Long idservice) {
        this.contract = contract;
        this.idservice = idservice;
    }
    
    // Getters et Setters
    public Long getIdContratService() { return idContratService; }
    public void setIdContratService(Long idContratService) { this.idContratService = idContratService; }
    
    public Contract getContract() { return contract; }
    public void setContract(Contract contract) { this.contract = contract; }
    
    public Long getService() { return idservice; }
    public void setService(Long idservice) { this.idservice = idservice; }
    

}