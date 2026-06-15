package com.example.parfumstock.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LaporanBarangMasukResponse {
    private List<BarangMasukResponse> daftarTransaksi;
    private Integer totalQty;
    private BigDecimal totalNominal;
}
