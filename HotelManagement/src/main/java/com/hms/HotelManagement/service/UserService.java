package com.hms.HotelManagement.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.hms.HotelManagement.dto.LoginRequest;
import com.hms.HotelManagement.dto.RegisterRequest;
import com.hms.HotelManagement.entity.User;
import com.hms.HotelManagement.repository.*;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }
    
    // ✅ REGISTER USER
    public User register(RegisterRequest request) {

        // check user name
        if (repo.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        // check email
        if (repo.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUserId(UUID.randomUUID().toString());
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword()); // plain for now
        user.setRole(User.Role.valueOf(request.getRole()));
        user.setStatus("ACTIVE");

        return repo.save(user);
    }
    
    public User login(LoginRequest request) {

        User user = repo.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }
}

