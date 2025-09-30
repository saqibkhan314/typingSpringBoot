package com.example.demo.service;



import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.models.TypingStatus;

@Service
public class TypingService {
    private final SimpMessagingTemplate messagingTemplate;

    public TypingService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void sendTypingStatus(String conversationId, TypingStatus status) {
        messagingTemplate.convertAndSend(
            "/topic/typing/" + conversationId, 
            status
        );
    }
}
