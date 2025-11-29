package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    @Query("SELECT c FROM Client c WHERE " +
           "(coalesce(:nom, '') = '' OR LOWER(c.nom) LIKE LOWER(CONCAT('%', :nom, '%'))) AND " +
           "(coalesce(:prenom, '') = '' OR LOWER(c.prenom) LIKE LOWER(CONCAT('%', :prenom, '%'))) AND " +
           "(coalesce(:region, '') = '' OR LOWER(c.region) LIKE LOWER(CONCAT('%', :region, '%'))) AND " +
           "(coalesce(:numclient, '') = '' OR c.numclient LIKE CONCAT('%', :numclient, '%'))")
    List<Client> searchClients(
        @Param("nom") String nom,
        @Param("prenom") String prenom,
        @Param("region") String region,
        @Param("numclient") String numclient  // Correction ici : changé de :numc à :numclient
    );
   Client findByNumclient(String numclient);
}