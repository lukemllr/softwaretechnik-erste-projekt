package com.example.test_softwaretechnik_fx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;

public class Main extends Application {


    public static HashMap<String, Mitarbeiter> mitarbeiterHashMap = new HashMap<>();



    @Override
    public void start(Stage stage) throws IOException {
        // Mitarbeiter erstellen und zur Hashmap hinzufügen, damit die anderen Klassen das sehen können
        Mitarbeiter m1 = new Mitarbeiter();
        m1.setAll("HR","1");
        m1.setRechte(false,true,false);

        Mitarbeiter m2 = new Mitarbeiter();
        m2.setAll("Ad","1");
        m2.setRechte(false,false,true);

        Mitarbeiter m3 = new Mitarbeiter();
        m3.setAll("Fk","1");
        m3.setRechte(true,false,false);

        Mitarbeiter m4 = new Mitarbeiter();
        m4.setAll("MA","1");
        m4.setRechte(false,false,false);



        // muss immer ganz am schluss sein, damit Liste aktuell istXXXXX musste sie vor den Loader packen da sonst keine mitarbeiter in die hashmap geladen werden
        mitarbeiterHashMap.put(m1.getName(), m1);
        mitarbeiterHashMap.put(m2.getName(), m2);
        mitarbeiterHashMap.put(m3.getName(), m3);
        mitarbeiterHashMap.put(m4.getName(), m4);

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Scene_MA_MitarbeiterAnsicht.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }




    /* was noch zu tun ist:

    Problem ist, dass beim abmelden und erneuten anmelden alles wieder zurückgesetzt wird
     und die sachen dadurch nicht richtig gespeichert werden können


   HR Krankheit Liste fertig + in Mitarbeiter eine Liste für die Krankheiten erstellen (wird nur HR verwaltet)


   in Mitarbeiter Liste für die Arbeitszeit erstellen, die aus dem TextField in der Mitarbeiteransicht gelesen wird
    (jede Zeile 1 Eintrag in der Liste)


     fertig: in Führungskraft den Button Genehmigen und Ablehen mit dem Boolean des ausgewälten Mitarbeiters verknüpfen
    (wird aber noch nicht richtig in die Mitarbeiter Klasse übernommen)

     für den Urlaub alles gleich wie oben, nur zum Eintragen 2 DatePicker und einen Counter, der Runterzählt und engeloggt wird,
     wernn der Urlaub von der FK genehmigt wurde

     für Krankheit gleich wie oben, nur mit 1 DatePicker

     Attest Button und Scene muss weg

     in der Mitarbeiterklasse wenn man auf den Urlaub/ Krankheit Button drückt, dass man sieht, was man bis jetzt eingetragen hat
     und bei Urlaub noch weitere Einträge möglich




     */





    /*
     https://www.figma.com/design/ZF0SHa4EZtoAmRnZZwrnwL/Zeiterfassungssystem?node-id=0-1&p=f&t=5N8vbi8BwFgX7dZn-0
    */


}
