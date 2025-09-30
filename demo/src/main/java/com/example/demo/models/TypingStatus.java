package com.example.demo.models;

public class TypingStatus {
    private String senderId;
    private String recipientId; // "typing" or "idle"

    private String status;
    
    // Constructors
    public TypingStatus() {}
    
    public TypingStatus(String senderId, String recipientId, String status) {
        this.senderId = senderId;
        this.recipientId = recipientId;
        
        this.status = status;
    }
    
    // Getters and Setters
    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }
    public String getRecipientId() { return recipientId; }
    public void setRecipientId(String recipientId) { this.recipientId = recipientId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
   
}