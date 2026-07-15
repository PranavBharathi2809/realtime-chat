package com.chatapp.realtime_chat.config;
import java.util.Collections;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;

import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class WebSocketAuthInterceptor implements ChannelInterceptor {

    private final JwtService jwtService;

    public WebSocketAuthInterceptor(JwtService jwtService){
        this.jwtService = jwtService;
    }


    @Override
    public Message<?> preSend(
        Message<?> message,
        MessageChannel channel
    ){

        StompHeaderAccessor accessor =
            MessageHeaderAccessor.getAccessor(
                message,
                StompHeaderAccessor.class
            );


        if(accessor != null &&
           StompCommand.CONNECT.equals(accessor.getCommand())){


            String header =
              accessor.getFirstNativeHeader("Authorization");


            System.out.println(
              "STOMP TOKEN = "+header
            );


            if(header != null && header.startsWith("Bearer ")){

                String token =
                    header.substring(7);


                String username =
                    jwtService.extractUsername(token);


                UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                        username,
                        null,
                        Collections.emptyList()
                    );


                accessor.setUser(auth);
            }
        }


        return message;
    }
}