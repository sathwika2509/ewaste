package com.ewaste.model;

public class Battery extends WasteItem {
    private String chemistryType;

    public Battery(String itemId, String name, double weight, String chemistryType) {
        super(itemId, name, weight, "BATTERIES");
        this.chemistryType = chemistryType;
    }

    @Override
    public int calculatePoints() {
        return (int) (getWeight() * 100);
    }

    @Override
    public String getDisposalInstructions() {
        return "Tape terminals and store in non-conductive container";
    }
}