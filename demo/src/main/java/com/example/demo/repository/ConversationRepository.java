package com.example.demo.repository;

// import com.example.demo.model.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Conversation;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    Conversation findByUser1IdAndUser2Id(String user1Id, String user2Id);
}