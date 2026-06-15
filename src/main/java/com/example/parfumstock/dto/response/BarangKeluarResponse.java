package com.example.parfumstock.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BarangKeluarResponse {
    private Long id;
    private String nomorTransaksi;
    private LocalDate tanggal;
    private Integer totalItem;
    private Integer totalQty;
    private BigDecimal totalHarga;
    private List<BarangKeluarDetailResponse> details;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
