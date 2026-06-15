package com.example.parfumstock.controller;

import com.example.parfumstock.dto.response.DashboardResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<WebResponse<DashboardResponse>> getDashboard() {
        DashboardResponse data = dashboardService.getDashboardSummary();
        WebResponse<DashboardResponse> response = WebResponse.<DashboardResponse>builder()
                .success(true)
                .message("Dashboard berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }
}
