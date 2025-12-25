package com.ewaste;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Main extends Application {

    private static final String DATA_DIR = "ewaste_data/";
    private static final String USERS_FILE = DATA_DIR + "users.txt";
    private static final String PICKUPS_FILE = DATA_DIR + "pickups.txt";
    private static final String ACTIVITY_FILE = DATA_DIR + "activity.log";
    private static final String REWARDS_FILE = DATA_DIR + "rewards.txt";

    private String currentUser;
    private int userPoints = 150; // Default points

    @Override
    public void start(Stage primaryStage) {
        initializeDataDirectory();
        showLoginScreen(primaryStage);
    }

    // ===== FILE HANDLING METHODS =====

    private void initializeDataDirectory() {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
            System.out.println("✅ Data directory created: " + DATA_DIR);

            // Create default users file if it doesn't exist
            if (!Files.exists(Paths.get(USERS_FILE))) {
                saveUserData("admin", "admin", 150);
                System.out.println("✅ Default admin user created");
            }

        } catch (IOException e) {
            System.err.println("❌ Error creating data directory: " + e.getMessage());
        }
    }

    private void saveUserData(String username, String password, int points) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(USERS_FILE, true))) {
            writer.println(username + ":" + password + ":" + points);
            System.out.println("✅ User data saved: " + username);
        } catch (IOException e) {
            System.err.println("❌ Error saving user data: " + e.getMessage());
        }
    }

    private boolean validateUser(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 3 && parts[0].equals(username) && parts[1].equals(password)) {
                    this.currentUser = username;
                    this.userPoints = Integer.parseInt(parts[2]);
                    return true;
                }
            }
        } catch (IOException e) {
            System.err.println("❌ Error reading user data: " + e.getMessage());
        }
        return false;
    }

    private void savePickupRequest(String address, String date, String items, String instructions) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PICKUPS_FILE, true))) {
            String requestId = "REQ_" + System.currentTimeMillis();
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            writer.println(requestId + "|" + currentUser + "|" + address + "|" + date + "|" + items + "|" + instructions + "|PENDING|" + timestamp);
            System.out.println("✅ Pickup request saved: " + requestId);

            // Log activity
            logActivity("New pickup request scheduled: " + requestId);

        } catch (IOException e) {
            System.err.println("❌ Error saving pickup request: " + e.getMessage());
        }
    }

    private List<String> getPickupHistory() {
        List<String> history = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(PICKUPS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 8 && parts[1].equals(currentUser)) {
                    String status = "📅 " + parts[6] + " - " + parts[3] + " - " + parts[4];
                    history.add(status);
                }
            }
        } catch (IOException e) {
            System.err.println("❌ Error reading pickup history: " + e.getMessage());
        }
        return history;
    }

    private void logActivity(String activity) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ACTIVITY_FILE, true))) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.println("[" + timestamp + "] " + currentUser + ": " + activity);
            System.out.println("📝 Activity logged: " + activity);
        } catch (IOException e) {
            System.err.println("❌ Error logging activity: " + e.getMessage());
        }
    }

    private void updateUserPoints(int newPoints) {
        this.userPoints = newPoints;

        // Update points in file
        List<String> allUsers = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 3 && parts[0].equals(currentUser)) {
                    line = parts[0] + ":" + parts[1] + ":" + newPoints;
                }
                allUsers.add(line);
            }
        } catch (IOException e) {
            System.err.println("❌ Error reading users file: " + e.getMessage());
            return;
        }

        // Write updated data back
        try (PrintWriter writer = new PrintWriter(new FileWriter(USERS_FILE))) {
            for (String userLine : allUsers) {
                writer.println(userLine);
            }
            System.out.println("✅ User points updated: " + newPoints);
        } catch (IOException e) {
            System.err.println("❌ Error updating user points: " + e.getMessage());
        }
    }

    private int getTotalPickups() {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(PICKUPS_FILE))) {
            while (reader.readLine() != null) {
                count++;
            }
        } catch (IOException e) {
            // File might not exist yet, that's okay
        }
        return count;
    }

    // ===== UI METHODS =====

    private void showLoginScreen(Stage primaryStage) {
        Label titleLabel = new Label("♻️ E-Waste Management System");
        titleLabel.setStyle("-fx-font-size: 24; -fx-font-weight: bold; -fx-text-fill: #2E8B57;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setStyle("-fx-pref-width: 250; -fx-padding: 10; -fx-font-size: 14;");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setStyle("-fx-pref-width: 250; -fx-padding: 10; -fx-font-size: 14;");

        Button loginButton = new Button("Login");
        loginButton.setStyle("-fx-background-color: #2E8B57; -fx-text-fill: white; -fx-pref-width: 250; -fx-padding: 12; -fx-font-size: 14; -fx-font-weight: bold;");

        Label hintLabel = new Label("Use: admin / admin");
        hintLabel.setStyle("-fx-text-fill: #666; -fx-font-size: 12;");

        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (validateUser(username, password)) {
                System.out.println("✅ Login successful! Welcome " + username);
                logActivity("User logged in");
                showDashboard(primaryStage);
            } else {
                showAlert("Login Failed", "Invalid credentials. Use admin/admin");
            }
        });

        VBox root = new VBox(20, titleLabel, usernameField, passwordField, loginButton, hintLabel);
        root.setStyle("-fx-padding: 40; -fx-alignment: center; -fx-background-color: #f5f5f5;");

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setTitle("E-Waste Management - Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showDashboard(Stage primaryStage) {
        System.out.println("🎯 Loading dashboard for: " + currentUser);

        // Header
        Label headerLabel = new Label("♻️ E-Waste Management System");
        headerLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: white;");

        Label welcomeLabel = new Label("Welcome, " + currentUser + "!");
        welcomeLabel.setStyle("-fx-font-size: 14; -fx-text-fill: white;");

        Button logoutButton = new Button("Logout");
        logoutButton.setStyle("-fx-background-color: rgba(255,255,255,0.2); -fx-text-fill: white; -fx-padding: 8 16;");

        HBox header = new HBox(20, headerLabel, welcomeLabel, logoutButton);
        header.setStyle("-fx-background-color: #2E8B57; -fx-padding: 20; -fx-alignment: center-left;");
        header.setPrefHeight(80);

        // Stats
        Label statsTitle = new Label("Dashboard Overview");
        statsTitle.setStyle("-fx-font-size: 24; -fx-font-weight: bold; -fx-text-fill: #2E8B57;");

        VBox pickupsCard = createStatCard("📊", "Total Pickups", String.valueOf(getTotalPickups()));
        VBox pointsCard = createStatCard("🏆", "Reward Points", String.valueOf(userPoints));
        VBox co2Card = createStatCard("🌱", "CO2 Saved", (getTotalPickups() * 3.75) + " kg");
        VBox upcomingCard = createStatCard("📅", "Upcoming", String.valueOf(getUserUpcomingPickups()));

        HBox statsBox = new HBox(20, pickupsCard, pointsCard, co2Card, upcomingCard);
        statsBox.setAlignment(Pos.CENTER);

        // Action Buttons
        Label actionsTitle = new Label("Quick Actions");
        actionsTitle.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: #2E8B57;");

        Button scheduleButton = new Button("📅 Schedule Pickup");
        scheduleButton.setStyle("-fx-background-color: #2E8B57; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold; -fx-pref-width: 200; -fx-pref-height: 50;");

        Button historyButton = new Button("📊 View History");
        historyButton.setStyle("-fx-background-color: #4682B4; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold; -fx-pref-width: 200; -fx-pref-height: 50;");

        Button rewardsButton = new Button("🏆 My Rewards");
        rewardsButton.setStyle("-fx-background-color: #FF8C00; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold; -fx-pref-width: 200; -fx-pref-height: 50;");

        Button exportButton = new Button("💾 Export Data");
        exportButton.setStyle("-fx-background-color: #6f42c1; -fx-text-fill: white; -fx-font-size: 14; -fx-font-weight: bold; -fx-pref-width: 200; -fx-pref-height: 50;");

        HBox buttonRow1 = new HBox(15, scheduleButton, historyButton);
        HBox buttonRow2 = new HBox(15, rewardsButton, exportButton);
        buttonRow1.setAlignment(Pos.CENTER);
        buttonRow2.setAlignment(Pos.CENTER);

        // Recent Activity
        Label activityTitle = new Label("Recent Activity");
        activityTitle.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #2E8B57;");

        VBox activityBox = new VBox(10);
        activityBox.setStyle("-fx-padding: 15; -fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-radius: 8;");
        activityBox.setPrefWidth(350);

        // Load recent activity from file
        List<String> userPickups = getPickupHistory();
        if (userPickups.isEmpty()) {
            activityBox.getChildren().add(new Label("No recent activity"));
        } else {
            for (String pickup : userPickups) {
                activityBox.getChildren().add(new Label(pickup));
            }
        }

        // Event Handlers
        scheduleButton.setOnAction(e -> showSchedulePickupDialog());
        historyButton.setOnAction(e -> showPickupHistory());
        rewardsButton.setOnAction(e -> showRewardsDialog());
        exportButton.setOnAction(e -> exportUserData());

        logoutButton.setOnAction(e -> {
            logActivity("User logged out");
            showLoginScreen(primaryStage);
        });

        // Main Layout
        VBox mainContent = new VBox(20, statsTitle, statsBox, actionsTitle, buttonRow1, buttonRow2, activityTitle, activityBox);
        mainContent.setStyle("-fx-padding: 30; -fx-alignment: center; -fx-background-color: #f8f9fa;");

        VBox dashboardRoot = new VBox(header, mainContent);

        Scene dashboardScene = new Scene(dashboardRoot, 800, 700);
        primaryStage.setScene(dashboardScene);
        primaryStage.setTitle("E-Waste Management - Dashboard");

        logActivity("Dashboard accessed");
    }

    private void showSchedulePickupDialog() {
        // Create a custom dialog for scheduling pickup
        Stage dialog = new Stage();
        dialog.setTitle("Schedule New Pickup");

        VBox dialogVBox = new VBox(15);
        dialogVBox.setPadding(new Insets(20));

        Label titleLabel = new Label("Schedule E-Waste Pickup");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");

        TextField addressField = new TextField();
        addressField.setPromptText("Full Address");
        addressField.setPrefWidth(300);

        TextField dateField = new TextField();
        dateField.setPromptText("Preferred Date (e.g., 2024-10-25)");

        TextArea itemsArea = new TextArea();
        itemsArea.setPromptText("List your e-waste items (one per line)");
        itemsArea.setPrefRowCount(4);

        TextArea instructionsArea = new TextArea();
        instructionsArea.setPromptText("Special instructions for pickup");
        instructionsArea.setPrefRowCount(3);

        Button submitButton = new Button("Submit Request");
        submitButton.setStyle("-fx-background-color: #2E8B57; -fx-text-fill: white;");

        Button cancelButton = new Button("Cancel");
        cancelButton.setStyle("-fx-background-color: #6c757d; -fx-text-fill: white;");

        HBox buttonBox = new HBox(10, submitButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER);

        submitButton.setOnAction(e -> {
            if (!addressField.getText().isEmpty() && !dateField.getText().isEmpty() && !itemsArea.getText().isEmpty()) {
                savePickupRequest(
                        addressField.getText(),
                        dateField.getText(),
                        itemsArea.getText(),
                        instructionsArea.getText()
                );

                // Award points for new pickup request
                int newPoints = userPoints + 10;
                updateUserPoints(newPoints);

                showAlert("Success", "Pickup scheduled successfully! +10 points awarded.");
                logActivity("Scheduled new pickup request");
                dialog.close();
            } else {
                showAlert("Error", "Please fill in all required fields.");
            }
        });

        cancelButton.setOnAction(e -> dialog.close());

        dialogVBox.getChildren().addAll(titleLabel, addressField, dateField,
                new Label("Items to pickup:"), itemsArea,
                new Label("Special instructions:"), instructionsArea,
                buttonBox);

        Scene dialogScene = new Scene(dialogVBox);
        dialog.setScene(dialogScene);
        dialog.show();
    }

    private void showPickupHistory() {
        List<String> history = getPickupHistory();

        Stage historyStage = new Stage();
        historyStage.setTitle("Pickup History - " + currentUser);

        VBox historyBox = new VBox(10);
        historyBox.setPadding(new Insets(20));

        Label titleLabel = new Label("Your Pickup History");
        titleLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");

        if (history.isEmpty()) {
            historyBox.getChildren().add(new Label("No pickup history found."));
        } else {
            for (String record : history) {
                historyBox.getChildren().add(new Label("• " + record));
            }
        }

        Scene historyScene = new Scene(historyBox, 400, 300);
        historyStage.setScene(historyScene);
        historyStage.show();
    }

    private void showRewardsDialog() {
        Stage rewardsStage = new Stage();
        rewardsStage.setTitle("Your Rewards - " + currentUser);

        VBox rewardsBox = new VBox(15);
        rewardsBox.setPadding(new Insets(20));

        Label pointsLabel = new Label("Current Points: " + userPoints + " 🏆");
        pointsLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        Label rewardsLabel = new Label("Available Rewards:");
        rewardsLabel.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");

        VBox rewardsList = new VBox(5,
                new Label("• 100 pts - $10 Gift Card"),
                new Label("• 200 pts - Eco-friendly Kit"),
                new Label("• 500 pts - Smart Device"),
                new Label("• 1000 pts - Premium Membership")
        );

        Button redeemButton = new Button("Redeem Points");
        redeemButton.setStyle("-fx-background-color: #FF8C00; -fx-text-fill: white;");

        redeemButton.setOnAction(e -> {
            if (userPoints >= 100) {
                int newPoints = userPoints - 100;
                updateUserPoints(newPoints);
                showAlert("Success", "Reward redeemed! $10 Gift Card awarded.");
                logActivity("Redeemed 100 points for gift card");
                rewardsStage.close();
            } else {
                showAlert("Error", "Not enough points. Minimum 100 points required.");
            }
        });

        rewardsBox.getChildren().addAll(pointsLabel, rewardsLabel, rewardsList, redeemButton);

        Scene rewardsScene = new Scene(rewardsBox, 300, 250);
        rewardsStage.setScene(rewardsScene);
        rewardsStage.show();
    }

    private void exportUserData() {
        try {
            String exportFile = DATA_DIR + currentUser + "_export_" +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".txt";

            try (PrintWriter writer = new PrintWriter(new FileWriter(exportFile))) {
                writer.println("E-Waste Management System - Data Export");
                writer.println("User: " + currentUser);
                writer.println("Export Date: " + LocalDateTime.now());
                writer.println("Points: " + userPoints);
                writer.println("\n=== PICKUP HISTORY ===");

                List<String> history = getPickupHistory();
                for (String record : history) {
                    writer.println(record);
                }
            }

            showAlert("Export Successful", "Data exported to: " + exportFile);
            logActivity("Exported user data to " + exportFile);

        } catch (IOException e) {
            showAlert("Export Failed", "Error exporting data: " + e.getMessage());
        }
    }

    private int getUserUpcomingPickups() {
        // Simple implementation - count pending pickups
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(PICKUPS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 8 && parts[1].equals(currentUser) && "PENDING".equals(parts[6])) {
                    count++;
                }
            }
        } catch (IOException e) {
            // File might not exist yet
        }
        return count;
    }

    private VBox createStatCard(String emoji, String title, String value) {
        Label emojiLabel = new Label(emoji);
        emojiLabel.setStyle("-fx-font-size: 24;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 14; -fx-text-fill: white; -fx-font-weight: bold;");

        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 28; -fx-text-fill: white; -fx-font-weight: bold;");

        VBox card = new VBox(8, emojiLabel, titleLabel, valueLabel);
        card.setStyle("-fx-background-color: #4682B4; -fx-padding: 20; -fx-background-radius: 12; -fx-alignment: center;");
        card.setPrefSize(150, 120);

        return card;
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}