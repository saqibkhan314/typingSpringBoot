package com.example.demo.repository;


// import com.example.demo.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.Message;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByConversationId(Long conversationId);
}