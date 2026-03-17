package com.example.jwtauth.controller;

import com.example.jwtauth.dto.MessageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PublicController {

    @GetMapping("/")
    public MessageResponse home() {
        return new MessageResponse("JWT Auth API is running. Use /api/auth/login and /api/protected.");
    }
}
