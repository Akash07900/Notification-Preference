package com.example.notify.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.notify.entity.Notification;
import com.example.notify.entity.NotificationPreference;
import com.example.notify.entity.User;
import com.example.notify.enums.Channel;
import com.example.notify.enums.Status;
import com.example.notify.enums.Type;
import com.example.notify.repository.NotificationRepository;
import com.example.notify.repository.PreferenceRepository;
import com.example.notify.repository.UserRepository;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PreferenceRepository prefRepo;

    // Send notification
    public Notification send(Long userId, String message, Type type, Channel channel) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        NotificationPreference pref = prefRepo.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Preference not found for user: " + userId));

        boolean enabled = false;

        switch (channel) {
            case EMAIL:
                enabled = pref.isEmailEnabled();
                break;
            case SMS:
                enabled = pref.isSmsEnabled();
                break;
            case PUSH:
                enabled = pref.isPushEnabled();
                break;
        }

        Notification notification = new Notification();
        notification.setUser(user);
        notification.setMessage(message);
        notification.setType(type);
        notification.setChannel(channel);
        notification.setTimestamp(LocalDateTime.now());

        if (enabled) {
            notification.setStatus(Status.SENT);
        } else {
            notification.setStatus(Status.FAILED);
        }

        return notificationRepo.save(notification);
    }

    // Get all notifications
    public List<Notification> getAll() {
        return notificationRepo.findAll();
    }

    // Get by user
    public List<Notification> getByUser(Long userId) {
        userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        return notificationRepo.findByUserId(userId);
    }

    // Get by status
    public List<Notification> getByStatus(Status status) {
        if (status == null) {
            throw new RuntimeException("Status cannot be null");
        }
        return notificationRepo.findByStatus(status);
    }

    // Get by type
    public List<Notification> getByType(Type type) {
        if (type == null) {
            throw new RuntimeException("Type cannot be null");
        }
        return notificationRepo.findByType(type);
    }

    // Delete notification by id   ← FIX: added correct deleteNotification method
    public void deleteNotification(Long id) {
        Notification notification = notificationRepo.findById(id)  // ← findById from JpaRepository
                .orElseThrow(() -> new RuntimeException("Notification not found: " + id));
        notificationRepo.delete(notification);                      // ← delete the found object
    }
}