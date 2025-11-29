package com.example.demo;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import org.hibernate.annotations.CreationTimestamp;
import com.fasterxml.jackson.annotation.JsonManagedReference;
@Entity
@Table(name = "contract")
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contrat")
    private Long id_contrat;
    
    @Column(unique=true, nullable = false)
    private String numContrat;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation;
    @Column(name = "idnum")
    private Long idnum;

    private String statut;
    
    @ManyToOne
    @JoinColumn(name="id_client")
    private Client client;
    @ManyToOne
    @JoinColumn(name = "id_offre")
    private Offre offre;
    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ContratService> contratServices = new ArrayList<>();
    @Transient 
    private List<Long>idservices=new ArrayList<>();
    public Contract() {
    }
    
    public Contract(String numContrat, Date dateCreation, String statut, Client client,Offre offre) {
        this.numContrat = numContrat;
        this.dateCreation = dateCreation;
        this.statut = statut;
        this.client = client;
        this.offre=offre;
    }
    
    public Long getId_contrat() {
        return id_contrat;
    }
    
    public void setId_contrat(Long id_contrat) {
        this.id_contrat = id_contrat;
    }
    
    public String getNumContrat() {
        return numContrat;
    }
    
    public void setNumContrat(String numContrat) {
        this.numContrat = numContrat;
    }
    
    public Date getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    public List<Long> getIdServices() {
    	return idservices;
    }
    public void setIdServices(List<Long>idservices) {
    	this.idservices=idservices;
    }
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }
    public Offre getOffre() {
    	return offre;
    }
     public void setOffre(Offre offre) {
    	 this.offre=offre;
     }
     public Long getIdnum() {
    	    return idnum;
    	}

    	public void setIdnum(Long idnum) {
    	    this.idnum = idnum;
    	}

    public List<ContratService> getContratServices() {
        return contratServices;
    }
    
    public void setContratServices(List<ContratService> contratServices) {
        this.contratServices = contratServices;
    }
}