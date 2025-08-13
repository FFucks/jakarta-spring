package com.ffucks.services;

import com.ffucks.interfaces.BusinessService;
import com.ffucks.interfaces.MyService;

@MyService
public class MyServiceImpl implements BusinessService {

    @Override
    public String go(String input) {
        return "[@MyService -> @Service] " + input + " !!!";
    }
}
