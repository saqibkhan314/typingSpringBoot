package com.example.demo.models;

public class UserStatus {
  private String userId;
    private String status; // "online", "offline"

     public UserStatus() {}

    public UserStatus(String userId, String status) {
        this.userId = userId;
        
        this.status = status;
    }
    
    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
     public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
