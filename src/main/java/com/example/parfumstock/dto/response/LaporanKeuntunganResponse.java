package com.example.parfumstock.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LaporanKeuntunganResponse {
    private BigDecimal totalPenjualan;
    private BigDecimal totalModal;
    private BigDecimal totalProfit;
}
