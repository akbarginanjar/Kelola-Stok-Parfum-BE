package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.AromaRequest;
import com.example.parfumstock.dto.response.AromaResponse;
import com.example.parfumstock.entity.Aroma;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.AromaRepository;
import com.example.parfumstock.service.AromaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AromaServiceImpl implements AromaService {

    private final AromaRepository aromaRepository;

    @Override
    @Transactional
    public AromaResponse create(AromaRequest request) {
        Aroma aroma = Aroma.builder()
                .namaAroma(request.getNamaAroma())
                .kategori(request.getKategori())
                .build();
        aroma = aromaRepository.save(aroma);
        return mapToResponse(aroma);
    }

    @Override
    @Transactional(readOnly = true)
    public AromaResponse getById(Long id) {
        Aroma aroma = aromaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aroma tidak ditemukan dengan ID: " + id));
        return mapToResponse(aroma);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AromaResponse> getAll(String search, Pageable pageable) {
        Page<Aroma> aromaPage;
        if (search != null && !search.trim().isEmpty()) {
            aromaPage = aromaRepository.findByNamaAromaContainingIgnoreCase(search, pageable);
        } else {
            aromaPage = aromaRepository.findAll(pageable);
        }
        return aromaPage.map(this::mapToResponse);
    }

    @Override
    @Transactional
    public AromaResponse update(Long id, AromaRequest request) {
        Aroma aroma = aromaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aroma tidak ditemukan dengan ID: " + id));
        
        aroma.setNamaAroma(request.getNamaAroma());
        aroma.setKategori(request.getKategori());
        aroma = aromaRepository.save(aroma);
        
        return mapToResponse(aroma);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!aromaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aroma tidak ditemukan dengan ID: " + id);
        }
        aromaRepository.deleteById(id);
    }

    private AromaResponse mapToResponse(Aroma aroma) {
        return AromaResponse.builder()
                .id(aroma.getId())
                .namaAroma(aroma.getNamaAroma())
                .kategori(aroma.getKategori())
                .createdAt(aroma.getCreatedAt())
                .updatedAt(aroma.getUpdatedAt())
                .build();
    }
}
