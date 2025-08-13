package com.ffucks.services;

import com.ffucks.interfaces.BusinessService;
import org.springframework.stereotype.Service;

@Service
public class AnnotationService implements BusinessService {

    @Override
    public String go(String input) {
        // Simulate some business logic
        return "[@Service ] " + input.toUpperCase();
    }
}
