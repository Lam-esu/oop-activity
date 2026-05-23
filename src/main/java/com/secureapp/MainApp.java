package com.secureapp;

import com.secureapp.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        SceneManager.setStage(primaryStage);
        SceneManager.switchScene("/com/secureapp/view/login.fxml", "Secure Records - Login");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
