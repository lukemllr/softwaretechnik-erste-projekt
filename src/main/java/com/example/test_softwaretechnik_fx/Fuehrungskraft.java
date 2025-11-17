package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;

import java.io.IOException;
import java.util.List;

public class Fuehrungskraft {


    // -------------------------
    // Arbeitszeit
    // -------------------------

    @FXML
    private TextArea mitarbeiterZeitenTextArea;

    @FXML
    private ChoiceBox<String> arbeitszeitMitarbeiterChoiceBox;

    private boolean arbeitszeitChoiceBoxAusgefuellt = false;

    public void fillArbeitszeitMitarbeiterChoiceBox() {
        if (!arbeitszeitChoiceBoxAusgefuellt) {
            for (String mitarbeiter : Mitarbeiter.mitarbeiterHashMap.keySet()) {
                arbeitszeitMitarbeiterChoiceBox.getItems().add(mitarbeiter);
            }
            arbeitszeitChoiceBoxAusgefuellt = true;
        }
    }

    public void ladeArbeitszeitenVonAuswahl() {
        String name = arbeitszeitMitarbeiterChoiceBox.getValue();

        List<String> offene = DateiManager.ladeArbeitszeitenOffen(name);

        mitarbeiterZeitenTextArea.setText(offene.toString());

        if (offene.isEmpty()) {
            mitarbeiterZeitenTextArea.setText("Keine offenen Arbeitszeiten.");
            return;
        }

        mitarbeiterZeitenTextArea.setText(String.join("\n", offene));
    }
    public void mitarbeiterZeitenAnnehmen() {

        String name = arbeitszeitMitarbeiterChoiceBox.getValue();

        List<String> offene = DateiManager.ladeArbeitszeitenOffen(name);

        for (String eintrag : offene) {
            DateiManager.speichereArbeitszeitGenehmigt(name, eintrag);
        }

        // Offene Datei löschen oder leeren
        DateiManager.leereDatei("arbeitszeit_offen_" + name + ".txt");

        mitarbeiterZeitenTextArea.setText("Arbeitszeiten genehmigt.");
    }
    public void mitarbeiterZeitenAblehnen() {

        String name = arbeitszeitMitarbeiterChoiceBox.getValue();

        DateiManager.leereDatei("arbeitszeit_offen_" + name + ".txt");

        mitarbeiterZeitenTextArea.setText("Arbeitszeiten abgelehnt.");
    }



    // ------------------------
    // Urlaub
    // ------------------------

    @FXML
    private TextArea urlaubTextArea;

    @FXML
    private ChoiceBox<String> urlaubChoiceBox;

    private boolean urlaubChoiceBoxAusgefuellt = false;

    public void fillUrlaubMitarbeiterChoiceBox() {
        if (!urlaubChoiceBoxAusgefuellt) {
            for (String mitarbeiter : Mitarbeiter.mitarbeiterHashMap.keySet()) {
                urlaubChoiceBox.getItems().add(mitarbeiter);
            }
            urlaubChoiceBoxAusgefuellt = true;
        }
    }

    public void ladeUrlaubeVonAuswahl() {
        String name = urlaubChoiceBox.getValue();

        List<String> offene = DateiManager.ladeUrlaubeOffen(name);

        urlaubTextArea.setText(offene.toString());

        if (offene.isEmpty()) {
            urlaubTextArea.setText("Kein offener Urlaub.");
            return;
        }

        urlaubTextArea.setText(String.join("\n", offene));
    }

    public void urlaubeAnnehmen() {

        String name = urlaubChoiceBox.getValue();

        List<String> offene = DateiManager.ladeUrlaubeOffen(name);

        for (String eintrag : offene) {
            DateiManager.speichereUrlaubGenehmigt(name, eintrag);
        }

        // Offene Datei löschen oder leeren
        DateiManager.leereDatei("urlaub_offen_" + name + ".txt");

        urlaubTextArea.setText("Urlaub genehmigt.");
    }

    public void urlaubeAblehnen() {

        String name = urlaubChoiceBox.getValue();

        DateiManager.leereDatei("urlaub_offen_" + name + ".txt");

        urlaubTextArea.setText("Urlaub abgelehnt.");
    }



    // ab hier methoden zum Fenster wechseln

    public void switchtoLoginScene(ActionEvent event) throws IOException {
        SceneController.switchtoLoginScene(event);
    }

    public void switchtoFuehrungskraftansichtScene(ActionEvent event) throws IOException {
        SceneController.switchtoFkAnsichtScene(event);
    }

    public void switchtoMonatsblaettereinsehenScene(ActionEvent event) throws IOException {
        SceneController.switchtoFkMonatsblattEinsehenScene(event);
    }

    public void switchtoBeantragterUrlaubScene(ActionEvent event) throws IOException {
        SceneController.switchtoFkBeantragterUrlaubScene(event);
    }

}
