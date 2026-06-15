package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.AromaRequest;
import com.example.parfumstock.dto.response.AromaResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AromaService {
    AromaResponse create(AromaRequest request);
    AromaResponse getById(Long id);
    Page<AromaResponse> getAll(String search, Pageable pageable);
    AromaResponse update(Long id, AromaRequest request);
    void delete(Long id);
}
