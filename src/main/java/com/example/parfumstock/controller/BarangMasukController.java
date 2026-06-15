package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.BarangMasukRequest;
import com.example.parfumstock.dto.response.BarangMasukResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.BarangMasukService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/barang-masuk")
@RequiredArgsConstructor
public class BarangMasukController {

    private final BarangMasukService barangMasukService;

    @PostMapping
    public ResponseEntity<WebResponse<BarangMasukResponse>> create(
            @Valid @RequestBody BarangMasukRequest request) {
        BarangMasukResponse data = barangMasukService.create(request);
        return ResponseEntity.ok(WebResponse.<BarangMasukResponse>builder()
                .success(true)
                .message("Data berhasil disimpan")
                .data(data)
                .build());
    }

    @GetMapping
    public ResponseEntity<WebResponse<Page<BarangMasukResponse>>> getAll(Pageable pageable) {
        Page<BarangMasukResponse> data = barangMasukService.getAll(pageable);
        return ResponseEntity.ok(WebResponse.<Page<BarangMasukResponse>>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebResponse<BarangMasukResponse>> getById(@PathVariable Long id) {
        BarangMasukResponse data = barangMasukService.getById(id);
        return ResponseEntity.ok(WebResponse.<BarangMasukResponse>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<Void>> delete(@PathVariable Long id) {
        barangMasukService.delete(id);
        return ResponseEntity.ok(WebResponse.<Void>builder()
                .success(true)
                .message("Data berhasil dihapus")
                .build());
    }
}
