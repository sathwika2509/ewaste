package com.ewaste.model;

public class User {
    private String userId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private int rewardPoints;

    public User(String userId, String name, String email, String phone, String address) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.rewardPoints = 0;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getRewardPoints() { return rewardPoints; }
    public void addRewardPoints(int points) { this.rewardPoints += points; }

    @Override
    public String toString() {
        return String.format("User{ID: %s, Name: %s, Points: %d}", userId, name, rewardPoints);
    }
}