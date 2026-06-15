package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.AromaRequest;
import com.example.parfumstock.dto.response.AromaResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.AromaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aromas")
@RequiredArgsConstructor
public class AromaController {

    private final AromaService aromaService;

    @PostMapping
    public ResponseEntity<WebResponse<AromaResponse>> create(@Valid @RequestBody AromaRequest request) {
        AromaResponse data = aromaService.create(request);
        WebResponse<AromaResponse> response = WebResponse.<AromaResponse>builder()
                .success(true)
                .message("Data berhasil disimpan")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebResponse<AromaResponse>> getById(@PathVariable Long id) {
        AromaResponse data = aromaService.getById(id);
        WebResponse<AromaResponse> response = WebResponse.<AromaResponse>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<WebResponse<Page<AromaResponse>>> getAll(
            @RequestParam(required = false) String search,
            Pageable pageable) {
        Page<AromaResponse> data = aromaService.getAll(search, pageable);
        WebResponse<Page<AromaResponse>> response = WebResponse.<Page<AromaResponse>>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<AromaResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody AromaRequest request) {
        AromaResponse data = aromaService.update(id, request);
        WebResponse<AromaResponse> response = WebResponse.<AromaResponse>builder()
                .success(true)
                .message("Data berhasil diubah")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<Void>> delete(@PathVariable Long id) {
        aromaService.delete(id);
        WebResponse<Void> response = WebResponse.<Void>builder()
                .success(true)
                .message("Data berhasil dihapus")
                .build();
        return ResponseEntity.ok(response);
    }
}
