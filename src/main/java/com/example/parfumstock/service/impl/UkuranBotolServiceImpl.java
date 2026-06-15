package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.UkuranBotolRequest;
import com.example.parfumstock.dto.response.UkuranBotolResponse;
import com.example.parfumstock.entity.UkuranBotol;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.UkuranBotolRepository;
import com.example.parfumstock.service.UkuranBotolService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UkuranBotolServiceImpl implements UkuranBotolService {

    private final UkuranBotolRepository ukuranBotolRepository;

    @Override
    @Transactional
    public UkuranBotolResponse create(UkuranBotolRequest request) {
        UkuranBotol ukuranBotol = UkuranBotol.builder()
                .ukuran(request.getUkuran())
                .build();
        ukuranBotol = ukuranBotolRepository.save(ukuranBotol);
        return mapToResponse(ukuranBotol);
    }

    @Override
    @Transactional(readOnly = true)
    public UkuranBotolResponse getById(Long id) {
        UkuranBotol ukuranBotol = ukuranBotolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ukuran botol tidak ditemukan dengan ID: " + id));
        return mapToResponse(ukuranBotol);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UkuranBotolResponse> getAll(Pageable pageable) {
        return ukuranBotolRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    @Transactional
    public UkuranBotolResponse update(Long id, UkuranBotolRequest request) {
        UkuranBotol ukuranBotol = ukuranBotolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ukuran botol tidak ditemukan dengan ID: " + id));
        
        ukuranBotol.setUkuran(request.getUkuran());
        ukuranBotol = ukuranBotolRepository.save(ukuranBotol);
        
        return mapToResponse(ukuranBotol);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!ukuranBotolRepository.existsById(id)) {
            throw new ResourceNotFoundException("Ukuran botol tidak ditemukan dengan ID: " + id);
        }
        ukuranBotolRepository.deleteById(id);
    }

    private UkuranBotolResponse mapToResponse(UkuranBotol ukuranBotol) {
        return UkuranBotolResponse.builder()
                .id(ukuranBotol.getId())
                .ukuran(ukuranBotol.getUkuran())
                .createdAt(ukuranBotol.getCreatedAt())
                .updatedAt(ukuranBotol.getUpdatedAt())
                .build();
    }
}
