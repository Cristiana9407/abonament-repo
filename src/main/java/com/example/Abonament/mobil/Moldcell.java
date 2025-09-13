package com.example.Abonament.mobil;

import org.springframework.stereotype.Component;

@Component
public class Moldcell implements ReincarcareService{

    @Override
    public String reincarca(String numar, int suma) {
        return "Moldcell: reincarcat 50 MDL la 078569312.";
    }
}
