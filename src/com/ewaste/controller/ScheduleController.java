package com.ewaste.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ScheduleController implements Initializable {

    @FXML private TextField nameField;
    @FXML private TextArea addressField;
    @FXML private ComboBox<String> wasteTypeComboBox;
    @FXML private DatePicker datePicker;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Set up form fields
        setupFormFields();
    }

    private void setupFormFields() {
        // Populate waste types
        wasteTypeComboBox.getItems().addAll(
                "Small Electronics (Phones, Tablets, Laptops)",
                "Batteries (Li-ion, AA, Car batteries)",
                "Large Appliances (TVs, Refrigerators, Washing Machines)",
                "Other Electronics (Cables, Chargers, Accessories)"
        );

        // Set default date to tomorrow
        datePicker.setValue(LocalDate.now().plusDays(1));

        // Set default name
        nameField.setText("John Doe");
    }

    @FXML
    private void handleSchedule() {
        System.out.println("Schedule button clicked!"); // Debug

        if (validateForm()) {
            showAlert("Success",
                    "✅ Pickup scheduled successfully!\n\n" +
                            "Name: " + nameField.getText() + "\n" +
                            "Waste Type: " + wasteTypeComboBox.getValue() + "\n" +
                            "Date: " + datePicker.getValue() + "\n\n" +
                            "We will contact you to confirm the pickup.");

            // Return to dashboard
            handleBack();
        }
    }

    @FXML
    private void handleBack() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/ewaste/views/dashboard.fxml"));
            Stage stage = (Stage) nameField.getScene().getWindow();
            stage.setScene(new Scene(root, 1000, 700));
            stage.setTitle("E-Waste Management - Dashboard");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean validateForm() {
        if (nameField.getText().isEmpty()) {
            showAlert("Error", "Please enter your name");
            return false;
        }
        if (addressField.getText().isEmpty()) {
            showAlert("Error", "Please enter pickup address");
            return false;
        }
        if (wasteTypeComboBox.getValue() == null) {
            showAlert("Error", "Please select waste type");
            return false;
        }
        if (datePicker.getValue() == null) {
            showAlert("Error", "Please select pickup date");
            return false;
        }
        return true;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}