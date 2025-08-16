package com.runtime.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class Notification {

    private String id;
    private String userId;        // Receiver user ID
    private String message;
    private boolean read;
    private LocalDateTime timestamp;

    public Notification() {
        // Needed for Firebase or Jackson deserialization
    }

    public Notification(String id, String userId, String message, boolean read, LocalDateTime timestamp) {
        this.id = id;
        this.userId = userId;
        this.message = message;
        this.read = read;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    // Mark as read
    public void markAsRead() {
        this.read = true;
    }

    // Format timestamp for display
    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return timestamp.format(formatter);
    }

    // Convert to Map for Firestore
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", id);
        map.put("userId", userId);
        map.put("message", message);
        map.put("read", read);
        map.put("timestamp", timestamp.toString()); // Store as ISO string
        return map;
    }

    // Static method to create Notification easily
    public static Notification create(String userId, String message) {
        return new Notification(
            null,
            userId,
            message,
            false,
            LocalDateTime.now()
        );
    }
}
