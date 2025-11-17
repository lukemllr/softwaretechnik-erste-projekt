package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;

import java.io.IOException;
import java.util.List;

public class Fuehrungskraft {

    @FXML
    private TextArea mitarbeiterZeitenTextArea;

    @FXML
    private ChoiceBox<String> mitarbeiterChoiceBox;


    public void ladeArbeitszeitenVonAuswahl() {
        String key = mitarbeiterChoiceBox.getValue();

        if (key == null) {
            mitarbeiterZeitenTextArea.setText("Bitte einen Mitarbeiter auswählen.");
            return;
        }

        Mitarbeiter m = Mitarbeiter.mitarbeiterHashMap.get(key);

        if (m == null) {
            mitarbeiterZeitenTextArea.setText("Mitarbeiter nicht gefunden.");
            return;
        }

        // Arbeitszeiten abrufen
        List<String> arbeitszeiten = m.getArbeitszeitenListe(); // oder m.getArbeitszeiten()

        if (arbeitszeiten.isEmpty()) {
            mitarbeiterZeitenTextArea.setText("Keine Arbeitszeiten eingetragen.");
            return;
        }

        // Text zusammenbauen
        StringBuilder sb = new StringBuilder();
        for (String eintrag : arbeitszeiten) {
            sb.append(eintrag).append("\n");
        }

        mitarbeiterZeitenTextArea.setText(sb.toString());
    }



    private Boolean maChoiceBoxfilled = false;
    public void fillMitarbeiterChoiceBox() {

        //mitarbeiterChoiceBox.getItems().clear();  // vorsichtshalber leeren
        if(!maChoiceBoxfilled) {
            for (String key : Mitarbeiter.mitarbeiterHashMap.keySet()) {
                mitarbeiterChoiceBox.getItems().add(key);
            }
            maChoiceBoxfilled = true;
        }
    }


    @FXML
    public void mitarbeiterZeitenAnnehmen() {
        Main.mitarbeiterHashMap.get(LoginController.currentMitarbeiter).genehmigt =true;
        System.out.println("Zeiten annehmen test: " + Main.mitarbeiterHashMap.get(LoginController.currentMitarbeiter).genehmigt);
    }
    @FXML
    public void mitarbeiterZeitenAblehnen() {
        Main.mitarbeiterHashMap.get(LoginController.currentMitarbeiter).genehmigt =false;
        System.out.println("Zeiten ablehnen test: " + Main.mitarbeiterHashMap.get(LoginController.currentMitarbeiter).genehmigt);

    }




    public void pruefeMonatsblatt(){

    }
    public void pruefeUrlaubstage(){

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
