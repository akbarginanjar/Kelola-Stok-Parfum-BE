package com.example.parfumstock.service;

import com.example.parfumstock.dto.request.UkuranBotolRequest;
import com.example.parfumstock.dto.response.UkuranBotolResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UkuranBotolService {
    UkuranBotolResponse create(UkuranBotolRequest request);
    UkuranBotolResponse getById(Long id);
    Page<UkuranBotolResponse> getAll(Pageable pageable);
    UkuranBotolResponse update(Long id, UkuranBotolRequest request);
    void delete(Long id);
}
