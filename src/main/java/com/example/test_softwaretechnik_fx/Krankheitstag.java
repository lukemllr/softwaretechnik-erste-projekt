package com.example.test_softwaretechnik_fx;

import java.time.LocalDate;

public class Krankheitstag extends Fehltage{

    public Krankheitstag(LocalDate von, LocalDate bis, String grund) {
        super(von, bis, grund);
    }

    public void meldeKrankheit(LocalDate von, LocalDate bis, String grund){
        System.out.println("Krankheit gemeldet von " + von + " bis " + bis + "wegen" + grund);
    }
}
