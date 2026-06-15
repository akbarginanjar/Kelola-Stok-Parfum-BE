package com.example.parfumstock.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KualitasBibitResponse {
    private Long id;
    private String nama;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
