package com.ewaste.service;

import com.ewaste.model.User;
import java.util.*;

public class UserService {
    private Map<String, User> users;

    public UserService() {
        this.users = new HashMap<>();
        initializeSampleData();
    }

    private void initializeSampleData() {
        registerUser("U001", "John Doe", "john@email.com", "1234567890", "123 Main St");
        registerUser("U002", "Jane Smith", "jane@email.com", "0987654321", "456 Oak Ave");
    }

    public User registerUser(String userId, String name, String email, String phone, String address) {
        User user = new User(userId, name, email, phone, address);
        users.put(userId, user);
        return user;
    }

    public User findUserById(String userId) {
        return users.get(userId);
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
}