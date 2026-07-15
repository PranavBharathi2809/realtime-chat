package com.chatapp.realtime_chat.controller;

import java.security.Principal;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.chatapp.realtime_chat.entity.Message;
import com.chatapp.realtime_chat.repository.MessageRepository;

@Controller
public class ChatController {

	  private final SimpMessagingTemplate messagingTemplate;

	    private final MessageRepository messageRepository;


	    public ChatController(
	            SimpMessagingTemplate messagingTemplate,
	            MessageRepository messageRepository) {

	        this.messagingTemplate = messagingTemplate;
	        this.messageRepository = messageRepository;
	    }

    @MessageMapping("/sendMessage")
    public void send(
            Message message,
            Principal principal) {


        if(principal == null){
            System.out.println("❌ Principal NULL");
            return;
        }


        String sender = principal.getName();


        System.out.println(
            "📩 From: " + sender
        );


        message.setSender(sender);
        
        message.setRead(false);

        // SAVE TO DATABASE
        Message savedMessage =
                messageRepository.save(message);


        System.out.println(
            "Saved message id = "
            + savedMessage.getId()
        );
        
        messagingTemplate.convertAndSendToUser(
            message.getReceiver(),
            "/queue/messages",
            savedMessage
        );


        messagingTemplate.convertAndSendToUser(
            sender,
            "/queue/messages",
            savedMessage
        );
    }
}