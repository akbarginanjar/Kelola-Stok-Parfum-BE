package com.example.parfumstock.service;

import com.example.parfumstock.dto.response.LaporanBarangMasukResponse;
import com.example.parfumstock.dto.response.LaporanBarangKeluarResponse;
import com.example.parfumstock.dto.response.LaporanStokResponse;
import com.example.parfumstock.dto.response.LaporanKeuntunganResponse;

import java.time.LocalDate;
import java.util.List;

public interface LaporanService {
    LaporanBarangMasukResponse getLaporanBarangMasuk(LocalDate startDate, LocalDate endDate);
    LaporanBarangKeluarResponse getLaporanBarangKeluar(LocalDate startDate, LocalDate endDate);
    List<LaporanStokResponse> getLaporanStok(Boolean lowStockOnly);
    LaporanKeuntunganResponse getLaporanKeuntungan(LocalDate startDate, LocalDate endDate);
}
