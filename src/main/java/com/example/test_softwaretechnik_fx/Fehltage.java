package com.example.test_softwaretechnik_fx;

import java.time.LocalDate;

public class Fehltage {
    protected LocalDate von;
    protected LocalDate bis;
    protected String grund;

    public Fehltage(LocalDate von, LocalDate bis, String grund) {
        if(von == null || bis == null){
            throw new IllegalArgumentException("Start und Enddatum dürfen nicht leer sein");
        }
        if(bis.isBefore(von)){
            throw new IllegalArgumentException("Das Enddatum darf nicht vor dem Startdatum sein");
        }
        this.von = von;
        this.bis = bis;
        this.grund = grund;
    }

    public LocalDate getVon() {
        return von;
    }
    public void setVon(LocalDate von) {
        this.von = von;
    }
    public LocalDate getBis() {
        return bis;
    }
    public void setBis(LocalDate bis) {
        this.bis = bis;
    }
}
