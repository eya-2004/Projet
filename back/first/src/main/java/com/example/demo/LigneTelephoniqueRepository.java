package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface LigneTelephoniqueRepository extends JpaRepository<LigneTelephonique, Long> {
    
    List<LigneTelephonique> findAll();
   
    @Query("SELECT l FROM LigneTelephonique l WHERE l.idnum = :idnum")
    LigneTelephonique findLigne(@Param("idnum") Long idnum);
    @Query("SELECT l.numtel FROM LigneTelephonique l WHERE l.idnum = :idnum")
    Long findNumero(@Param("idnum") Long idnum);
    // Méthode pour trouver les lignes avec un statut spécifique
    List<LigneTelephonique> findByStatut(String statut);
    @Query("SELECT l.numtel FROM LigneTelephonique l WHERE l.numtel = :numTel")
    Long findNum(@Param("numTel")Long numtel);
    // Méthode pour trouver les lignes qui ne sont pas assignées
    @Query("SELECT l FROM LigneTelephonique l WHERE TRIM(LOWER(l.statut)) = TRIM(LOWER(:statut))")
    List<LigneTelephonique> findByStatutFlexible(@Param("statut") String statut);


}