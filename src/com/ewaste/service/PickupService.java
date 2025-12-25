package com.ewaste.service;

import com.ewaste.model.*;
import java.util.*;

public class PickupService {
    private List<PickupRequest> allPickups;
    private RewardService rewardService;

    public PickupService() {
        this.allPickups = new ArrayList<>();
        this.rewardService = new RewardService();
    }

    public PickupRequest createPickup(User user, String address) {
        String requestId = "REQ_" + System.currentTimeMillis();
        PickupRequest pickup = new PickupRequest(requestId, user, address);
        allPickups.add(pickup);
        return pickup;
    }

    public void schedulePickup(PickupRequest pickup, Date scheduleDate) {
        pickup.schedulePickup(scheduleDate);
        System.out.println("Pickup scheduled for: " + scheduleDate);
    }

    public void completePickup(PickupRequest pickup) {
        pickup.completePickup();
        rewardService.awardPointsForPickup(pickup);
        System.out.println("Pickup completed successfully!");
    }

    public List<PickupRequest> getUserPickups(User user) {
        List<PickupRequest> userPickups = new ArrayList<>();
        for (PickupRequest pickup : allPickups) {
            if (pickup.getUser().getUserId().equals(user.getUserId())) {
                userPickups.add(pickup);
            }
        }
        return userPickups;
    }
}