package com.example.notify.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.notify.entity.NotificationPreference;
import com.example.notify.service.PreferenceService;

@RestController
@RequestMapping("/api/preferences")
public class PreferenceController {

    @Autowired
    private PreferenceService preferenceService;

    // Create preference
    // POST http://localhost:8080/api/preferences/1?emailEnabled=true&smsEnabled=true&pushEnabled=false
    @PostMapping("/{userId}")
    public ResponseEntity<?> createPreference(
            @PathVariable Long userId,
            @RequestParam boolean emailEnabled,
            @RequestParam boolean smsEnabled,
            @RequestParam boolean pushEnabled) {
        try {
            NotificationPreference pref = preferenceService.createPreference(
                    userId, emailEnabled, smsEnabled, pushEnabled);
            return new ResponseEntity<>(pref, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Get preference by user id
    // GET http://localhost:8080/api/preferences/1
    @GetMapping("/{userId}")
    public ResponseEntity<?> getPreferenceByUser(@PathVariable Long userId) {
        try {
            NotificationPreference pref = preferenceService.getByUser(userId);
            return new ResponseEntity<>(pref, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Update preference
    // PUT http://localhost:8080/api/preferences/1?emailEnabled=true&smsEnabled=false&pushEnabled=true
    @PutMapping("/{userId}")
    public ResponseEntity<?> updatePreference(
            @PathVariable Long userId,
            @RequestParam boolean emailEnabled,
            @RequestParam boolean smsEnabled,
            @RequestParam boolean pushEnabled) {
        try {
            NotificationPreference pref = preferenceService.updatePreference(
                    userId, emailEnabled, smsEnabled, pushEnabled);
            return new ResponseEntity<>(pref, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Delete preference
    // DELETE http://localhost:8080/api/preferences/1
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deletePreference(@PathVariable Long userId) {
        try {
            preferenceService.deletePreference(userId);
            return new ResponseEntity<>("Preference deleted successfully", HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
