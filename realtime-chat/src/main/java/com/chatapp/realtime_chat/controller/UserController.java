package com.chatapp.realtime_chat.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chatapp.realtime_chat.entity.User;
import com.chatapp.realtime_chat.entity.UserResponse;
import com.chatapp.realtime_chat.repository.UserRepository;


@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {


    private final UserRepository userRepository;


    public UserController(UserRepository userRepository){
        this.userRepository = userRepository;
    }



    @GetMapping
    public List<UserResponse> getUsers(){

        return userRepository.findAll()
                .stream()
                .map(user ->
                    new UserResponse(
                        user.getUsername(),
                        user.getStatus()
                    )
                )
                .toList();

    }

}