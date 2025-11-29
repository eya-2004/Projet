package com.example.demo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param ;

import java.util.List;
@Repository
public interface ServicesRepository extends JpaRepository<Services, Long> {
    Services findByNom(String nom);
    
    @Query("SELECT s FROM Services s WHERE s.offre.id_offre = :offreId")
    List<Services> findByOffreId(@Param("offreId")Long id_offre);
}

