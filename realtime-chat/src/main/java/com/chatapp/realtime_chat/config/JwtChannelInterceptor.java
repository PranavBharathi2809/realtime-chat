package com.chatapp.realtime_chat.config;


import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.stereotype.Component;

import com.chatapp.realtime_chat.repository.UserRepository;



@Component
public class JwtChannelInterceptor implements ChannelInterceptor {


    @Autowired
    private JwtService jwtService;


    @Autowired
    private UserRepository userRepository;



    @Override
    public Message<?> preSend(
            Message<?> message,
            MessageChannel channel) {


        StompHeaderAccessor accessor =
                StompHeaderAccessor.getAccessor(
                        message,
                        StompHeaderAccessor.class
                );


        if(accessor == null){
            return message;
        }



        // ==========================
        // CONNECT
        // ==========================

        if(StompCommand.CONNECT.equals(
                accessor.getCommand())) {



            String authHeader =
                    accessor.getFirstNativeHeader(
                            "Authorization"
                    );


            System.out.println(
                    "AUTH HEADER = " + authHeader
            );



            if(authHeader != null &&
                    authHeader.startsWith("Bearer ")) {



                String token =
                        authHeader.substring(7);



                String username =
                        jwtService.extractUsername(token);



                System.out.println(
                        "✅ USER = " + username
                );



                Principal principal =
                        () -> username;



                accessor.setUser(principal);



                // store username in websocket session

                accessor.getSessionAttributes()
                        .put(
                          "username",
                          username
                        );




                // UPDATE ONLINE STATUS

                userRepository
                .findByUsername(username)
                .ifPresent(user -> {


                    user.setStatus(
                            "ONLINE"
                    );


                    userRepository.save(user);


                });



                System.out.println(
                    "✅ Principal set = "
                    + accessor.getUser().getName()
                );

            }

        }






        // ==========================
        // SEND MESSAGE
        // ==========================


        if(StompCommand.SEND.equals(
                accessor.getCommand())) {



            Principal principal =
                    accessor.getUser();



            if(principal != null) {


                System.out.println(
                    "📩 Message from = "
                    + principal.getName()
                );


            }
            else {


                System.out.println(
                    "❌ Principal NULL during SEND"
                );


            }

        }



        return message;

    }






    // ==========================
    // DISCONNECT
    // ==========================


    @Override
    public void postSend(
            Message<?> message,
            MessageChannel channel,
            boolean sent) {



        StompHeaderAccessor accessor =
                StompHeaderAccessor.getAccessor(
                        message,
                        StompHeaderAccessor.class
                );



        if(accessor == null){
            return;
        }




        if(StompCommand.DISCONNECT.equals(
                accessor.getCommand())) {



            String username =
                    null;



            if(accessor.getSessionAttributes()
                    != null) {


                username =
                (String)
                accessor
                .getSessionAttributes()
                .get("username");

            }





            if(username != null) {


                userRepository
                .findByUsername(username)
                .ifPresent(user -> {



                    user.setStatus(
                            "OFFLINE"
                    );


                    userRepository.save(user);



                });



                System.out.println(
                    "🔴 USER OFFLINE = "
                    + username
                );


            }


        }


    }



}