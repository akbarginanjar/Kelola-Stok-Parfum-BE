package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.KualitasBibitRequest;
import com.example.parfumstock.dto.response.KualitasBibitResponse;
import com.example.parfumstock.entity.KualitasBibit;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.KualitasBibitRepository;
import com.example.parfumstock.service.KualitasBibitService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class KualitasBibitServiceImpl implements KualitasBibitService {

    private final KualitasBibitRepository kualitasBibitRepository;

    @Override
    @Transactional
    public KualitasBibitResponse create(KualitasBibitRequest request) {
        KualitasBibit kualitasBibit = KualitasBibit.builder()
                .nama(request.getNama())
                .build();
        kualitasBibit = kualitasBibitRepository.save(kualitasBibit);
        return mapToResponse(kualitasBibit);
    }

    @Override
    @Transactional(readOnly = true)
    public KualitasBibitResponse getById(Long id) {
        KualitasBibit kualitasBibit = kualitasBibitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kualitas bibit tidak ditemukan dengan ID: " + id));
        return mapToResponse(kualitasBibit);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<KualitasBibitResponse> getAll(Pageable pageable) {
        return kualitasBibitRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    @Transactional
    public KualitasBibitResponse update(Long id, KualitasBibitRequest request) {
        KualitasBibit kualitasBibit = kualitasBibitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Kualitas bibit tidak ditemukan dengan ID: " + id));
        
        kualitasBibit.setNama(request.getNama());
        kualitasBibit = kualitasBibitRepository.save(kualitasBibit);
        
        return mapToResponse(kualitasBibit);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!kualitasBibitRepository.existsById(id)) {
            throw new ResourceNotFoundException("Kualitas bibit tidak ditemukan dengan ID: " + id);
        }
        kualitasBibitRepository.deleteById(id);
    }

    private KualitasBibitResponse mapToResponse(KualitasBibit kualitasBibit) {
        return KualitasBibitResponse.builder()
                .id(kualitasBibit.getId())
                .nama(kualitasBibit.getNama())
                .createdAt(kualitasBibit.getCreatedAt())
                .updatedAt(kualitasBibit.getUpdatedAt())
                .build();
    }
}
