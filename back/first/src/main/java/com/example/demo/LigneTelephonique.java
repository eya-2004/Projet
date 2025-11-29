package com.example.demo;
import jakarta.persistence.*;
@Entity
public class LigneTelephonique {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long idnum;
	@Column(unique=true)
    private Long numtel;
    private String statut;
    
    public LigneTelephonique() {
    	
    } 
    public LigneTelephonique(Long idnum,Long numtel,String statut) {
    	this.idnum=idnum;
    	this.numtel=numtel;
    	this.statut=statut;
    	
    	
    }
    public  Long getIdNum() {
    	return idnum;
    }
    public void setIdNum(Long idnum) {
    	this.idnum=idnum;
    }
    public Long getNumTel() {
    	return numtel;
    }
	public void setNumTel(Long numtel) {
		this.numtel= numtel;
	}
	  public String getStatut() {
	        return statut;
	    }
	    
	    public void setStatut(String statut) {
	        this.statut = statut;
	    }
	    


}
