package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.BarangKeluarRequest;
import com.example.parfumstock.dto.response.BarangKeluarResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BarangKeluarService {
    BarangKeluarResponse create(BarangKeluarRequest request);
    BarangKeluarResponse getById(Long id);
    Page<BarangKeluarResponse> getAll(Pageable pageable);
    void delete(Long id);
}
