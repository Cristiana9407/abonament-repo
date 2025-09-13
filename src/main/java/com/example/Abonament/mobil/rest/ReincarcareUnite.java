package com.example.Abonament.mobil.rest;

import com.example.Abonament.mobil.ReincarcareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReincarcareUnite {

    private ReincarcareService myReincarcareService;

    @Autowired
    public ReincarcareUnite(@Qualifier("uniteReincarcare") ReincarcareService theReincarcareService) {
        myReincarcareService = theReincarcareService;

    }

    @GetMapping("/unite")
    public String reincarca() {
        return myReincarcareService.reincarca("067853200", 50);
    }
}
