package com.example.demo;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
@Entity

public class Client {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id_client;
	@Column(unique=true ,nullable=false)
	private String numclient;
	@Column(nullable=false)
	private String nom;
	private String prenom;
	private String adresse;
	private String mail;
	private String region;

public Client() {	
}
public Client(String numclient,String nom,String prenom,String adresse,String mail,String region) {
	this.numclient=numclient;
	this.nom=nom;
	this.prenom=prenom;
	this.adresse=adresse;
	this.mail=mail;
	this.region=region;
}
public long getId_client() {
	return id_client;
}
public String getNumclient() {
	return numclient;
}
public String getNom() {
	return nom;
}
public String getPrenom() {
	return prenom;
}
public String getAdresse() {
	return adresse;
}
public String getMail() {
	return mail;
}
public String getRegion() {
	return region;
}
public void setId_client(long id_client) {
	this.id_client= id_client;
}
public void setNumclient(String numclient) {
	this.numclient=numclient;
}
public void setNom(String nom) {
	this.nom=nom;
}
public void setPrenom(String prenom) {
	this.prenom=prenom;
}
public void setAdresse(String adresse) {
	this.adresse=adresse;
}
public void setMail(String mail) {
	this.mail=mail;
}
public void setRegion(String region) {
	this.region=region;
}

}