package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServicesService {
    @Autowired
    private ServicesRepository servicesRepository;
    
    public List<Services> getAllServices() {
    	List<Services> listservice=servicesRepository.findAll();
    	System.out.println("listt des service get"+listservice);
        return  listservice;
    }
    public List<Services> findServiceByOffre(Long id_offre) {
        return servicesRepository.findByOffreId(id_offre);
    }  
    
  
	public Services getServiceById(Long id_service) {
		//optional pour eviter les erreurs elle retourne un objet si lid existe sinon il retourne null 
		Optional<Services> services  = servicesRepository.findById(id_service);
		return services.orElse(null);
	}


    
    public Services getServiceByNom(String nom) {
        return servicesRepository.findByNom(nom);
    }

    
}
