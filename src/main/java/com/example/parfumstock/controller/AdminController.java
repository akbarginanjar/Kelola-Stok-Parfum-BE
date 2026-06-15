package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.ProfileRequest;
import com.example.parfumstock.dto.response.ProfileResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.AdminService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/profile")
    public ResponseEntity<WebResponse<ProfileResponse>> getProfile(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        ProfileResponse data = adminService.getProfile(token);
        return ResponseEntity.ok(WebResponse.<ProfileResponse>builder()
                .success(true)
                .message("Data profil berhasil diambil")
                .data(data)
                .build());
    }

    @PutMapping("/profile")
    public ResponseEntity<WebResponse<ProfileResponse>> updateProfile(
            HttpServletRequest request,
            @RequestBody ProfileRequest profileRequest) {
        String token = request.getHeader("Authorization");
        ProfileResponse data = adminService.updateProfile(token, profileRequest);
        return ResponseEntity.ok(WebResponse.<ProfileResponse>builder()
                .success(true)
                .message("Profil berhasil diperbarui")
                .data(data)
                .build());
    }
}
