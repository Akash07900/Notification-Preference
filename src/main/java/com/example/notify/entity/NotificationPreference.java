package com.example.notify.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "notification_preferences")
public class NotificationPreference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;                    // ← field must be User object

    @Column(name = "email_enabled")
    private boolean emailEnabled;         // ← must be boolean, not Boolean

    @Column(name = "sms_enabled")
    private boolean smsEnabled;           // ← must be boolean, not Boolean

    @Column(name = "push_enabled")
    private boolean pushEnabled;          // ← must be boolean, not Boolean

    // Getters
    public Long getId() { return id; }

    public User getUser() { return user; }

    public boolean isEmailEnabled() { return emailEnabled; }

    public boolean isSmsEnabled() { return smsEnabled; }

    public boolean isPushEnabled() { return pushEnabled; }

    // Setters
    public void setId(Long id) { this.id = id; }

    public void setUser(User user) { this.user = user; }          // ← setUser()

    public void setEmailEnabled(boolean emailEnabled) {           // ← setEmailEnabled()
        this.emailEnabled = emailEnabled;
    }

    public void setSmsEnabled(boolean smsEnabled) {               // ← setSmsEnabled()
        this.smsEnabled = smsEnabled;
    }

    public void setPushEnabled(boolean pushEnabled) {             // ← setPushEnabled()
        this.pushEnabled = pushEnabled;
    }
}