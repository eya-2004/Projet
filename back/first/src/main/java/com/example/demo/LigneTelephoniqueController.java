package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/lignes")
public class LigneTelephoniqueController {
    
    @Autowired
    private LigneTelephoniqueService service;
    
    @GetMapping("/assignees")
    public List<LigneTelephonique> getLignesAssignees() {
        return service.getLignesAssignees();
    }
    
    @GetMapping("/non-assignees")
    public List<LigneTelephonique> getLignesNonAssignees() {
        return service.getLignesNonAssignees();
    }
    
    @GetMapping("/toutes")
    public List<LigneTelephonique> getAllLignes() {
        return service.getAllLignes();
    }
    @GetMapping("/numero/{idnum}")
    public LigneTelephonique  getLigneById(@PathVariable Long idnum) {
        return service.getLigneById(idnum);
    }
    @GetMapping("/numtel/{numtel}")
    public Long getNumero(@PathVariable Long numtel) {
        return service.getNumero(numtel);
    }
    @PostMapping("/create")
    public LigneTelephonique createLigne(@RequestBody LigneTelephonique ligne) {
        return service.save(ligne);
    }
}