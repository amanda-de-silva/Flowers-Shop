package com.example.flowerssystem.service;

import com.example.flowerssystem.model.User;

public interface JwtService {
    String generateToken(User user);
    String extractUsername(String token);
    boolean validateToken(String token, String email);
}