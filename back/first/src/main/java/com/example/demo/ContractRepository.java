package com.example.demo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Map;

public interface ContractRepository extends JpaRepository<Contract, Long> {
    List<Contract> findAll();
    List<Contract> findByStatut(String statut);
    Contract findByNumContrat(String numContrat);
    @Query("SELECT c FROM Contract c WHERE c.client.id_client = :clientId")
    List<Contract> findByClientId(Long clientId);

    @Query("SELECT c FROM Contract c WHERE c.client.id_client = :idclient")
    List<Contract> getContractByClienId(@Param("idclient") Long id_client);

    @Query("SELECT new map(c.numContrat as numContrat, c.statut as statut, c.client.numclient as numClient) FROM Contract c")
    List<Map<String, String>> getContractDirectory();
    @Query("SELECT c FROM Contract c WHERE c.id_contrat = :idcontrat ")
    Contract findContractById(@Param("idcontrat") Long id_contrat);
    
    @Query("SELECT c FROM Contract c WHERE c.offre.id_offre = :idoffre")
    List<Contract> findByIdOffre(@Param("idoffre")Long id_offre);
    

    /* @Query("SELECT c FROM Contract c WHERE c.client.numclient = :numclient")
    List<Contract> getContractByClientNum(@Param("numclient") String numclient);}*/

}