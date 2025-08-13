package com.ffucks.services;

import com.ffucks.interfaces.BusinessService;
import com.ffucks.interfaces.MyNamed;

@MyNamed
public class MyNameImpl implements BusinessService {

    @Override
    public String go(String input) {
        return "[@MyNamed -> @Named] " + input + " ???";
    }
}
