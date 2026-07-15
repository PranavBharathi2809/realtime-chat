package com.chatapp.realtime_chat.service;

import org.springframework.stereotype.Service;
import com.chatapp.realtime_chat.entity.User;
import com.chatapp.realtime_chat.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    // 🔐 REGISTER
    public String register(User user) {

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return "Username already exists";
        }

        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);

        return "User registered successfully";
    }

    // 🔐 LOGIN
    public String login(User user) {

        System.out.println("Received username = " + user.getUsername());

        User existingUser = userRepository.findByUsername(user.getUsername())
                .orElse(null);

        System.out.println("Existing user = " + existingUser);

        if (existingUser == null) {
            return "User not found";
        }

        boolean matches = encoder.matches(user.getPassword(), existingUser.getPassword());

        System.out.println("Password matches = " + matches);

        if (matches) {
            return "SUCCESS";
        }

        return "INVALID";
    }
}