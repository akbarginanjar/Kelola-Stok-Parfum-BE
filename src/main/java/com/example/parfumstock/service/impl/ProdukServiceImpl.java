package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.ProdukRequest;
import com.example.parfumstock.dto.response.*;
import com.example.parfumstock.entity.*;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.*;
import com.example.parfumstock.service.ProdukService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProdukServiceImpl implements ProdukService {

    private final ProdukRepository produkRepository;
    private final AromaRepository aromaRepository;

    @Override
    @Transactional
    public ProdukResponse create(ProdukRequest request) {
        Aroma aroma = aromaRepository.findById(request.getAromaId())
                .orElseThrow(() -> new ResourceNotFoundException("Aroma tidak ditemukan dengan ID: " + request.getAromaId()));

        // Auto-generate kode_produk
        String kodeProduk = "PRD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Produk produk = Produk.builder()
                .kodeProduk(kodeProduk)
                .namaProduk(request.getNamaProduk() != null && !request.getNamaProduk().isBlank() ? request.getNamaProduk() : aroma.getNamaAroma())
                .hargaBeliDefault(request.getHargaBeli())
                .hargaJualDefault(request.getHargaJual())
                .stok(request.getStokAwal())
                .stokMinimum(request.getStokMinimum() != null ? request.getStokMinimum() : 5)
                .aroma(aroma)
                .build();

        produk = produkRepository.save(produk);
        return mapToResponse(produk);
    }

    @Override
    @Transactional(readOnly = true)
    public ProdukResponse getById(Long id) {
        Produk produk = produkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produk tidak ditemukan dengan ID: " + id));
        return mapToResponse(produk);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProdukResponse> getAll(String search, Pageable pageable) {
        Page<Produk> produkPage;
        if (search != null && !search.trim().isEmpty()) {
            produkPage = produkRepository.findByNamaProdukContainingIgnoreCase(search, pageable);
        } else {
            produkPage = produkRepository.findAll(pageable);
        }
        return produkPage.map(this::mapToResponse);
    }

    @Override
    @Transactional
    public ProdukResponse update(Long id, ProdukRequest request) {
        Produk produk = produkRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produk tidak ditemukan dengan ID: " + id));

        Aroma aroma = aromaRepository.findById(request.getAromaId())
                .orElseThrow(() -> new ResourceNotFoundException("Aroma tidak ditemukan dengan ID: " + request.getAromaId()));

        produk.setNamaProduk(request.getNamaProduk() != null && !request.getNamaProduk().isBlank() ? request.getNamaProduk() : aroma.getNamaAroma());
        produk.setHargaBeliDefault(request.getHargaBeli());
        produk.setHargaJualDefault(request.getHargaJual());
        produk.setStok(request.getStokAwal());
        if (request.getStokMinimum() != null) {
            produk.setStokMinimum(request.getStokMinimum());
        }
        produk.setAroma(aroma);

        produk = produkRepository.save(produk);
        return mapToResponse(produk);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!produkRepository.existsById(id)) {
            throw new ResourceNotFoundException("Produk tidak ditemukan dengan ID: " + id);
        }
        produkRepository.deleteById(id);
    }

    private ProdukResponse mapToResponse(Produk produk) {
        AromaResponse aromaResp = null;
        if (produk.getAroma() != null) {
            aromaResp = AromaResponse.builder()
                    .id(produk.getAroma().getId())
                    .namaAroma(produk.getAroma().getNamaAroma())
                    .createdAt(produk.getAroma().getCreatedAt())
                    .updatedAt(produk.getAroma().getUpdatedAt())
                    .build();
        }

        return ProdukResponse.builder()
                .id(produk.getId())
                .kodeProduk(produk.getKodeProduk())
                .namaProduk(produk.getNamaProduk())
                .hargaBeli(produk.getHargaBeliDefault())
                .hargaJual(produk.getHargaJualDefault())
                .stok(produk.getStok())
                .stokMinimum(produk.getStokMinimum())
                .aroma(aromaResp)
                .createdAt(produk.getCreatedAt())
                .updatedAt(produk.getUpdatedAt())
                .build();
    }
}
