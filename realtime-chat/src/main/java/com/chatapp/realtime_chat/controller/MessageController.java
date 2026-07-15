package com.chatapp.realtime_chat.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.chatapp.realtime_chat.entity.Message;
import com.chatapp.realtime_chat.repository.MessageRepository;



@RestController
@RequestMapping("/messages")
@CrossOrigin("*")
public class MessageController {


    private final MessageRepository repository;



    public MessageController(
            MessageRepository repository) {

        this.repository = repository;
    }




    // ==========================
    // Load chat history
    // ==========================

    @GetMapping("/{user1}/{user2}")
    public List<Message> getChat(
            @PathVariable String user1,
            @PathVariable String user2) {


        return repository
                .findBySenderAndReceiverOrReceiverAndSender(
                        user1,
                        user2
                );
    }





    // ==========================
    // Get unread count
    // ==========================

    @GetMapping("/unread/{username}")
    public long getUnreadCount(
            @PathVariable String username) {


        return repository
                .countByReceiverAndReadFalse(username);

    }




    
    @GetMapping("/unread/{receiver}/{sender}")
    public long getUnreadCount(
            @PathVariable String receiver,
            @PathVariable String sender) {


        return repository
                .countByReceiverAndSenderAndReadFalse(
                        receiver,
                        sender
                );

    }

    // ==========================
    // Mark messages as read
    // ==========================

    @PutMapping("/read/{sender}/{receiver}")
    public void markMessagesRead(
            @PathVariable String sender,
            @PathVariable String receiver) {


        List<Message> messages =
                repository.findBySenderAndReceiverAndReadFalse(
                        sender,
                        receiver
                );


        messages.forEach(message -> {

            message.setRead(true);

        });


        repository.saveAll(messages);


    }


}