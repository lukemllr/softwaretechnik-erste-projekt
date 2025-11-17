package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.util.*;


public class LoginController {

    public static HashMap<String, Mitarbeiter> mitarbeiterList = Main.mitarbeiterHashMap;
    // damit man in den anderen Fenstern weiß, von wo man eingeloggt ist
    public static String currentMitarbeiter;

    @FXML
    private Label statusLabel;

    @FXML
    private RadioButton MitarbeiterRadioButton, FuehrungskraftRadioButton, HRRadioButton, AdministratorRadioButton;

    @FXML
    private TextField loginNameTextField, passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private void login() {

        // während Check alle Buttons disablen (die werden dann später in dieser Methode wieder freigegeben, wenn Berechtigung da
        FuehrungskraftRadioButton.setDisable(true);
        HRRadioButton.setDisable(true);
        AdministratorRadioButton.setDisable(true);


        String name = loginNameTextField.getText().trim();
        String password = passwordField.getText().trim();

        // wenn der Logincheck erfolgreich ist, wird es angezeigt und man kann die Eingabe dann nicht mehr ändern (Abteilungen schon)
        if (loginCheck(name, password)) {
            statusLabel.setText("Login erfolgreich!");
            statusLabel.setTextFill(Color.GREEN);
            statusLabel.setVisible(true);
            loginNameTextField.setEditable(false);
            passwordField.setEditable(false);
            loginButton.setDisable(true);
            loginButton.setVisible(false);


            currentMitarbeiter = name;


            // wenn login erfolgreich aber noch keine Abteilung ausgewählt ist
            if (!MitarbeiterRadioButton.isSelected() && !FuehrungskraftRadioButton.isSelected() && !HRRadioButton.isSelected() && !AdministratorRadioButton.isSelected()) {
                statusLabel.setTextFill(Color.BLACK);
                statusLabel.setText("bitte Abteilung auswählen");
            }

            // hier nur die Buttons wieder aktivieren, wo die Berechtigungen da sind
            if(mitarbeiterList.get(name).getFkRecht()) FuehrungskraftRadioButton.setDisable(false);
            if(mitarbeiterList.get(name).getHrRecht()) HRRadioButton.setDisable(false);
            if(mitarbeiterList.get(name).getAdRecht()) AdministratorRadioButton.setDisable(false);



            // wenn eine Abteilung ausgewählt wurde, für die der User keine berechtigung hat
            if (FuehrungskraftRadioButton.isSelected() && FuehrungskraftRadioButton.isDisabled()) {
                MitarbeiterRadioButton.setSelected(true);
            } else if (HRRadioButton.isSelected() && HRRadioButton.isDisabled()) {
                MitarbeiterRadioButton.setSelected(true);
            } else if (AdministratorRadioButton.isSelected() && AdministratorRadioButton.isDisabled()) {
                MitarbeiterRadioButton.setSelected(true);
            }
            // wenn login fehlerhaft ist
        } else {
            statusLabel.setVisible(true);
            FuehrungskraftRadioButton.setDisable(false);
            HRRadioButton.setDisable(false);
            AdministratorRadioButton.setDisable(false);
        }


    }

    // true, wenn in der HashMap ein Mitarbeiter mit dem eingegebenen Namen ist und das dazugehörige Passwort übereinstimmt
    public boolean loginCheck(String name, String password) {
        return mitarbeiterList.containsKey(name) && password.equals(mitarbeiterList.get(name).getPasswort());
    }


    // wofür ist das??
//    public HashMap<String,Mitarbeiter> getMitarbeiterHashMap() {
//        return mitarbeiterList;
//    }


    // wenn man noch keine Abteilung ausgewählt hatte und dann eine auswählt
    public void abteilungCheck() {
        if (!loginButton.isVisible()) {
            statusLabel.setTextFill(Color.GREEN);
            statusLabel.setText("Login erfolgreich!");
        } //else statusLabel.setVisible(false);
    }


    // Methode um zum richtigen Fenster zu wechseln
    public void switchtoNextScene(ActionEvent e) throws IOException {
        if (MitarbeiterRadioButton.isSelected()) SceneController.switchtoMaAnsichtScene(e);
        if (FuehrungskraftRadioButton.isSelected()) SceneController.switchtoFkAnsichtScene(e);
        if (HRRadioButton.isSelected()) SceneController.switchtoHrAnsichtScene(e);
        if (AdministratorRadioButton.isSelected()) SceneController.switchtoAdAdministratorenAnsichtScene(e);
    }

}