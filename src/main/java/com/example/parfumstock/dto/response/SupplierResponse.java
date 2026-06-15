package com.example.parfumstock.dto.response;

import com.example.parfumstock.entity.StatusSupplier;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplierResponse {
    private Long id;
    private String namaSupplier;
    private String nomorHp;
    private String email;
    private StatusSupplier status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
