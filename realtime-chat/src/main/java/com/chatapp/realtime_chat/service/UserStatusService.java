package com.chatapp.realtime_chat.service;


import org.springframework.stereotype.Service;

import com.chatapp.realtime_chat.repository.UserRepository;


@Service
public class UserStatusService {


    private final UserRepository userRepository;


    public UserStatusService(UserRepository userRepository){
        this.userRepository=userRepository;
    }



    public void updateStatus(
            String username,
            String status
    ){

        userRepository.findByUsername(username)
        .ifPresent(user -> {

            user.setStatus(status);

            userRepository.save(user);

            System.out.println(
              username+" -> "+status
            );

        });

    }

}