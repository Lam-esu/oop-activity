package com.secureapp.controller;

import com.secureapp.service.Session;
import com.secureapp.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class SettingsController {
    @FXML private Label usernameLabel;
    @FXML private Label fullNameLabel;
    @FXML private Label roleLabel;

    @FXML
    private void initialize() {
        if (Session.isLoggedIn()) {
            usernameLabel.setText(Session.getCurrentUser().getUsername());
            fullNameLabel.setText(Session.getCurrentUser().getFullName());
            roleLabel.setText(Session.getCurrentUser().getRole());
        }
    }

    @FXML
    private void backToDashboard() {
        SceneManager.switchScene("/com/secureapp/view/dashboard.fxml", "Secure Records - Dashboard");
    }
}
