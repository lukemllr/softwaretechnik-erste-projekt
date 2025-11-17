package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class HR {

    List<String> krankheitsZeiten = new ArrayList<>();
    private boolean choiceBoxAusgefuellt = false;
    private String name;

    @FXML
    private ChoiceBox<String> krankheitMitarbeiterChoiceBox;

    @FXML
    private TextArea krankheitTextArea;

    @FXML
    private DatePicker datePicker;

    @FXML
    private Label selectedMitarbeiterLabel;


    public void fillChoiceBox() {
        if (!choiceBoxAusgefuellt) {
            for (String mitarbeiter : Mitarbeiter.mitarbeiterHashMap.keySet()) {
                krankheitMitarbeiterChoiceBox.getItems().add(mitarbeiter);
            }
            choiceBoxAusgefuellt = true;
        }
    }

    public void mitarbeiterAuswahl(){
        krankheitMitarbeiterChoiceBox.setOnAction(event -> {
            String item = krankheitMitarbeiterChoiceBox.getValue();
            selectedMitarbeiterLabel.setText("Mitarbeiter: " + item);
        });
    }

    public void krankheitHinzufuegen(){
        String datum = datePicker.getValue().toString();

        String ausgewaehlterMitarbeiter = krankheitMitarbeiterChoiceBox.getValue();

        if (ausgewaehlterMitarbeiter == null) {
            krankheitTextArea.setText("Kein Mitarbeiter gewählt!");
            return;
        }

        krankheitTextArea.appendText(datum + " " + ausgewaehlterMitarbeiter + "\n");

        DateiManager.speichereKrankheitEinmalig(ausgewaehlterMitarbeiter, datum);
    }







    // ab hier Methoden zum Fenster switchen

    public void switchtoLoginScene(ActionEvent event) throws IOException {
        SceneController.switchtoLoginScene(event);
    }

    public void switchtoHRAnsichtScene(ActionEvent event) throws IOException {
        SceneController.switchtoHrAnsichtScene(event);
    }

    public void switchtoHRGesamtstatistikenMitarbeiterScene(ActionEvent event) throws IOException {
        SceneController.switchtoHrStatistikMitarbeiterScene(event);
    }

    public void switchtoHRVermerkKrankheitScene(ActionEvent event) throws IOException {
        SceneController.switchtoHrVermerkKrankheitScene(event);
    }

}
