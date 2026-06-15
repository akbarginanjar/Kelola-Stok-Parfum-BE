package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.KualitasBibitRequest;
import com.example.parfumstock.dto.response.KualitasBibitResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.KualitasBibitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kualitas-bibit")
@RequiredArgsConstructor
public class KualitasBibitController {

    private final KualitasBibitService kualitasBibitService;

    @PostMapping
    public ResponseEntity<WebResponse<KualitasBibitResponse>> create(@Valid @RequestBody KualitasBibitRequest request) {
        KualitasBibitResponse data = kualitasBibitService.create(request);
        WebResponse<KualitasBibitResponse> response = WebResponse.<KualitasBibitResponse>builder()
                .success(true)
                .message("Data berhasil disimpan")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebResponse<KualitasBibitResponse>> getById(@PathVariable Long id) {
        KualitasBibitResponse data = kualitasBibitService.getById(id);
        WebResponse<KualitasBibitResponse> response = WebResponse.<KualitasBibitResponse>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<WebResponse<Page<KualitasBibitResponse>>> getAll(Pageable pageable) {
        Page<KualitasBibitResponse> data = kualitasBibitService.getAll(pageable);
        WebResponse<Page<KualitasBibitResponse>> response = WebResponse.<Page<KualitasBibitResponse>>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<KualitasBibitResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody KualitasBibitRequest request) {
        KualitasBibitResponse data = kualitasBibitService.update(id, request);
        WebResponse<KualitasBibitResponse> response = WebResponse.<KualitasBibitResponse>builder()
                .success(true)
                .message("Data berhasil diubah")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<Void>> delete(@PathVariable Long id) {
        kualitasBibitService.delete(id);
        WebResponse<Void> response = WebResponse.<Void>builder()
                .success(true)
                .message("Data berhasil dihapus")
                .build();
        return ResponseEntity.ok(response);
    }
}
