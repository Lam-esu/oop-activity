package com.secureapp.controller;

import com.secureapp.service.Session;
import com.secureapp.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {
    @FXML private Label welcomeLabel;
    @FXML private Label roleLabel;

    @FXML
    private void initialize() {
        if (Session.isLoggedIn()) {
            welcomeLabel.setText("Welcome, " + Session.getCurrentUser().getFullName());
            roleLabel.setText("Role: " + Session.getCurrentUser().getRole());
        }
    }

    @FXML
    private void openRecords() {
        SceneManager.switchScene("/com/secureapp/view/records.fxml", "Secure Records - Records Management");
    }

    @FXML
    private void openSettings() {
        SceneManager.switchScene("/com/secureapp/view/settings.fxml", "Secure Records - Settings");
    }

    @FXML
    private void logout() {
        Session.clear();
        SceneManager.switchScene("/com/secureapp/view/login.fxml", "Secure Records - Login");
    }
}
