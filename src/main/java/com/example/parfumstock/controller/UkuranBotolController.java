package com.example.parfumstock.controller;

import com.example.parfumstock.dto.request.UkuranBotolRequest;
import com.example.parfumstock.dto.response.UkuranBotolResponse;
import com.example.parfumstock.dto.response.WebResponse;
import com.example.parfumstock.service.UkuranBotolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ukuran-botol")
@RequiredArgsConstructor
public class UkuranBotolController {

    private final UkuranBotolService ukuranBotolService;

    @PostMapping
    public ResponseEntity<WebResponse<UkuranBotolResponse>> create(@Valid @RequestBody UkuranBotolRequest request) {
        UkuranBotolResponse data = ukuranBotolService.create(request);
        WebResponse<UkuranBotolResponse> response = WebResponse.<UkuranBotolResponse>builder()
                .success(true)
                .message("Data berhasil disimpan")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebResponse<UkuranBotolResponse>> getById(@PathVariable Long id) {
        UkuranBotolResponse data = ukuranBotolService.getById(id);
        WebResponse<UkuranBotolResponse> response = WebResponse.<UkuranBotolResponse>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<WebResponse<Page<UkuranBotolResponse>>> getAll(Pageable pageable) {
        Page<UkuranBotolResponse> data = ukuranBotolService.getAll(pageable);
        WebResponse<Page<UkuranBotolResponse>> response = WebResponse.<Page<UkuranBotolResponse>>builder()
                .success(true)
                .message("Data berhasil diambil")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebResponse<UkuranBotolResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UkuranBotolRequest request) {
        UkuranBotolResponse data = ukuranBotolService.update(id, request);
        WebResponse<UkuranBotolResponse> response = WebResponse.<UkuranBotolResponse>builder()
                .success(true)
                .message("Data berhasil diubah")
                .data(data)
                .build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<WebResponse<Void>> delete(@PathVariable Long id) {
        ukuranBotolService.delete(id);
        WebResponse<Void> response = WebResponse.<Void>builder()
                .success(true)
                .message("Data berhasil dihapus")
                .build();
        return ResponseEntity.ok(response);
    }
}
