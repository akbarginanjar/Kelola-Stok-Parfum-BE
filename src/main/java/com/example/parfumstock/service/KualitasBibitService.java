package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.KualitasBibitRequest;
import com.example.parfumstock.dto.response.KualitasBibitResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface KualitasBibitService {
    KualitasBibitResponse create(KualitasBibitRequest request);
    KualitasBibitResponse getById(Long id);
    Page<KualitasBibitResponse> getAll(Pageable pageable);
    KualitasBibitResponse update(Long id, KualitasBibitRequest request);
    void delete(Long id);
}
