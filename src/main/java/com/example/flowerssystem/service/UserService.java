package com.example.flowerssystem.service;

import com.example.flowerssystem.dto.RegisterRequest;
import com.example.flowerssystem.dto.LoginResponse;
import com.example.flowerssystem.dto.UserProfileResponse;
import com.example.flowerssystem.model.LoginRequest;
import com.example.flowerssystem.model.User;

import java.util.List;

public interface UserService {
    User registerUser(RegisterRequest registerRequest);
    LoginResponse loginUser(LoginRequest loginRequest);
    UserProfileResponse getUserProfile(String email);
    UserProfileResponse updateUserProfile(String email, RegisterRequest updateRequest);
    User findByEmail(String email);
    boolean existsByEmail(String email);
    void deleteUser(String email);
    List<User> getAllUsers();
}