package com.ewaste.model;

public abstract class WasteItem {
    private String itemId;
    private String name;
    private double weight;
    private String category;

    public WasteItem(String itemId, String name, double weight, String category) {
        this.itemId = itemId;
        this.name = name;
        this.weight = weight;
        this.category = category;
    }

    public abstract int calculatePoints();
    public abstract String getDisposalInstructions();

    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public double getWeight() { return weight; }
    public String getCategory() { return category; }
}