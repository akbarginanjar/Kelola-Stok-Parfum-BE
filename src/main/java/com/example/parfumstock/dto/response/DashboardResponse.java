package com.example.parfumstock.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {
    private Long totalProduk;
    private Long totalSupplier;
    private Long totalStok;
    private Long totalBarangMasuk;
    private Long totalBarangKeluar;
    private BigDecimal totalNilaiPersediaan;
}
