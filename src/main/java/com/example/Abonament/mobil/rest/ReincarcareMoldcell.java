package com.example.Abonament.mobil.rest;

import com.example.Abonament.mobil.Moldcell;
import com.example.Abonament.mobil.ReincarcareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.handler.BeanNameUrlHandlerMapping;

@RestController
public class ReincarcareMoldcell {

    private ReincarcareService myReincarcareService;

    @Autowired
    public ReincarcareMoldcell(@Qualifier("moldcell") ReincarcareService theReincarcareService) {
        myReincarcareService = theReincarcareService;

    }

    @GetMapping("/moldcell")
    public String reincarca() {
        return myReincarcareService.reincarca("078569312", 50);
    }

}
