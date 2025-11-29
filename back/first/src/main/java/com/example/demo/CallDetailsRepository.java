package com.example.demo;

import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CallDetailsRepository extends JpaRepository<CallDetails, Long> {
	@Query("SELECT c FROM CallDetails c WHERE c.numeroAppelant = :numero")
    List<CallDetails> findByNumeroAppelant(@Param("numero") String numero);
    	    List<CallDetails> findByNumeroAppelee(String numeroAppelee); // Ajout de cette méthode
	    @Query("SELECT c FROM CallDetails c WHERE c.idnum = :idnum")
	    List<CallDetails> findByIdnum(@Param("idnum") Long idnum);
	    
	    // Méthode pour récupérer les appels par ID de client (via les contrats du client)
	    @Query("SELECT c FROM CallDetails c WHERE c.idnum IN " +
	           "(SELECT co.idnum FROM Contract co WHERE co.client.id_client = :clientId)")
	    List<CallDetails> findByClientId(@Param("clientId") Long clientId);
	}


