package com.example.test_softwaretechnik_fx;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class DateiManager {

    private static final String ORDNER = "daten";

    static {
        File ordner = new File(ORDNER);
        if (!ordner.exists()) {
            ordner.mkdirs();   // Ordner automatisch anlegen
        }
    }

    public static void leereDatei(String dateiname) {
        try (FileWriter writer = new FileWriter(ORDNER + "/" + dateiname)) {
            // Leere Datei = alle offenen Anfragen gelöscht
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    // -----------------------------------------------------------
    // GENERISCHE Hilfsmethode um Daten anzuhängen
    // -----------------------------------------------------------
    private static void schreibeInDatei(String dateiname, String text) {
        try (FileWriter writer = new FileWriter(ORDNER + "/" + dateiname, true)) {
            writer.write(text + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // -----------------------------------------------------------
    // GENERISCHE Hilfsmethode um Daten zu lesen
    // -----------------------------------------------------------
    private static List<String> leseAusDatei(String dateiname) {
        List<String> liste = new ArrayList<>();
        File file = new File(ORDNER + "/" + dateiname);

        if (!file.exists()) {
            return liste; // Datei noch leer → leere Liste zurück
        }

        try {
            return Files.readAllLines(Path.of(file.getPath()));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return liste;
    }

    // -----------------------------------------------------------
    // KRANKHEITS-DATEN
    // -----------------------------------------------------------
    public static void speichereKrankheitEinmalig(String mitarbeiterName, String datum) {

        List<String> liste = ladeKrankheiten(mitarbeiterName);

        // Prüfen, ob Datum schon existiert
        if (liste.contains(datum)) {
            return;
        }
        // Wenn nicht vorhanden → speichern
        speichereKrankheit(mitarbeiterName, datum);
    }

    public static void speichereKrankheit(String mitarbeiterName, String datum) {
        schreibeInDatei("krankheit_" + mitarbeiterName + ".txt", datum);
    }

    public static List<String> ladeKrankheiten(String mitarbeiterName) {
        return leseAusDatei("krankheit_" + mitarbeiterName + ".txt");
    }
// ==============================
// OFFENE Arbeitszeiten speichern
// ==============================
    public static void speichereArbeitszeitOffen(String mitarbeiter, String eintrag) {

        List<String> offene = ladeArbeitszeitenOffen(mitarbeiter);
        List<String> genehmigte = ladeArbeitszeitenGenehmigt(mitarbeiter);

        // Prüfen: Arbeitszeit bereits bei offenen oder genehmigten Einträgen vorhanden?
        if (offene.contains(eintrag) || genehmigte.contains(eintrag)) {
            return;
        }

        schreibeInDatei("arbeitszeit_offen_" + mitarbeiter + ".txt", eintrag);
    }


    public static List<String> ladeArbeitszeitenOffen(String name) {
        return leseAusDatei("arbeitszeit_offen_" + name + ".txt");
    }

    // ==============================
// GENEHMIGTE Arbeitszeiten speichern
// ==============================
    public static void speichereArbeitszeitGenehmigt(String name, String eintrag) {
        schreibeInDatei("arbeitszeit_genehmigt_" + name + ".txt", eintrag);
    }

    public static List<String> ladeArbeitszeitenGenehmigt(String name) {
        return leseAusDatei("arbeitszeit_genehmigt_" + name + ".txt");
    }
    // ==============================
// OFFENE Urlaube speichern
// ==============================
    public static void speichereUrlaubeOffen(String mitarbeiter, String eintrag) {

        List<String> offene = ladeUrlaubeOffen(mitarbeiter);
        List<String> genehmigte = ladeUrlaubeGenehmigt(mitarbeiter);

        // Prüfen: Urlaube bereits bei offenen oder genehmigten Einträgen vorhanden?
        if (offene.contains(eintrag) || genehmigte.contains(eintrag)) {
            return;
        }

        schreibeInDatei("urlaub_offen_" + mitarbeiter + ".txt", eintrag);
    }

    public static List<String> ladeUrlaubeOffen(String name) {
        return leseAusDatei("urlaub_offen_" + name + ".txt");
    }

    // ==============================
// GENEHMIGTE Urlaube speichern
// ==============================
    public static void speichereUrlaubGenehmigt(String name, String eintrag) {
        schreibeInDatei("urlaub_genehmigt_" + name + ".txt", eintrag);
    }

    public static List<String> ladeUrlaubeGenehmigt(String name) {
        return leseAusDatei("urlaub_genehmigt_" + name + ".txt");
    }
}

