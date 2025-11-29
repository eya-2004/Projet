package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/offre")
public class OffreController {
    @Autowired
    public OffreService offreService;

    @GetMapping("/list")
    public List<Offre> getAllOffre() {
    	System.out.println("getoffre In::");
    	List<Offre> offres=offreService.getAllOffre();
    	System.out.println("getoffre out with::"+offres);

        return offres;

    }

    
    @GetMapping("by-id/{id_offre}")
    public ResponseEntity<Offre> getOffreById(@PathVariable Long id_offre) {
        Offre offre = offreService.getOffreById(id_offre);
        if (offre != null) {
            return ResponseEntity.ok(offre);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/by-code/{code}")
    public List<Offre> getOffreByCode(@PathVariable String code) {
        return offreService.getOffreByCode(code);
    }
    
    @GetMapping("/by-type/{type}")
    public List<Offre> getOffreByType(@PathVariable String type) {
        return offreService.getOffreByType(type);
    }
}