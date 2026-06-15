package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.response.*;
import com.example.parfumstock.entity.*;
import com.example.parfumstock.repository.BarangKeluarRepository;
import com.example.parfumstock.repository.BarangMasukRepository;
import com.example.parfumstock.repository.ProdukRepository;
import com.example.parfumstock.service.LaporanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LaporanServiceImpl implements LaporanService {

    private final BarangMasukRepository barangMasukRepository;
    private final BarangKeluarRepository barangKeluarRepository;
    private final ProdukRepository produkRepository;

    @Override
    @Transactional(readOnly = true)
    public LaporanBarangMasukResponse getLaporanBarangMasuk(LocalDate startDate, LocalDate endDate) {
        List<BarangMasuk> list = barangMasukRepository.findByTanggalBetweenOrderByTanggalAsc(startDate, endDate);

        List<BarangMasukResponse> responses = list.stream()
                .map(this::mapToBarangMasukResponse)
                .collect(Collectors.toList());

        int totalQty = list.stream().mapToInt(BarangMasuk::getTotalQty).sum();
        BigDecimal totalNominal = list.stream()
                .map(BarangMasuk::getTotalHarga)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return LaporanBarangMasukResponse.builder()
                .daftarTransaksi(responses)
                .totalQty(totalQty)
                .totalNominal(totalNominal)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public LaporanBarangKeluarResponse getLaporanBarangKeluar(LocalDate startDate, LocalDate endDate) {
        List<BarangKeluar> list = barangKeluarRepository.findByTanggalBetweenOrderByTanggalAsc(startDate, endDate);

        List<BarangKeluarResponse> responses = list.stream()
                .map(this::mapToBarangKeluarResponse)
                .collect(Collectors.toList());

        int totalQty = list.stream().mapToInt(BarangKeluar::getTotalQty).sum();
        BigDecimal totalNominal = list.stream()
                .map(BarangKeluar::getTotalHarga)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return LaporanBarangKeluarResponse.builder()
                .daftarTransaksi(responses)
                .totalQty(totalQty)
                .totalNominal(totalNominal)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<LaporanStokResponse> getLaporanStok(Boolean lowStockOnly) {
        List<Produk> allProducts = produkRepository.findAll();

        List<LaporanStokResponse> list = allProducts.stream()
                .map(p -> LaporanStokResponse.builder()
                        .kodeProduk(p.getKodeProduk())
                        .namaProduk(p.getNamaProduk())
                        .aroma(p.getAroma() != null ? p.getAroma().getNamaAroma() : "-")
                        .ukuran("-")
                        .kualitas("-")
                        .stokSaatIni(p.getStok())
                        .stokMinimum(p.getStokMinimum())
                        .stokMenipis(p.getStok() <= p.getStokMinimum())
                        .build())
                .collect(Collectors.toList());

        if (Boolean.TRUE.equals(lowStockOnly)) {
            return list.stream()
                    .filter(LaporanStokResponse::getStokMenipis)
                    .collect(Collectors.toList());
        }

        return list;
    }

    @Override
    @Transactional(readOnly = true)
    public LaporanKeuntunganResponse getLaporanKeuntungan(LocalDate startDate, LocalDate endDate) {
        List<BarangKeluar> list = barangKeluarRepository.findByTanggalBetweenOrderByTanggalAsc(startDate, endDate);

        BigDecimal totalPenjualan = BigDecimal.ZERO;
        BigDecimal totalModal = BigDecimal.ZERO;

        for (BarangKeluar bk : list) {
            for (BarangKeluarDetail det : bk.getDetails()) {
                BigDecimal sellingPrice = det.getHargaJual();
                BigDecimal costPrice = det.getProduk().getHargaBeliDefault();
                int qty = det.getQty();

                totalPenjualan = totalPenjualan.add(sellingPrice.multiply(BigDecimal.valueOf(qty)));
                totalModal = totalModal.add(costPrice.multiply(BigDecimal.valueOf(qty)));
            }
        }

        BigDecimal totalProfit = totalPenjualan.subtract(totalModal);

        return LaporanKeuntunganResponse.builder()
                .totalPenjualan(totalPenjualan)
                .totalModal(totalModal)
                .totalProfit(totalProfit)
                .build();
    }

    private BarangMasukResponse mapToBarangMasukResponse(BarangMasuk bm) {
        List<BarangMasukDetailResponse> detailResponses = new ArrayList<>();
        if (bm.getDetails() != null) {
            for (BarangMasukDetail det : bm.getDetails()) {
                detailResponses.add(BarangMasukDetailResponse.builder()
                        .id(det.getId())
                        .produkId(det.getProduk().getId())
                        .kodeProduk(det.getProduk().getKodeProduk())
                        .namaProduk(det.getProduk().getNamaProduk())
                        .qty(det.getQty())
                        .hargaBeli(det.getHargaBeli())
                        .subtotal(det.getSubtotal())
                        .build());
            }
        }

        return BarangMasukResponse.builder()
                .id(bm.getId())
                .nomorTransaksi(bm.getNomorTransaksi())
                .tanggal(bm.getTanggal())
                .totalItem(bm.getTotalItem())
                .totalQty(bm.getTotalQty())
                .totalHarga(bm.getTotalHarga())
                .details(detailResponses)
                .createdAt(bm.getCreatedAt())
                .updatedAt(bm.getUpdatedAt())
                .build();
    }

    private BarangKeluarResponse mapToBarangKeluarResponse(BarangKeluar bk) {
        List<BarangKeluarDetailResponse> detailResponses = new ArrayList<>();
        if (bk.getDetails() != null) {
            for (BarangKeluarDetail det : bk.getDetails()) {
                detailResponses.add(BarangKeluarDetailResponse.builder()
                        .id(det.getId())
                        .produkId(det.getProduk().getId())
                        .kodeProduk(det.getProduk().getKodeProduk())
                        .namaProduk(det.getProduk().getNamaProduk())
                        .qty(det.getQty())
                        .hargaJual(det.getHargaJual())
                        .subtotal(det.getSubtotal())
                        .build());
            }
        }

        return BarangKeluarResponse.builder()
                .id(bk.getId())
                .nomorTransaksi(bk.getNomorTransaksi())
                .tanggal(bk.getTanggal())
                .totalItem(bk.getTotalItem())
                .totalQty(bk.getTotalQty())
                .totalHarga(bk.getTotalHarga())
                .details(detailResponses)
                .createdAt(bk.getCreatedAt())
                .updatedAt(bk.getUpdatedAt())
                .build();
    }
}
