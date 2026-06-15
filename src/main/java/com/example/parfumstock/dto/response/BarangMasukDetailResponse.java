package com.example.parfumstock.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BarangMasukDetailResponse {
    private Long id;
    private Long produkId;
    private String kodeProduk;
    private String namaProduk;
    private Integer qty;
    private BigDecimal hargaBeli;
    private BigDecimal subtotal;
}
