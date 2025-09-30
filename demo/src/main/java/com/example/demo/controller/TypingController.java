// package com.example.demo.controller;

// // import org.springframework.messaging.handler.annotation.DestinationVariable;
// // import org.springframework.messaging.handler.annotation.MessageMapping;
// // import org.springframework.messaging.handler.annotation.SendTo;
// // import org.springframework.web.bind.annotation.RestController;

// @RestController
// public class TypingController {

//     @MessageMapping("/typing/{conversationId}")
//     @SendTo("/topic/typing/{conversationId}")
//     public TypingStatus handleTyping(
//             @DestinationVariable String conversationId,
//             TypingStatus typingStatus) {
//         System.out.println("Typing update: " + typingStatus.getUserId() + 
//                          " is " + typingStatus.getStatus() + 
//                          " in chat " + conversationId);
//         return typingStatus;
//     }

//     public static class TypingStatus {
//         private String userId;
//         private String status; // "typing" or "idle"

//         // Getters and setters
//         public String getUserId() { return userId; }
//         public void setUserId(String userId) { this.userId = userId; }
//         public String getStatus() { return status; }
//         public void setStatus(String status) { this.status = status; }
//     }
// }





















package com.example.demo.controller;

import com.example.demo.models.TypingStatus;
import com.example.demo.models.UserStatus;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;

@RestController
public class TypingController {
    // private final TypingService typingService;
 private final SimpMessagingTemplate messagingTemplate;

    public TypingController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }    



    @MessageMapping("/status")
public void updateStatus(@Payload UserStatus status) {
    // Send to all users
    messagingTemplate.convertAndSend("/topic/status", status);
}





@MessageMapping("/typing")
public void typing(@Payload TypingStatus typingStatus) throws JsonProcessingException {
    

    System.out.println("Received typing status from: " + typingStatus.getSenderId());
    System.out.println("Sending to recipient: " + typingStatus.getRecipientId());
    System.out.println("Status: " + typingStatus.getStatus());


    

    
      messagingTemplate.convertAndSend("/topic/typing", typingStatus);
 System.out.println("Broadcasting typing status to /topic/typing");
    System.out.println("Full payload: " + 
            new ObjectMapper().writeValueAsString(typingStatus));
}

}