package com.example.parfumstock.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProdukResponse {
    private Long id;
    private String kodeProduk;
    private String namaProduk;
    private BigDecimal hargaBeli;
    private BigDecimal hargaJual;
    private Integer stok;
    private Integer stokMinimum;
    private AromaResponse aroma;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
