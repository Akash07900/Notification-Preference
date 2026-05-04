package com.example.notify.entity;

import java.time.LocalDateTime;



import lombok.*;
import com.example.notify.enums.Channel;
import com.example.notify.enums.Status;
import com.example.notify.enums.Type;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "notifications")
public class Notification {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	 @ManyToOne
	 @JoinColumn(name = "user_id")
	    private User user;

	    private String message;

	    @Enumerated(EnumType.STRING)
	    private Type type;

	    @Enumerated(EnumType.STRING)
	    private Channel channel;

	    @Enumerated(EnumType.STRING)
	    private Status status;

	    private LocalDateTime timestamp;
	    
	 // Getters
	    public Long getId() { return id; }
	    public User getUser() { return user; }
	    public String getMessage() { return message; }
	    public Type getType() { return type; }
	    public Channel getChannel() { return channel; }
	    public Status getStatus() { return status; }
	    public LocalDateTime getTimestamp() { return timestamp; }

	    // Setters
	    public void setId(Long id) { this.id = id; }
	    public void setUser(User user) { this.user = user; }
	    public void setMessage(String message) { this.message = message; }
	    public void setType(Type type) { this.type = type; }
	    public void setChannel(Channel channel) { this.channel = channel; }
	    public void setStatus(Status status) { this.status = status; }
	    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
