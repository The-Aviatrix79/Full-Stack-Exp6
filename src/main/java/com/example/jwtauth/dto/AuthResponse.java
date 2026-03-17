package com.example.jwtauth.dto;

public class AuthResponse {

    private final String token;
    private final String type;
    private final long expiresInSeconds;

    public AuthResponse(String token, String type, long expiresInSeconds) {
        this.token = token;
        this.type = type;
        this.expiresInSeconds = expiresInSeconds;
    }

    public String getToken() {
        return token;
    }

    public String getType() {
        return type;
    }

    public long getExpiresInSeconds() {
        return expiresInSeconds;
    }
}
