package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.BarangMasukRequest;
import com.example.parfumstock.dto.response.BarangMasukResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BarangMasukService {
    BarangMasukResponse create(BarangMasukRequest request);
    BarangMasukResponse getById(Long id);
    Page<BarangMasukResponse> getAll(Pageable pageable);
    void delete(Long id);
}
