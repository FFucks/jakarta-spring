package com.ffucks.services;

import com.ffucks.interfaces.BusinessService;
import jakarta.inject.Named;

@Named
public class AnnotationNamed implements BusinessService {

    @Override
    public String go(String input) {
        // Simulate some business logic
        return "[@Named] " + new StringBuilder(input).reverse();
    }
}
