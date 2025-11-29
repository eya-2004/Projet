package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public String authenticate(@RequestBody User user) {
        return userService.authenticate(user.getUsername(), user.getPd());
    
    }
    @PostMapping("/ajout")
    public String adduser(@RequestBody User user) {
    	return userService.adduser(user.getUsername(),user.getPd());
    }
}
