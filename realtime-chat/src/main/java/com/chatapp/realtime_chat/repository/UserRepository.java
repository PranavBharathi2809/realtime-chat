package com.chatapp.realtime_chat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chatapp.realtime_chat.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}