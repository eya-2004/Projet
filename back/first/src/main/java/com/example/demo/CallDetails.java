package com.example.demo;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "call_detail")
public class CallDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String numeroAppelant;

    @Column(nullable = false)
    private String numeroAppelee;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date dateAppel;

    @Column(nullable = false)
    private int duree;

    private String typeAppel;

    // Juste un ID simple (pas une relation)
    @Column(name = "idnum")
    private Long idnum;

    // --- Getters & Setters ---

    public Long getId() {
        return id;
    }

    public String getNumeroAppelant() {
        return numeroAppelant;
    }

    public void setNumeroAppelant(String numeroAppelant) {
        this.numeroAppelant = numeroAppelant;
    }

    public String getNumeroAppelee() {
        return numeroAppelee;
    }

    public void setNumeroAppelee(String numeroAppelee) {
        this.numeroAppelee = numeroAppelee;
    }

    public Date getDateAppel() {
        return dateAppel;
    }

    public void setDateAppel(Date dateAppel) {
        this.dateAppel = dateAppel;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public String getTypeAppel() {
        return typeAppel;
    }

    public void setTypeAppel(String typeAppel) {
        this.typeAppel = typeAppel;
    }

    public Long getIdnum() {
        return idnum;
    }

    public void setIdnum(Long idnum) {
        this.idnum = idnum;
    }
}
