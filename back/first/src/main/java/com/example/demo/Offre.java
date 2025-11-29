package com.example.demo;
import jakarta.persistence.*;


@Entity
public class Offre {
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id_offre;
    
    @Column(nullable = false, unique = true)
    private String code;
    
    @Column(nullable = false, unique = true)
    private String type;
    
    private double prix;
   
    public Offre() {
    }
    
    public Offre(String code, String type, double prix) {
        this.code = code;
        this.type = type;
        this.prix = prix;
    }
    
    // Getters et Setters
    public Long getId_offre() {
        return id_offre;
    }
    
    public void setId_offre(Long id_offre) {
        this.id_offre = id_offre;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public double getPrix() {
        return prix;
    }
    
    public void setPrix(double prix) {
        this.prix = prix;
    }
    

}