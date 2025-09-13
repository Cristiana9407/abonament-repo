package com.example.Abonament.mobil;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class OrangeReincarcare implements ReincarcareService{


    @Override
    public String reincarca(String numar, int suma) {
        return "Orange: reincarcat 50 MDL la 060028963.";
    }
}
