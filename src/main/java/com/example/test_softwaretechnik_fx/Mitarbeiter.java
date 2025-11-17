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

    public List<String> arbeitszeiten = new ArrayList<>();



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
    private int urlaubstageGes = 30;
    private int urlaubstageGen;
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



    // ab hier Variablen für die Arbeitszeiterfassung
    @FXML
    private DatePicker datePicker;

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



    public static List<String> gearbeiteteZeit;

    // hier muss die Liste vom Mitarbeiter stehen, die gefüllt wird mit dem, was er in die TextArea auf der Mitarbeiteransicht einträgt
    public List<String> getArbeitszeitenListe() {
       if (gearbeiteteZeit == null) gearbeiteteZeit.add("Fehler! -> Liste ist Leer " + "\n" + "Mitarbeiterklasse getArbeitszeitenListe()");

       // returnt die Liste nur, wenn sie nicht null ist
       return gearbeiteteZeit;
    }





    // um im Statistik Fenster die genehmigten Arbeitszeiten anzeigen zu lassen
    // funktioniert noch nicht richtig weil der Mitarbeiter noch keine eigene Liste hat.
    // der Mitarbeiter braucht eine eigene Liste, wo die Arbeitszeiten, die er einträgt gespeichert werden
    public Boolean genehmigt;


    // Methode ist von Klasse Führungskraft kopiert aber geht noch nicht richtig
    public void genehmigteArbeitszeitAnzeigen() {

        System.out.println(genehmigt);

        if(genehmigt == null) {
            arbeitsZeitTextArea.setText("übermittelte Arbeitszeiten noch nicht bearbeitet");
            return;
        }

        List<String> genehmigteArbeitszeit;


        if(genehmigt) {
            // Arbeitszeiten abrufen
            genehmigteArbeitszeit = Arbeitszeit;


            // Text zusammenbauen
            StringBuilder sb = new StringBuilder();
            for (String eintrag : genehmigteArbeitszeit) {
                sb.append(eintrag).append("\n");
            }

            arbeitsZeitTextArea.setText(sb.toString());

        } else arbeitsZeitTextArea.setText("keine Arbeitszeit genehmigt");

    }


    // um die ausgewählten Zeiten zu der TextArea hinzuzufügen
    public void zeitHinzufuegen(){
        arbeitsZeitTextArea.appendText(datePicker.getValue().toString() + " " + arbeitszeitChoiceBox.getValue() + "\n");
        arbeitszeiten.add(datePicker.getValue().toString() + " " + arbeitszeitChoiceBox.getValue());
        gearbeiteteZeit.add(datePicker.getValue().toString() + " " + arbeitszeitChoiceBox.getValue());
    }


    // hier bis jetzt nur zum testen
    public void anVorgesetztenSenden() {
        //muss eingabe des Nutzers -> an Fk schicken

        System.out.println("Monatsblatt an vorgesetzten senden von Mitarbeiter: " + this.getName());

    }

    public void AbschickenUrlaub() {
        //muss eingabe des Nutzers speichern -> an Urlaub schicken
    }

    @FXML
    public TextArea krankheitszeitAnzeigenTextArea;


    public List<String> krankheitsZeiten = new ArrayList<>();

    public void addKrankheit(String datum){
        krankheitsZeiten.add(datum);
    }

    @FXML
    public List<String> getKrankheitsZeiten(){
        return krankheitsZeiten;
    }

    @FXML
    public void krankheitszeitAnzeigen(){
        Mitarbeiter m = Mitarbeiter.mitarbeiterHashMap.get(LoginController.currentMitarbeiter);
        krankheitszeitAnzeigenTextArea.setText(String.join("\n", m.getKrankheitsZeiten()));
    }


    //Eigene Statistiken => Linus


    public int getResturlaub() {
        return urlaubstageGes - urlaubstageGen;
    }


    public Urlaub beantrageUrlaub(LocalDate von, LocalDate bis, String grund) {
        Urlaub u = new Urlaub(von, bis, grund, false);

        if (!u.pruefeResturlaub(getResturlaub())) {
            System.out.println("Nicht genügend Resturlaub vorhanden!");
            return null;
        }

        urlaubstageGen += u.getAnzahlTage();
        System.out.println("Urlaub beantragt: " + u);
        System.out.println("Verbleibender Resturlaub: " + getResturlaub());
        return u;
    }

    public boolean loescheUrlaub(Urlaub u) {
        if (u == null) return false;

        int tage = u.getAnzahlTage();
        if (tage > urlaubstageGen) return false;

        urlaubstageGen -= tage;
        System.out.println("Urlaub gelöscht: " + u);
        System.out.println("Neuer Resturlaub: " + getResturlaub());
        return true;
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

    public void switchtoKrankheitBeantragenScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaKrankheitBeantragenScene(event);
    }

    public void switchtoStatistikScene(ActionEvent event) throws IOException {
        SceneController.switchtoMaStatistik(event);
    }

}
