package com.example.advance_injection_demo.controller;

import com.example.advance_injection_demo.service.SingleServiceWithLookup;
import com.example.advance_injection_demo.service.SingletonService;
import com.example.advance_injection_demo.service.SingletonServiceWithObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @Autowired
    private SingleServiceWithLookup singletonService;

    @GetMapping("/lookup-test")
    public String test(){
        singletonService.serve();
        singletonService.serve();
        singletonService.serve();
        return "Check consl";
    }


}
