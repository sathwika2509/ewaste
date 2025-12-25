package com.ewaste.service;

import com.ewaste.model.*;

public class RewardService {

    public void awardPointsForPickup(PickupRequest pickup) {
        int totalPoints = pickup.calculateTotalPoints();
        User user = pickup.getUser();
        user.addRewardPoints(totalPoints);
        System.out.println("Awarded " + totalPoints + " points to " + user.getName());
    }

    public void showUserRewards(User user) {
        System.out.println("=== Reward Summary for " + user.getName() + " ===");
        System.out.println("Total Points: " + user.getRewardPoints());
        System.out.println("Available Vouchers:");

        if (user.getRewardPoints() >= 1000) {
            System.out.println("- ₹100 Shopping Voucher (1000 points)");
        }
        if (user.getRewardPoints() >= 500) {
            System.out.println("- Eco-friendly Kit (500 points)");
        }
        if (user.getRewardPoints() >= 200) {
            System.out.println("- Plant Sapling (200 points)");
        }
    }
}