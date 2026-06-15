package com.example.parfumstock.controller;

import com.example.parfumstock.dto.response.*;
import com.example.parfumstock.service.LaporanService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class LaporanController {

    private final LaporanService laporanService;

    @GetMapping("/barang-masuk")
    public ResponseEntity<WebResponse<LaporanBarangMasukResponse>> getLaporanBarangMasuk(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        LaporanBarangMasukResponse data = laporanService.getLaporanBarangMasuk(startDate, endDate);
        WebResponse<LaporanBarangMasukResponse> response = WebResponse.<LaporanBarangMasukResponse>builder()
                .success(true)
                .message("Laporan barang masuk berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/barang-keluar")
    public ResponseEntity<WebResponse<LaporanBarangKeluarResponse>> getLaporanBarangKeluar(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        LaporanBarangKeluarResponse data = laporanService.getLaporanBarangKeluar(startDate, endDate);
        WebResponse<LaporanBarangKeluarResponse> response = WebResponse.<LaporanBarangKeluarResponse>builder()
                .success(true)
                .message("Laporan barang keluar berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/stok")
    public ResponseEntity<WebResponse<List<LaporanStokResponse>>> getLaporanStok(
            @RequestParam(required = false) Boolean lowStockOnly) {

        List<LaporanStokResponse> data = laporanService.getLaporanStok(lowStockOnly);
        WebResponse<List<LaporanStokResponse>> response = WebResponse.<List<LaporanStokResponse>>builder()
                .success(true)
                .message("Laporan stok berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/keuntungan")
    public ResponseEntity<WebResponse<LaporanKeuntunganResponse>> getLaporanKeuntungan(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        LaporanKeuntunganResponse data = laporanService.getLaporanKeuntungan(startDate, endDate);
        WebResponse<LaporanKeuntunganResponse> response = WebResponse.<LaporanKeuntunganResponse>builder()
                .success(true)
                .message("Laporan keuntungan berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }
}
