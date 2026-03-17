package com.example.jwtauth.controller;

import com.example.jwtauth.dto.MessageResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProtectedController {

    @GetMapping("/protected")
    public Map<String, String> protectedRoute(Authentication authentication) {
        return Map.of(
            "message", "You accessed a protected route.",
            "username", authentication.getName()
        );
    }

    @GetMapping("/health")
    public MessageResponse health() {
        return new MessageResponse("Service is running");
    }
}
