package com.example.advance_injection_demo.service;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component
public class SingleServiceWithLookup {

    public void serve(){
        PrototypeBean bean = getProxy();
        bean.print();
    }

    @Lookup
    public PrototypeBean getProxy(){
        return null; // Spring overrides this method internally
    }
}
