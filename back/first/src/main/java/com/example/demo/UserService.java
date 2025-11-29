package com.example.demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public String authenticate(String username, String pd) {
        User user = userRepository.findUserByname(username);
        if (user == null) {
            return "Utilisateur introuvable";
        } else if (! user.getPd().equals(pd)) {
            return "Mot de passe incorrect";
        } else {
            return "Connexion réussie";
        }
    }
    public String adduser( String n,String p) {
   
    		userRepository.save (new User(n,p));
    		return "utilisateur enregistré!";
    	}
    	
    
}
