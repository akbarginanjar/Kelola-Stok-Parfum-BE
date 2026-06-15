package com.example.parfumstock.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UkuranBotolResponse {
    private Long id;
    private String ukuran;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
