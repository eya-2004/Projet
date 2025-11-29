package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;
@Service
public class OffreService {
	@Autowired
	private  OffreRepository offreRepository;

	public Offre saveOffre(Offre offre) {
		return offreRepository.save(offre);
	}
	
	public List<Offre> getAllOffre(){
		List<Offre> offresListe=offreRepository.findAll();
		System.out.println("liste:::"+offresListe);
		return offresListe;
	}
	public Offre getOffreById(Long id_offre) {
		//optional pour eviter les erreurs elle retourne un objet si lid existe sinon il retourne null 
		Optional<Offre> offre  = offreRepository.findById(id_offre);
		return offre.orElse(null);
	}
	public List<Offre> getOffreByCode(String code) {
		return offreRepository.findByCode(code);
	}

    public List<Offre> getOffreByType(String type) {
        return offreRepository.findByType(type);
    }


}
