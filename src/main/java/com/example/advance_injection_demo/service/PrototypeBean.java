package com.example.advance_injection_demo.service;


import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeBean {

    public void print(){
        System.out.println("New Prototype Instance" + this);
    }

}
