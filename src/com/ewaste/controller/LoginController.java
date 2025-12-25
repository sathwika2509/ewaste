package com.ewaste.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Login Failed", "Please enter both username and password");
            return;
        }

        // Simple authentication
        if (username.equals("admin") && password.equals("admin")) {
            try {
                System.out.println("Login successful, loading dashboard...");

                // Load dashboard - try different paths
                FXMLLoader loader = new FXMLLoader();

                // Try multiple possible paths
                Parent root = null;
                try {
                    root = loader.load(getClass().getResourceAsStream("/com/ewaste/views/dashboard.fxml"));
                    System.out.println("Loaded from: /com/ewaste/views/dashboard.fxml");
                } catch (Exception e1) {
                    try {
                        root = loader.load(getClass().getResourceAsStream("/views/dashboard.fxml"));
                        System.out.println("Loaded from: /views/dashboard.fxml");
                    } catch (Exception e2) {
                        try {
                            root = loader.load(getClass().getResourceAsStream("dashboard.fxml"));
                            System.out.println("Loaded from: dashboard.fxml");
                        } catch (Exception e3) {
                            showAlert("Error", "Could not find dashboard.fxml in any location");
                            return;
                        }
                    }
                }

                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(new Scene(root, 1000, 700));
                stage.setTitle("E-Waste Management - Dashboard");

                System.out.println("Dashboard loaded successfully!");

            } catch (Exception e) {
                showAlert("Error", "Failed to load dashboard: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            showAlert("Login Failed", "Invalid username or password. Try: admin/admin");
            passwordField.clear();
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}