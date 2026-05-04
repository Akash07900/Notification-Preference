package com.example.notify.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.notify.entity.User;
import com.example.notify.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    // Create user
    public User createUser(User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new RuntimeException("Email cannot be empty");
        }
        return userRepo.save(user);
    }

    // Get all users
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // Get user by id
    public User getUserById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    // Get user by email
    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }

    // Update user
    public User updateUser(Long id, User updatedUser) {
        User existing = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));

        existing.setName(updatedUser.getName());
        existing.setEmail(updatedUser.getEmail());

        return userRepo.save(existing);
    }

    // Delete user
    public void deleteUser(Long id) {
        User existing = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));

        userRepo.delete(existing);
    }
}