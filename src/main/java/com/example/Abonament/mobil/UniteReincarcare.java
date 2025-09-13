package com.example.Abonament.mobil;

import org.springframework.stereotype.Component;

@Component
public class UniteReincarcare implements ReincarcareService{

    public UniteReincarcare() {
        System.out.println("Unite creat");
    }

    @Override
    public String reincarca(String numar, int suma) {
        return "Unite: reincarcat 50 MDL la 067853200.";
    }
}
