package com.example.smartbus.repository;

import com.example.smartbus.model.User;
import com.example.smartbus.model.ModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// UserRepository.java
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}