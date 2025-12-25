package com.ewaste.model;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class PickupRequest {
    private String requestId;
    private User user;
    private List<WasteItem> wasteItems;
    private String status;
    private Date scheduledDate;
    private String pickupAddress;

    public PickupRequest(String requestId, User user, String pickupAddress) {
        this.requestId = requestId;
        this.user = user;
        this.pickupAddress = pickupAddress;
        this.wasteItems = new ArrayList<>();
        this.status = "PENDING";
        this.scheduledDate = new Date();
    }

    public void schedulePickup(Date date) {
        if ("PENDING".equals(status)) {
            this.status = "SCHEDULED";
            this.scheduledDate = date;
        }
    }

    public void completePickup() {
        this.status = "COMPLETED";
    }

    public void addWasteItem(WasteItem item) {
        wasteItems.add(item);
    }

    public int calculateTotalPoints() {
        int total = 0;
        for (WasteItem item : wasteItems) {
            total += item.calculatePoints();
        }
        return total;
    }

    public String getRequestId() { return requestId; }
    public User getUser() { return user; }
    public List<WasteItem> getWasteItems() { return wasteItems; }
    public String getStatus() { return status; }
    public Date getScheduledDate() { return scheduledDate; }
    public String getPickupAddress() { return pickupAddress; }

    @Override
    public String toString() {
        return String.format("Pickup{ID: %s, User: %s, Status: %s, Items: %d}",
                requestId, user.getName(), status, wasteItems.size());
    }
}