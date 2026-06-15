package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.LoginRequest;
import com.example.parfumstock.dto.request.ProfileRequest;
import com.example.parfumstock.dto.response.LoginResponse;
import com.example.parfumstock.dto.response.ProfileResponse;

public interface AdminService {
    LoginResponse login(LoginRequest request);
    void logout(String token);
    ProfileResponse getProfile(String token);
    ProfileResponse updateProfile(String token, ProfileRequest request);
}
