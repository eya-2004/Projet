package com.example.demo;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Services {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id_service;
	@Column(nullable = false, unique = true)
	private String code_service;
	@Column(nullable = false, unique = true)
	private String nom;
	private String categorie;
	@ManyToOne
	@JoinColumn(name = "id_offre")
	private Offre offre;
	
public Services() {
		
	}
	public Services(String code_service,String nom,String categorie, Offre offre) {
		this.code_service=code_service;
		this.nom=nom;
		this.categorie=categorie;
		this.offre=offre;
	}
	
	public Long getId_service() {
		return id_service;
	}
	
	public String getCode_Service() {
		return code_service;
	}
	public String getNom() {
		return nom;
	}
	public String getCategorie() {
		return categorie;
	}
    public Offre getOffre() { 
    	return offre;
    	}
    public void setOffre(Offre offre) {
    	this.offre = offre; 
    }
    
public void setId_service(Long id_service) {
		this.id_service=id_service;
	}
	public void setCode_Service(String code_service) {
		this.code_service=code_service;
	}
	public void setNom(String nom) {
		this.nom=nom;
	}
	public void setCategorie(String categorie) {
		this.categorie=categorie;
	}



}
