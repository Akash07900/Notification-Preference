package com.example.notify.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.notify.entity.Notification;
import com.example.notify.enums.Channel;
import com.example.notify.enums.Status;
import com.example.notify.enums.Type;
import com.example.notify.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    // Send notification
    // POST http://localhost:8080/api/notifications/send/1?message=Hello&type=ALERT&channel=EMAIL
    @PostMapping("/send/{userId}")
    public ResponseEntity<?> sendNotification(
            @PathVariable Long userId,
            @RequestParam String message,
            @RequestParam Type type,
            @RequestParam Channel channel) {
        try {
            Notification notification = notificationService.send(
                    userId, message, type, channel);
            return new ResponseEntity<>(notification, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Get all notifications
    // GET http://localhost:8080/api/notifications
    @GetMapping
    public ResponseEntity<?> getAllNotifications() {
        try {
            List<Notification> notifications = notificationService.getAll();
            if (notifications.isEmpty()) {
                return new ResponseEntity<>("No notifications found", HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(notifications, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get notifications by user
    // GET http://localhost:8080/api/notifications/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getNotificationsByUser(@PathVariable Long userId) {
        try {
            List<Notification> notifications = notificationService.getByUser(userId);
            if (notifications.isEmpty()) {
                return new ResponseEntity<>("No notifications found for user: " + userId, HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(notifications, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Get notifications by status
    // GET http://localhost:8080/api/notifications/status/SENT
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getNotificationsByStatus(@PathVariable Status status) {
        try {
            List<Notification> notifications = notificationService.getByStatus(status);
            if (notifications.isEmpty()) {
                return new ResponseEntity<>("No notifications found with status: " + status, HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(notifications, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Get notifications by type
    // GET http://localhost:8080/api/notifications/type/ALERT
    @GetMapping("/type/{type}")
    public ResponseEntity<?> getNotificationsByType(@PathVariable Type type) {
        try {
            List<Notification> notifications = notificationService.getByType(type);
            if (notifications.isEmpty()) {
                return new ResponseEntity<>("No notifications found with type: " + type, HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(notifications, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Delete notification by id
    // DELETE http://localhost:8080/api/notifications/1
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNotification(@PathVariable Long id) {
        try {
            notificationService.deleteNotification(id);
            return new ResponseEntity<>("Notification deleted successfully", HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}