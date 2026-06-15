package com.example.parfumstock.interceptor;

import com.example.parfumstock.entity.Admin;
import com.example.parfumstock.repository.AdminRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    private final AdminRepository adminRepository;
    private final ObjectMapper objectMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");

        if (token == null || token.isBlank()) {
            sendUnauthorized(response, "Token tidak ditemukan. Silakan login terlebih dahulu.");
            return false;
        }

        Optional<Admin> adminOpt = adminRepository.findByToken(token);
        if (adminOpt.isEmpty()) {
            sendUnauthorized(response, "Token tidak valid atau sudah expired.");
            return false;
        }

        Admin admin = adminOpt.get();
        if (admin.getTokenExpiredAt() != null && admin.getTokenExpiredAt().isBefore(LocalDateTime.now())) {
            // Clear expired token
            admin.setToken(null);
            admin.setTokenExpiredAt(null);
            adminRepository.save(admin);
            sendUnauthorized(response, "Sesi telah berakhir. Silakan login kembali.");
            return false;
        }

        // Store admin in request attribute for downstream use
        request.setAttribute("admin", admin);
        return true;
    }

    private void sendUnauthorized(HttpServletResponse response, String message) throws Exception {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        String body = objectMapper.writeValueAsString(Map.of(
                "success", false,
                "message", message,
                "data", (Object) null
        ));
        response.getWriter().write(body);
    }
}
