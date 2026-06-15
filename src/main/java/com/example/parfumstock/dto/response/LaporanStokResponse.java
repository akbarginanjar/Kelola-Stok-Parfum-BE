package com.example.parfumstock.dto.response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LaporanStokResponse {
    private String kodeProduk;
    private String namaProduk;
    private String aroma;
    private String ukuran;
    private String kualitas;
    private Integer stokSaatIni;
    private Integer stokMinimum;
    private Boolean stokMenipis;
}
