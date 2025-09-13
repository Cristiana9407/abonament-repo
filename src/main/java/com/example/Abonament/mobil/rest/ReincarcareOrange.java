package com.example.Abonament.mobil.rest;

import com.example.Abonament.mobil.ReincarcareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.handler.BeanNameUrlHandlerMapping;

@RestController
public class ReincarcareOrange {

    private ReincarcareService myReincarcareService;

    @Autowired
    public ReincarcareOrange(ReincarcareService theReincarcareService) {
        myReincarcareService = theReincarcareService;

    }

    @GetMapping("/orange")
    public String reincarca() {
        return myReincarcareService.reincarca("060028963", 50);
    }

}
