package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.LoginRequest;
import com.example.parfumstock.dto.request.ProfileRequest;
import com.example.parfumstock.dto.response.LoginResponse;
import com.example.parfumstock.dto.response.ProfileResponse;
import com.example.parfumstock.entity.Admin;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.AdminRepository;
import com.example.parfumstock.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;

    @Override
    @Transactional
    public LoginResponse login(LoginRequest request) {
        Admin admin = adminRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Username atau password salah"));

        // Plain text password check (use BCrypt in production)
        if (!admin.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Username atau password salah");
        }

        // Generate token
        String token = UUID.randomUUID().toString();
        admin.setToken(token);
        admin.setTokenExpiredAt(LocalDateTime.now().plusHours(24));
        adminRepository.save(admin);

        return LoginResponse.builder()
                .token(token)
                .build();
    }

    @Override
    @Transactional
    public void logout(String token) {
        Admin admin = adminRepository.findByToken(token)
                .orElseThrow(() -> new ResourceNotFoundException("Token tidak valid"));
        admin.setToken(null);
        admin.setTokenExpiredAt(null);
        adminRepository.save(admin);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfileResponse getProfile(String token) {
        Admin admin = adminRepository.findByToken(token)
                .orElseThrow(() -> new ResourceNotFoundException("Token tidak valid"));
        return mapToProfile(admin);
    }

    @Override
    @Transactional
    public ProfileResponse updateProfile(String token, ProfileRequest request) {
        Admin admin = adminRepository.findByToken(token)
                .orElseThrow(() -> new ResourceNotFoundException("Token tidak valid"));

        if (request.getNama() != null && !request.getNama().isBlank()) {
            admin.setNama(request.getNama());
        }
        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            admin.setEmail(request.getEmail());
        }
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            admin.setPassword(request.getPassword());
        }

        adminRepository.save(admin);
        return mapToProfile(admin);
    }

    private ProfileResponse mapToProfile(Admin admin) {
        return ProfileResponse.builder()
                .id(admin.getId())
                .username(admin.getUsername())
                .nama(admin.getNama())
                .email(admin.getEmail())
                .build();
    }
}
