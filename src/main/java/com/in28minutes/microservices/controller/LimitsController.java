package com.in28minutes.microservices.controller;

import com.in28minutes.microservices.beans.Limits;
import com.in28minutes.microservices.config.LimitsConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LimitsController {
    @Autowired
    private LimitsConfiguration limitsConfiguration;

    @GetMapping("/limits")
    public Limits getLimits(){
        return new Limits(limitsConfiguration.getMinimum(),limitsConfiguration.getMaximum());
       // return new Limits(1,1000);
    }
}
