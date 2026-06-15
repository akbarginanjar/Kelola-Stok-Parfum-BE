package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.ProdukRequest;
import com.example.parfumstock.dto.response.ProdukResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.ProdukService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/produk")
@RequiredArgsConstructor
public class ProdukController {

    private final ProdukService produkService;

    @PostMapping
    public ResponseEntity<WebResponse<ProdukResponse>> create(@Valid @RequestBody ProdukRequest request) {
        ProdukResponse data = produkService.create(request);
        WebResponse<ProdukResponse> response = WebResponse.<ProdukResponse>builder()
                .success(true)
                .message("Data berhasil disimpan")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebResponse<ProdukResponse>> getById(@PathVariable Long id) {
        ProdukResponse data = produkService.getById(id);
        WebResponse<ProdukResponse> response = WebResponse.<ProdukResponse>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<WebResponse<Page<ProdukResponse>>> getAll(
            @RequestParam(required = false) String search,
            Pageable pageable) {
        Page<ProdukResponse> data = produkService.getAll(search, pageable);
        WebResponse<Page<ProdukResponse>> response = WebResponse.<Page<ProdukResponse>>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<ProdukResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody ProdukRequest request) {
        ProdukResponse data = produkService.update(id, request);
        WebResponse<ProdukResponse> response = WebResponse.<ProdukResponse>builder()
                .success(true)
                .message("Data berhasil diubah")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<Void>> delete(@PathVariable Long id) {
        produkService.delete(id);
        WebResponse<Void> response = WebResponse.<Void>builder()
                .success(true)
                .message("Data berhasil dihapus")
                .build();
        return ResponseEntity.ok(response);
    }
}
