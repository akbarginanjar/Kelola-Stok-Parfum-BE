package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.BarangKeluarRequest;
import com.example.parfumstock.dto.response.BarangKeluarResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.BarangKeluarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/barang-keluar")
@RequiredArgsConstructor
public class BarangKeluarController {

    private final BarangKeluarService barangKeluarService;

    @PostMapping
    public ResponseEntity<WebResponse<BarangKeluarResponse>> create(
            @Valid @RequestBody BarangKeluarRequest request) {
        BarangKeluarResponse data = barangKeluarService.create(request);
        return ResponseEntity.ok(WebResponse.<BarangKeluarResponse>builder()
                .success(true)
                .message("Data berhasil disimpan")
                .data(data)
                .build());
    }

    @GetMapping
    public ResponseEntity<WebResponse<Page<BarangKeluarResponse>>> getAll(Pageable pageable) {
        Page<BarangKeluarResponse> data = barangKeluarService.getAll(pageable);
        return ResponseEntity.ok(WebResponse.<Page<BarangKeluarResponse>>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebResponse<BarangKeluarResponse>> getById(@PathVariable Long id) {
        BarangKeluarResponse data = barangKeluarService.getById(id);
        return ResponseEntity.ok(WebResponse.<BarangKeluarResponse>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<Void>> delete(@PathVariable Long id) {
        barangKeluarService.delete(id);
        return ResponseEntity.ok(WebResponse.<Void>builder()
                .success(true)
                .message("Data berhasil dihapus")
                .build());
    }
}
