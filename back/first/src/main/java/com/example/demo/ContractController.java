package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/contrat")
public class ContractController {
    @Autowired
    private ContractService contractService;
    @PostMapping("/create")
    public Contract  createContract(@RequestBody Contract contract) {
    	return  contractService.save(contract);
    }
    
    
  
    @GetMapping("/list")
    public List<Contract> getAllContracts() {
        return contractService.getAllContract();
    }
 
    @GetMapping("/by_id/{id_contrat}")
    public Contract getContractById(@PathVariable Long id_contrat) {
    	return contractService.getContractById(id_contrat);
    }
    @DeleteMapping("/delete/{id_contrat}")
    public ResponseEntity<String> deleteContract(@PathVariable Long id_contrat) { // Type changé de long à Long
        contractService.deleteContract(id_contrat);
        return ResponseEntity.noContent().build();
    }
    // Méthode pour récupérer les contrats par offre
    @GetMapping("/by-offre/{id_offre}")
    public List<Contract> getContractsByOffre(@PathVariable Long id_offre) {
        return contractService.getContractsByOffre(id_offre);
    }
   
    @GetMapping("/{numContrat}")
    public Contract getContractByNum(@PathVariable String numContrat) {
        return contractService.getContractByNum(numContrat);
    }
    
    @GetMapping("/by-statut/{statut}")
    public List<Contract> getContractsByStatut(@PathVariable String statut) {
        return contractService.getContractsByStatut(statut);
    }
    
    @GetMapping("/by-client/{id_client}")
    public List<Contract> getContractByClient(@PathVariable Long id_client) { // Type changé de long à Long
        return contractService.getContractByClient(id_client);
    }
    
    @GetMapping("/liste-contrats")
    public ResponseEntity<List<Map<String, String>>> getListeContrats() {
        return ResponseEntity.ok(contractService.getContractDirectory());
    }
  
    
}