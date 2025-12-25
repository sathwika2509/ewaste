package com.ewaste.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    // Header Components
    @FXML private Text welcomeLabel;
    @FXML private Label pointsLabel;

    // Stats Cards
    @FXML private Label totalPickupsLabel;
    @FXML private Label rewardsPointsLabel;
    @FXML private Label co2SavedLabel;
    @FXML private Label upcomingPickupsLabel;

    // Action Buttons
    @FXML private Button scheduleButton;
    @FXML private Button viewHistoryButton;
    @FXML private Button rewardsButton;
    @FXML private Button myRequestsButton;
    @FXML private Button guidelinesButton;

    // Recent Activity
    @FXML private ListView<String> recentActivityList;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("🎯 DashboardController initialized!");

        // Initialize dashboard data
        initializeDashboardData();

        // Set up event handlers
        setupEventHandlers();

        System.out.println("✅ Dashboard ready! All buttons should work now.");
    }

    private void initializeDashboardData() {
        // Set user data
        welcomeLabel.setText("Welcome, Admin!");

        // Set stats
        totalPickupsLabel.setText("12");
        rewardsPointsLabel.setText("150");
        co2SavedLabel.setText("45 kg");
        upcomingPickupsLabel.setText("2");

        // Populate recent activity
        recentActivityList.getItems().addAll(
                "✅ Pickup completed - 5 items (Oct 15)",
                "🏆 +25 points earned (Oct 15)",
                "📅 Pickup scheduled for Oct 20",
                "✅ Pickup completed - 3 items (Oct 10)",
                "🏆 +15 points earned (Oct 10)"
        );
    }

    private void setupEventHandlers() {
        // Debug info
        System.out.println("🔧 Setting up event handlers...");
        System.out.println("Schedule button: " + (scheduleButton != null ? "✅ Found" : "❌ Missing"));

        // All buttons will use direct Java event handling for reliability
        if (scheduleButton != null) {
            scheduleButton.setOnAction(event -> handleSchedulePickup());
        }
        if (viewHistoryButton != null) {
            viewHistoryButton.setOnAction(event -> handleViewHistory());
        }
        if (rewardsButton != null) {
            rewardsButton.setOnAction(event -> handleViewRewards());
        }
        if (myRequestsButton != null) {
            myRequestsButton.setOnAction(event -> handleMyRequests());
        }
        if (guidelinesButton != null) {
            guidelinesButton.setOnAction(event -> handleGuidelines());
        }
    }

    // ===== BUTTON HANDLERS =====

    @FXML
    private void handleSchedulePickup() {
        System.out.println("🎯 Schedule Pickup button clicked!");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Schedule Pickup");
        alert.setHeaderText("Schedule New E-Waste Pickup");
        alert.setContentText("Pickup scheduling form will open here.\n\nWe'll collect:\n• Your address\n• Pickup date & time\n• E-waste items\n• Special instructions");
        alert.showAndWait();
    }

    @FXML
    private void handleViewHistory() {
        System.out.println("🎯 View History button clicked!");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Pickup History");
        alert.setHeaderText("Your Pickup History");
        alert.setContentText("Showing all your past e-waste pickups:\n\n• Oct 15, 2024 - 5 items (25 pts)\n• Oct 10, 2024 - 3 items (15 pts)\n• Sep 28, 2024 - 8 items (40 pts)");
        alert.showAndWait();
    }

    @FXML
    private void handleViewRewards() {
        System.out.println("🎯 View Rewards button clicked!");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Your Rewards");
        alert.setHeaderText("150 Points 🏆");
        alert.setContentText("Great job recycling e-waste!\n\nCurrent Balance: 150 points\n\nRewards available:\n• 100 pts - $10 Gift Card\n• 200 pts - Eco-friendly Kit\n• 500 pts - Smart Device");
        alert.showAndWait();
    }

    @FXML
    private void handleMyRequests() {
        System.out.println("🎯 My Requests button clicked!");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("My Requests");
        alert.setHeaderText("Active Pickup Requests");
        alert.setContentText("Current scheduled pickups:\n\n1. Oct 20, 2024 - 3:00 PM\n   Status: Confirmed\n   Items: Laptop, 2 phones\n\n2. Oct 25, 2024 - 10:00 AM\n   Status: Pending\n   Items: Monitor, Keyboard");
        alert.showAndWait();
    }

    @FXML
    private void handleGuidelines() {
        System.out.println("🎯 Guidelines button clicked!");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("E-Waste Guidelines");
        alert.setHeaderText("How to Prepare Your E-Waste");
        alert.setContentText("📋 Preparation Guidelines:\n\n• Remove personal data from devices\n• Pack items securely in boxes\n• Separate batteries if possible\n• Label items if needed\n• Place in accessible location\n\n🚫 Do NOT include:\n• Broken glass monitors\n• Leaking batteries\n• Hazardous materials");
        alert.showAndWait();
    }

    @FXML
    private void handleLogout() {
        System.out.println("🎯 Logout button clicked!");

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText("Confirm Logout");
        alert.setContentText("Are you sure you want to logout?");

        alert.showAndWait().ifPresent(response -> {
            if (response == javafx.scene.control.ButtonType.OK) {
                System.out.println("✅ User logged out");
                // Add actual logout logic here
            }
        });
    }

    // Environmental impact info
    @FXML
    private void showEnvironmentalImpact() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Environmental Impact");
        alert.setHeaderText("Your Positive Impact 🌍");
        alert.setContentText("By recycling 12 e-waste items:\n\n• 45 kg CO2 prevented\n• 3 trees saved\n• 120 liters water conserved\n• Landfill space reduced\n\nThank you for helping our planet!");
        alert.showAndWait();
    }
}