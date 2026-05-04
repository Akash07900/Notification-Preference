package com.example.notify.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.notify.entity.NotificationPreference;
import com.example.notify.entity.User;
import com.example.notify.repository.PreferenceRepository;
import com.example.notify.repository.UserRepository;

@Service
public class PreferenceService {

    @Autowired
    private PreferenceRepository prefRepo;

    @Autowired
    private UserRepository userRepo;

    // Create preference
    public NotificationPreference createPreference(Long userId, boolean emailEnabled,
                                                    boolean smsEnabled, boolean pushEnabled) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if preference already exists for this user
        if (prefRepo.findByUserId(userId).isPresent()) {
            throw new RuntimeException("Preference already exists for this user");
        }

        NotificationPreference pref = new NotificationPreference();
        pref.setUser(user);
        pref.setEmailEnabled(emailEnabled);
        pref.setSmsEnabled(smsEnabled);
        pref.setPushEnabled(pushEnabled);

        return prefRepo.save(pref);
    }

    // Get preference by user
    public NotificationPreference getByUser(Long userId) {
        return prefRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Preference not found for user: " + userId));
    }

    // Update preference
    public NotificationPreference updatePreference(Long userId, boolean emailEnabled,
                                                    boolean smsEnabled, boolean pushEnabled) {

        NotificationPreference pref = prefRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Preference not found for user: " + userId));

        pref.setEmailEnabled(emailEnabled);
        pref.setSmsEnabled(smsEnabled);
        pref.setPushEnabled(pushEnabled);

        return prefRepo.save(pref);
    }

    // Delete preference
    public void deletePreference(Long userId) {

        NotificationPreference pref = prefRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Preference not found for user: " + userId));

        prefRepo.delete(pref);
    }
}