package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;

import java.io.IOException;
import java.util.HashMap;

public class Administrator {

    private String name;

    @FXML
    private Label selectedMitarbeiterLabel;

    @FXML
    private MenuButton mitarbeiterAuswahlMenu;

    @FXML
    private RadioButton FkRechtButton, HrRechtButton, AdRechtButton;

    public static HashMap<String, Mitarbeiter> mitarbeiterHashMap = Main.mitarbeiterHashMap;


    // für die Methode direkt darunter, damit die nur 1 Mal ausgeführt wird
    private Boolean menugefuellt = false;
    // wird bei Mausbewegung ausgeführt, damit das Menu befüllt ist


    // Menu befüllen und aktuelle Rechte an den Buttons anzeigen
    @FXML
    public void mitarbeiterMenuFuellen() {
        if (!menugefuellt) {
            for (String key : mitarbeiterHashMap.keySet()) {
                MenuItem item = new MenuItem(key);
                mitarbeiterAuswahlMenu.getItems().add(item);
            }
        }
        menugefuellt = true;
    }


     //wenn man auf den Namen im Menü klickt, dass der Mitarbeiter ausgewählt wird
    public void mitarbeiterAuswahl(){
        mitarbeiterAuswahlMenu.getItems().forEach(item -> item.setOnAction(_ -> {
            String key = item.getText().trim();
            selectedMitarbeiterLabel.setText("Mitarbeiter: " + key);
            // name, damit im nächsten Fenster der richtige Mitarbeiter ausgewählt ist
            name = key;
        }));
        System.out.println("name: " + name);
    }



    @FXML
    public void neuesRechtEintragen() {
        System.out.println("test: " + name);

        if (name == null || !mitarbeiterHashMap.containsKey(name)) {
            System.out.println("Kein gültiger Mitarbeiter ausgewählt!");
            return;
        }

        mitarbeiterHashMap.get(name).setRechte(FkRechtButton.isSelected(), HrRechtButton.isSelected(), AdRechtButton.isSelected());
    }



    // die Methode unten müssen wir noch implementieren
    // um die aktuellen Rechte an den Buttons darzustellen
    @FXML
    public void updateRechte() {
        if (name != null) {
            FkRechtButton.setSelected(mitarbeiterHashMap.get(name).getFkRecht());
            HrRechtButton.setSelected(mitarbeiterHashMap.get(name).getHrRecht());
            AdRechtButton.setSelected(mitarbeiterHashMap.get(name).getAdRecht());
        }
    }


    // ab hier Methoden zum Fenster wechseln
    public void switchtoLoginScene(ActionEvent event) throws IOException {
        SceneController.switchtoLoginScene(event);
    }

}
