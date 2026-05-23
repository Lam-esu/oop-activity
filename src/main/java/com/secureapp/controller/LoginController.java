package com.secureapp.controller;

import com.secureapp.service.AuthService;
import com.secureapp.util.AlertUtil;
import com.secureapp.util.SceneManager;
import com.secureapp.util.ValidationUtil;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (ValidationUtil.isBlank(username) || ValidationUtil.isBlank(password)) {
            AlertUtil.warning("Please enter your username and password.");
            return;
        }

        try {
            boolean success = authService.login(username.trim(), password);

            if (success) {
                SceneManager.switchScene("/com/secureapp/view/dashboard.fxml", "Secure Records - Dashboard");
            } else {
                AlertUtil.error("Invalid username or password.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.error("Login failed. Please check your database connection.");
        }
    }
}
