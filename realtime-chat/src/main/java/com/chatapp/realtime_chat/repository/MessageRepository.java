package com.chatapp.realtime_chat.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.chatapp.realtime_chat.entity.Message;



public interface MessageRepository extends JpaRepository<Message, Long> {



    // ==========================
    // Load chat history
    // ==========================

    @Query("""
            SELECT m FROM Message m
            WHERE 
            (m.sender = :user1 AND m.receiver = :user2)
            OR
            (m.sender = :user2 AND m.receiver = :user1)
            ORDER BY m.id ASC
            """)
    List<Message> findBySenderAndReceiverOrReceiverAndSender(
            String user1,
            String user2
    );





    // ==========================
    // Count unread messages
    // ==========================

    long countByReceiverAndReadFalse(
            String receiver
    );

    long countByReceiverAndSenderAndReadFalse(
            String receiver,
            String sender
    );



    // ==========================
    // Find unread messages from specific user
    // ==========================

    List<Message> findBySenderAndReceiverAndReadFalse(
            String sender,
            String receiver
    );





    // ==========================
    // Find messages to mark as read
    // ==========================

    List<Message> findBySenderAndReceiver(
            String sender,
            String receiver
    );



}