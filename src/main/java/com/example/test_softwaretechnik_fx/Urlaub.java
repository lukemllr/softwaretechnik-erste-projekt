package com.example.test_softwaretechnik_fx;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Urlaub extends Fehltage {
    private final int anzahlTage;

    public Urlaub(LocalDate von, LocalDate bis, String grund, boolean arztbescheinigung) {
        super(von, bis, grund);
        this.anzahlTage = (int) ChronoUnit.DAYS.between(von, bis) + 1;
    }

    public int getAnzahlTage() {
        return anzahlTage;
    }


    public boolean pruefeResturlaub(int rest) {
        if(rest < 0){
            throw new IllegalArgumentException("Resturlaub darf nicht negativ sein");
        }
        return anzahlTage <= rest;
    }

    @Override
    public String toString() {
        return "Urlaub von " + super.getVon() + " bis " + super.getBis() +
                " (" + anzahlTage + " Tage)";
    }

}
