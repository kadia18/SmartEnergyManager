package com.smartenergy;
import com.smartenergy.database.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.DatabaseMetaData;

public class Main extends Application {

    private DatabaseMetaData DatabaseManager;

    @Override
    public void start(Stage stage) throws Exception {
        DatabaseManager    .getConnection();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainView.fxml"));
        Scene scene = new Scene(loader.load(), 1000, 700);
        stage.setTitle("Smart Energy Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(Main.class, args);
    }
}