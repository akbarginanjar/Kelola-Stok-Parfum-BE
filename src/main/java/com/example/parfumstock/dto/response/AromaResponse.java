package com.example.parfumstock.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AromaResponse {
    private Long id;
    private String namaAroma;
    private String kategori;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
