package com.chatapp.realtime_chat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chatapp.realtime_chat.config.JwtService;
import com.chatapp.realtime_chat.entity.User;
import com.chatapp.realtime_chat.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    
    @Autowired
    private JwtService jwtService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // ✅ REGISTER
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.register(user);
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        String result = userService.login(user);

        if (result.equals("SUCCESS")) {
            return jwtService.generateToken(user.getUsername());

        } else if (result.equals("INVALID")) {
            return "Invalid password";

        } else {
            return "User not found";
        }
    }
}