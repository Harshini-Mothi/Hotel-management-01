package com.hms.HotelManagement.controller;

import org.springframework.web.bind.annotation.*;

import com.hms.HotelManagement.dto.*;
import com.hms.HotelManagement.entity.*;
import com.hms.HotelManagement.service.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        return service.login(request);
    }
    
    // ✅ REGISTER
    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }
}
