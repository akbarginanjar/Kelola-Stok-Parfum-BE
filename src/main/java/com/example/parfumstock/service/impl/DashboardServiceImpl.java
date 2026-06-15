package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.response.DashboardResponse;
import com.example.parfumstock.repository.BarangKeluarRepository;
import com.example.parfumstock.repository.BarangMasukRepository;
import com.example.parfumstock.repository.ProdukRepository;
import com.example.parfumstock.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ProdukRepository produkRepository;
    private final BarangMasukRepository barangMasukRepository;
    private final BarangKeluarRepository barangKeluarRepository;

    @Override
    @Transactional(readOnly = true)
    public DashboardResponse getDashboardSummary() {
        return DashboardResponse.builder()
                .totalProduk(produkRepository.count())
                .totalSupplier(0L)
                .totalStok(produkRepository.sumTotalStok())
                .totalBarangMasuk(barangMasukRepository.sumTotalQty())
                .totalBarangKeluar(barangKeluarRepository.sumTotalQty())
                .totalNilaiPersediaan(produkRepository.sumTotalNilaiPersediaan())
                .build();
    }
}
