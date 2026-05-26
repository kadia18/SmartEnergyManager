package com.smartenergy.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;

public class MainController {

    @FXML private StackPane contenuPrincipal;
    @FXML private Button btnDashboard;
    @FXML private Button btnBatiments;
    @FXML private Button btnConsommations;
    @FXML private Button btnGraphiques;
    @FXML private Button btnAnalyses;

    @FXML
    public void initialize() {
        afficherDashboard();
    }

    @FXML
    public void afficherDashboard() {
        contenuPrincipal.getChildren().clear();
        Label label = new Label("Tableau de bord");
        label.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        contenuPrincipal.getChildren().add(label);
    }

    @FXML
    public void afficherBatiments() {
        contenuPrincipal.getChildren().clear();
        Label label = new Label("Gestion des Bâtiments");
        label.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        contenuPrincipal.getChildren().add(label);
    }

    @FXML
    public void afficherConsommations() {
        contenuPrincipal.getChildren().clear();
        Label label = new Label("Gestion des Consommations");
        label.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        contenuPrincipal.getChildren().add(label);
    }

    @FXML
    public void afficherGraphiques() {
        contenuPrincipal.getChildren().clear();
        Label label = new Label("Graphiques");
        label.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        contenuPrincipal.getChildren().add(label);
    }

    @FXML
    public void afficherAnalyses() {
        contenuPrincipal.getChildren().clear();
        Label label = new Label("Analyses");
        label.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        contenuPrincipal.getChildren().add(label);
    }
}