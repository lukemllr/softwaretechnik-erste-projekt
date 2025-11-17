package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Mitarbeiter {



    public static HashMap<String, Mitarbeiter> mitarbeiterHashMap = Main.mitarbeiterHashMap;





    // hier brauchen wir getter uns setter Methoden, weils mit Konstruktor nicht geht
    public void setAll(String name, String passwort) {
        this.name = name;
        this.passwort = passwort;
    }

    public String getName() {
        return this.name;
    }

    // damit gespeichert, welcher Mitarbeiter sich gerade eingeloggt hat und alles ind er richtigen Liste gespeicher wird
    String name = LoginController.currentMitarbeiter;
    String passwort;
    boolean FkRecht = false;
    boolean HrRecht = false;
    boolean AdRecht = false;


    // hier alle getter und setter Methoden, weil es mit Konstruktor nicht geht
    public String getPasswort() {
        return this.passwort;
    }

    public boolean getFkRecht() {
        return this.FkRecht;
    }

    public boolean getHrRecht() {
        return this.HrRecht;
    }

    public boolean getAdRecht() {
        return this.AdRecht;
    }

    public void setRechte(boolean FkRecht, boolean HrRecht, boolean AdRecht) {
        this.FkRecht = FkRecht;
        this.HrRecht = HrRecht;
        this.AdRecht = AdRecht;
    }



  // -----------------------------------
  // Arbeitszeit
  // -----------------------------------
    @FXML
    private DatePicker arbeitszeitDatePicker;

    @FXML
    private ChoiceBox<String> arbeitszeitChoiceBox;

    @FXML
    private TextArea arbeitsZeitTextArea;


   private Boolean choiceBoxausgefuellt = false;

   // um die Schichten in die ChoiceBox hinzuzufügen, damit der Mitarbeiter sie auswählen kann
    public void fillChoiceBox() {
        if (!choiceBoxausgefuellt) {

            // Jeden String aus Arbeitszeit direkt in die ChoiceBox einfügen
            for (String schicht : Arbeitszeit) {
                arbeitszeitChoiceBox.getItems().add(schicht);
            }
            choiceBoxausgefuellt = true;
        }
    }

    public static List<String> Arbeitszeit = new ArrayList<>();

    static {
        Arbeitszeit.add("Frühschicht (06:00 – 14:00)");
        Arbeitszeit.add("Spätschicht (14:00 – 22:00)");
        Arbeitszeit.add("Nachtschicht (22:00 – 06:00)");
    }


    // um die ausgewählten Zeiten zu der TextArea hinzuzufügen
    public void zeitHinzufuegen(){
        String name = LoginController.currentMitarbeiter;

        if (arbeitszeitDatePicker.getValue() == null || arbeitszeitChoiceBox.getValue() == null) {
            arbeitsZeitTextArea.appendText("Bitte Datum und Schicht auswählen!\n");
            return;
        }

        String eintrag = arbeitszeitDatePicker.getValue() + " " + arbeitszeitChoiceBox.getValue();

        DateiManager.speichereArbeitszeitOffen(name, eintrag);

        arbeitsZeitTextArea.appendText(eintrag + "\n");
    }

    private boolean genehmigteArbeitszeitAngezeigt = false;

    public void genehmigteArbeitszeitAnzeigen() {

        if (!genehmigteArbeitszeitAngezeigt) {
            List<String> genehmigteArbeitszeit = DateiManager.ladeArbeitszeitenGenehmigt(this.getName());

            if (genehmigteArbeitszeit.isEmpty()) {
            arbeitsZeitTextArea.setText("Noch keine Arbeitszeiten genehmigt.");
            return;
            }
            arbeitsZeitTextArea.setText(String.join("\n", genehmigteArbeitszeit));
            genehmigteArbeitszeitAngezeigt = true;
        }
    }





    // --------------------------------------------
    // Urlaub
    // --------------------------------------------

    @FXML
    private DatePicker vonDate;

    @FXML
    private DatePicker bisDate;

    @FXML
    private TextArea urlaubTextArea;

    @FXML
    public void urlaubAnfragen() {
        LocalDate von =  vonDate.getValue();
        LocalDate bis =  bisDate.getValue();

        String name = LoginController.currentMitarbeiter;

        if (von == null || bis == null) {
            urlaubTextArea.appendText("Bitte Start- und Enddatum auswählen.\n");
            return;
        }

        if (bis.isBefore(von)) {
            urlaubTextArea.appendText("Enddatum darf nicht vor Startdatum liegen.\n");
            return;
        }

        String urlaub = von + " - " + bis;

        DateiManager.speichereUrlaubeOffen(name, urlaub);
        urlaubTextArea.appendText(urlaub + "\n");

    }

    // für Scene GenehmigterUrlaub
    private static Boolean genehmigterUrlaubAngezeigt = false;

    public void urlaubAnzeigen(){
        if (!genehmigterUrlaubAngezeigt) {

            List<String> genehmigterUrlaub = DateiManager.ladeUrlaubeGenehmigt(this.getName());

            if (genehmigterUrlaub.isEmpty()) {
                urlaubTextArea.setText("Noch keine Urlaube genehmigt.");
                return;
            }
            urlaubTextArea.setText(String.join("\n", genehmigterUrlaub));
            genehmigterUrlaubAngezeigt = true;

        }
    }

    // --------------------------------------
    // Krankheit
    // --------------------------------------

    @FXML
    public TextArea krankheitszeitAnzeigenTextArea;

    private boolean krankheitAngezeigt = false;
    @FXML
    public void krankheitszeitAnzeigen(){
        if (!krankheitAngezeigt) {
            List<String> mitarbeiterKrankheitszeit = DateiManager.ladeKrankheiten(this.getName());
            krankheitszeitAnzeigenTextArea.setText(String.join("\n", mitarbeiterKrankheitszeit));
            krankheitAngezeigt = true;
        }
    }



    // methoden zum Fenster wechseln

    public void switchtoLoginScene(ActionEvent event) throws IOException {
        SceneController.switchtoLoginScene(event);
    }

    public void switchtoMitarbeiteransichtScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaAnsichtScene(event);
    }

    public void switchtoUrlaubBeantragenScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaUrlaubBeantragenScene(event);
    }

    public void switchtoGenehmigterUrlaubScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaGenehmigterUrlaubScene(event);
    }

    public void switchtoKrankheitBeantragenScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaKrankheitBeantragenScene(event);
    }

    public void switchtoStatistikScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaStatistik(event);
    }

}
