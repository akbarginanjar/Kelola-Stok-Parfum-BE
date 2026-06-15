package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.ProdukRequest;
import com.example.parfumstock.dto.response.ProdukResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProdukService {
    ProdukResponse create(ProdukRequest request);
    ProdukResponse getById(Long id);
    Page<ProdukResponse> getAll(String search, Pageable pageable);
    ProdukResponse update(Long id, ProdukRequest request);
    void delete(Long id);
}
