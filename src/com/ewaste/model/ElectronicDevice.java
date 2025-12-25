package com.ewaste.model;

public class ElectronicDevice extends WasteItem {
    private String deviceType;

    public ElectronicDevice(String itemId, String name, double weight, String deviceType) {
        super(itemId, name, weight, "ELECTRONICS");
        this.deviceType = deviceType;
    }

    @Override
    public int calculatePoints() {
        return (int) (getWeight() * 50);
    }

    @Override
    public String getDisposalInstructions() {
        return "Remove batteries and wipe personal data before disposal";
    }
}