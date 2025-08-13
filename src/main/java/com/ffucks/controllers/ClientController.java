package com.ffucks.controllers;

import com.ffucks.model.ClientModel;
import com.ffucks.services.ClientService;
import com.ffucks.services.ClientServiceSpring;
import jakarta.inject.Inject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController {

    @Inject
    ClientService clientService;

    //Works with inject and autowired
    @Autowired
    ClientServiceSpring clientServiceSpring;

    @GetMapping("/client")
    public ClientModel getClient() {
        //return clientService.getClientString();
        return clientServiceSpring.getClientString();
    }
}
