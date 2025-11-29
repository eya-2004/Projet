package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:3000")

@RequestMapping("/service")
public class ServicesController {
	@Autowired
	public ServicesService servicesService;

	@GetMapping("/list")
	public List<Services> getAllServices() {
		System.out.println("get service in:");
		List<Services> list= servicesService.getAllServices();
		System.out.println("get service out :"+list);
		return list;
	}
  
    @GetMapping("/by_id/{id_service}")
    public ResponseEntity<Services> getServiceById(@PathVariable Long id_service) {
        Services services = servicesService.getServiceById(id_service);
        if (services != null) {
            return ResponseEntity.ok(services);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/by-nom/{nom}")
    public Services getServiceByNom(@PathVariable String nom) {
        return servicesService.getServiceByNom(nom);
    }
   @GetMapping("/byoffre/{id_offre}")
    public List<Services> getServiceByOffre(@PathVariable Long id_offre){
		return servicesService.findServiceByOffre(id_offre);
	}


	    
	  
	
	
	

}
