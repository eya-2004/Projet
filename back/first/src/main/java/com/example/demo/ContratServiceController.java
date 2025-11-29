package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contrat-service")
public class ContratServiceController {
    @Autowired
    private ContratServiceService service;
    public Contract save(Contract contract ) {
    	return service.save(contract);
    }

}