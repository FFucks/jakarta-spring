package com.ffucks.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ffucks.model.ClientModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClientServiceSpring {

    @Autowired
    private ObjectMapper objectMapper;

    public ClientModel getClientString() {
        try {
            // Convert the object to a JSON string
            ClientModel model = objectMapper.readValue("{\"name\":\"Example\",\"value\":42}", ClientModel.class);
            return model;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
