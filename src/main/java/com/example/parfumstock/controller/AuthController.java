package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.LoginRequest;
import com.example.parfumstock.dto.response.LoginResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.AdminService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AdminService adminService;

    @PostMapping("/login")
    public ResponseEntity<WebResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse data = adminService.login(request);
        return ResponseEntity.ok(WebResponse.<LoginResponse>builder()
                .success(true)
                .message("Login berhasil")
                .data(data)
                .build());
    }

    @PostMapping("/logout")
    public ResponseEntity<WebResponse<Void>> logout(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        adminService.logout(token);
        return ResponseEntity.ok(WebResponse.<Void>builder()
                .success(true)
                .message("Logout berhasil")
                .build());
    }
}
