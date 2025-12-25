package com.ewaste.ui;

import com.ewaste.model.*;
import com.ewaste.service.*;
import java.util.*;

public class ConsoleUI {
    private UserService userService;
    private PickupService pickupService;
    private RewardService rewardService;
    private Scanner scanner;

    public ConsoleUI() {
        this.userService = new UserService();
        this.pickupService = new PickupService();
        this.rewardService = new RewardService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== E-Waste Management System ===");

        while (true) {
            showMainMenu();
            int choice = getIntInput("Choose option: ");

            switch (choice) {
                case 1:
                    schedulePickup();
                    break;
                case 2:
                    viewUserPickups();
                    break;
                case 3:
                    viewRewards();
                    break;
                case 4:
                    completePickup();
                    break;
                case 5:
                    System.out.println("Thank you for using E-Waste Management System!");
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Schedule E-Waste Pickup");
        System.out.println("2. View My Pickups");
        System.out.println("3. View My Rewards");
        System.out.println("4. Complete Pickup");
        System.out.println("5. Exit");
    }

    private void schedulePickup() {
        System.out.println("\n--- Schedule Pickup ---");

        User user = userService.findUserById("U001");
        System.out.println("User: " + user.getName());

        String address = getStringInput("Enter pickup address: ");
        PickupRequest pickup = pickupService.createPickup(user, address);

        boolean addingItems = true;
        while (addingItems) {
            System.out.println("\nAdd Waste Item:");
            System.out.println("1. Electronic Device");
            System.out.println("2. Battery");
            System.out.println("3. Finished adding items");

            int itemChoice = getIntInput("Choose item type: ");

            switch (itemChoice) {
                case 1:
                    addElectronicDevice(pickup);
                    break;
                case 2:
                    addBattery(pickup);
                    break;
                case 3:
                    addingItems = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        pickupService.schedulePickup(pickup, new Date());
        System.out.println("Pickup scheduled successfully! Request ID: " + pickup.getRequestId());
    }

    private void addElectronicDevice(PickupRequest pickup) {
        String name = getStringInput("Device name: ");
        double weight = getDoubleInput("Weight (kg): ");
        String type = getStringInput("Device type (phone/laptop/etc): ");

        ElectronicDevice device = new ElectronicDevice(
                "ITEM_" + System.currentTimeMillis(),
                name, weight, type
        );
        pickup.addWasteItem(device);
        System.out.println("Added: " + name);
    }

    private void addBattery(PickupRequest pickup) {
        String name = getStringInput("Battery type: ");
        double weight = getDoubleInput("Weight (kg): ");
        String chemistry = getStringInput("Chemistry (lithium/lead-acid/etc): ");

        Battery battery = new Battery(
                "ITEM_" + System.currentTimeMillis(),
                name, weight, chemistry
        );
        pickup.addWasteItem(battery);
        System.out.println("Added: " + name);
    }

    private void viewUserPickups() {
        User user = userService.findUserById("U001");
        List<PickupRequest> pickups = pickupService.getUserPickups(user);

        System.out.println("\n--- Your Pickup Requests ---");
        if (pickups.isEmpty()) {
            System.out.println("No pickup requests found.");
        } else {
            for (PickupRequest pickup : pickups) {
                System.out.println(pickup);
                System.out.println("  Address: " + pickup.getPickupAddress());
                System.out.println("  Scheduled: " + pickup.getScheduledDate());
                System.out.println("  Items: " + pickup.getWasteItems().size());
                System.out.println("  Estimated Points: " + pickup.calculateTotalPoints());
                System.out.println("---");
            }
        }
    }

    private void viewRewards() {
        User user = userService.findUserById("U001");
        rewardService.showUserRewards(user);
    }

    private void completePickup() {
        System.out.println("\n--- Complete Pickup ---");

        User user = userService.findUserById("U001");
        List<PickupRequest> pickups = pickupService.getUserPickups(user);

        if (!pickups.isEmpty()) {
            // Find a scheduled pickup to complete
            PickupRequest pickupToComplete = null;
            for (PickupRequest pickup : pickups) {
                if ("SCHEDULED".equals(pickup.getStatus())) {
                    pickupToComplete = pickup;
                    break;
                }
            }

            if (pickupToComplete != null) {
                pickupService.completePickup(pickupToComplete);
            } else {
                System.out.println("No scheduled pickups found to complete.");
            }
        } else {
            System.out.println("No pickups found.");
        }
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    private double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double value = scanner.nextDouble();
            scanner.nextLine(); // Clear buffer
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear invalid input
            return 0.0;
        }
    }
}