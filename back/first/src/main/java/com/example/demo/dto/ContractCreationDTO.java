package com.example.demo.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ContractCreationDTO {
    @JsonProperty("numContrat")
    private String numContrat;
    
    @JsonProperty("statut")
    private String statut;
    
    @JsonProperty("numclient")
    private String numclient;
    
    @JsonProperty("offresWithServices")
    private List<OffreWithServices> offresWithServices;
    
    // Getters et Setters
    public String getNumContrat() {
        return numContrat;
    }
    
    public void setNumContrat(String numContrat) {
        this.numContrat = numContrat;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public String getNumclient() {
        return numclient;
    }
    
    public void setNumclient(String numclient) {
        this.numclient = numclient;
    }
    
    public List<OffreWithServices> getOffresWithServices() {
        return offresWithServices;
    }
    
    public void setOffresWithServices(List<OffreWithServices> offresWithServices) {
        this.offresWithServices = offresWithServices;
    }
    
    // Classe interne
    public static class OffreWithServices {
        @JsonProperty("offreId")
        private Long offreId;
        
        @JsonProperty("serviceIds")
        private List<Long> serviceIds;
        
        // Constructeurs
        public OffreWithServices() {}
        
        public OffreWithServices(Long offreId, List<Long> serviceIds) {
            this.offreId = offreId;
            this.serviceIds = serviceIds;
        }																																			
        
        // Getters et Setters
        public Long getOffreId() {
            return offreId;
        }
        
        public void setOffreId(Long offreId) {
            this.offreId = offreId;
        }
        
        public List<Long> getServiceIds() {
            return serviceIds;
        }
        
        public void setServiceIds(List<Long> serviceIds) {
            this.serviceIds = serviceIds;
        }
    }
}