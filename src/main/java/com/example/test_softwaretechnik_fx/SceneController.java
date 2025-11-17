package com.example.test_softwaretechnik_fx;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class SceneController {


    // die Klasse ist nur zum welchseln der Fenster da, hier muss nichts an Code hinzugefügt werden


    private static ActionEvent event;
    private static String scenePath, sceneName;


    public static void switchScene() throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(SceneController.class.getResource(scenePath)));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setTitle(sceneName);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }


    // Login Seite
    public static void switchtoLoginScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_login.fxml";
        sceneName = "Login";
        switchScene();
    }


    // Mitarbeiter
    public static void switchtoMaAnsichtScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_MA_Mitarbeiteransicht.fxml";
        sceneName = "Mitarbeiteransicht";
        switchScene();
    }

    public static void switchtoMaUrlaubBeantragenScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_MA_UrlaubBeantragen.fxml";
        sceneName = "Urlaub beantragen";
        switchScene();
    }

    public static void switchtoMaGenehmigterUrlaubScene(ActionEvent e) throws IOException {
        event = e;
        scenePath  ="Scene_MA_GenehmigterUrlaub.fxml";
        sceneName = "genehmigter Urlaub";
        switchScene();
    }

    public static void switchtoMaKrankheitBeantragenScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_MA_KrankheitBeantragen.fxml";
        sceneName = "Krankheit beantragen";
        switchScene();
    }

    public static void switchtoMaStatistik(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_MA_Statistik.fxml";
        sceneName = "Statistik";
        switchScene();
    }


    // Führungskraft
    public static void switchtoFkAnsichtScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_FK_Fuehrungskraefteansicht.fxml";
        sceneName = "Führungskräfteansicht";
        switchScene();
    }

    public static void switchtoFkMonatsblattEinsehenScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_FK_MonatsblattEinsehen.fxml";
        sceneName = "Monatsblatt einsehen";
        switchScene();
    }

    public static void switchtoFkBeantragterUrlaubScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_FK_BeantragterUrlaub.fxml";
        sceneName = "Beantragter urlaub";
        switchScene();
    }


    // HR
    public static void switchtoHrAnsichtScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_HR_HR-Ansicht.fxml";
        sceneName = "HR-Ansicht";
        switchScene();
    }

    public static void switchtoHrStatistikMitarbeiterScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_HR_StatistikMitarbeiter.fxml";
        sceneName = "Gesamtstatistiken";
        switchScene();
    }

    public static void switchtoHrVermerkUrlaubScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_HR_VermerkUrlaub.fxml";
        sceneName = "Vermerk Urlaub";
        switchScene();
    }

    public static void switchtoHrVermerkKrankheitScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_HR_VermerkKrankheit.fxml";
        sceneName = "Vermerk Krankheit";
        switchScene();
    }


    // Administratoren
    public static void switchtoAdAdministratorenAnsichtScene(ActionEvent e) throws IOException {
        event = e;
        scenePath = "Scene_AD_AdministratorenAnsicht.fxml";
        sceneName = "Administratoren Ansicht";
        switchScene();
    }

}
