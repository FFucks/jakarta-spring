package com.ffucks.interfaces;

import jakarta.inject.Named;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Named
public @interface MyNamed {

}
