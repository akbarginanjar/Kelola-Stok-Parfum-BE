package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.SupplierRequest;
import com.example.parfumstock.dto.response.SupplierResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SupplierService {
    SupplierResponse create(SupplierRequest request);
    SupplierResponse getById(Long id);
    Page<SupplierResponse> getAll(String search, Pageable pageable);
    SupplierResponse update(Long id, SupplierRequest request);
    void delete(Long id);
}
