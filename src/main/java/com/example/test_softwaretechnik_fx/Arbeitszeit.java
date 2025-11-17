package com.example.test_softwaretechnik_fx;


import java.util.ArrayList;
import java.util.List;

public class Arbeitszeit {
    String datum;
    String startzeit;
    String endzeit;

    public Arbeitszeit(int stundenText) {
    }


    public Arbeitszeit uebermitteln() {
        return this;
    }

    private List<Arbeitszeit> arbeitszeiten = new ArrayList<>();
    private List<Mitarbeiter> mitarbeiteren = new ArrayList<>();


    public boolean addArbeitszeit(Arbeitszeit arbeitszeit) {
        arbeitszeiten.add(arbeitszeit);
        return true;
    }

    public List<Arbeitszeit> getArbeitszeit() {
        return arbeitszeiten;
    }



    





    public void aendern() {};

    public void aendern(String datum) {
        this.datum = datum;
    }

    public void aendern(String startzeit, String endzeit) {
        this.startzeit = startzeit;
        this.endzeit = endzeit;
    }

    public void aendern(String datum, String startzeit, String endzeit) {
        this.datum = datum;
        this.startzeit = startzeit;
        this.endzeit = endzeit;
    }
}