package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.BarangMasukRequest;
import com.example.parfumstock.dto.request.BarangMasukDetailRequest;
import com.example.parfumstock.dto.response.BarangMasukResponse;
import com.example.parfumstock.dto.response.BarangMasukDetailResponse;
import com.example.parfumstock.entity.BarangMasuk;
import com.example.parfumstock.entity.BarangMasukDetail;
import com.example.parfumstock.entity.Produk;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.BarangMasukRepository;
import com.example.parfumstock.repository.ProdukRepository;
import com.example.parfumstock.service.BarangMasukService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BarangMasukServiceImpl implements BarangMasukService {

    private final BarangMasukRepository barangMasukRepository;
    private final ProdukRepository produkRepository;

    @Override
    @Transactional
    public BarangMasukResponse create(BarangMasukRequest request) {
        String nomorTransaksi = generateNomorTransaksi(
                request.getTanggal().format(DateTimeFormatter.ofPattern("yyyyMMdd")));

        BigDecimal totalHarga = BigDecimal.ZERO;
        int totalQty = 0;

        BarangMasuk barangMasuk = BarangMasuk.builder()
                .nomorTransaksi(nomorTransaksi)
                .tanggal(request.getTanggal())
                .totalItem(request.getDetails().size())
                .totalQty(0)
                .totalHarga(BigDecimal.ZERO)
                .build();

        List<BarangMasukDetail> details = new ArrayList<>();
        for (BarangMasukDetailRequest detailReq : request.getDetails()) {
            Produk produk = produkRepository.findById(detailReq.getProdukId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Produk tidak ditemukan dengan ID: " + detailReq.getProdukId()));

            if (detailReq.getQty() <= 0) {
                throw new IllegalArgumentException("Qty harus lebih besar dari 0");
            }
            if (detailReq.getHargaBeli().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Harga beli harus lebih besar dari 0");
            }

            BigDecimal subtotal = detailReq.getHargaBeli().multiply(BigDecimal.valueOf(detailReq.getQty()));

            BarangMasukDetail detail = BarangMasukDetail.builder()
                    .barangMasuk(barangMasuk)
                    .produk(produk)
                    .qty(detailReq.getQty())
                    .hargaBeli(detailReq.getHargaBeli())
                    .subtotal(subtotal)
                    .build();

            details.add(detail);
            totalQty += detailReq.getQty();
            totalHarga = totalHarga.add(subtotal);

            // Update harga beli default on product & add stock
            produk.setHargaBeliDefault(detailReq.getHargaBeli());
            produk.setStok(produk.getStok() + detailReq.getQty());
            produkRepository.save(produk);
        }

        barangMasuk.setDetails(details);
        barangMasuk.setTotalQty(totalQty);
        barangMasuk.setTotalHarga(totalHarga);

        barangMasuk = barangMasukRepository.save(barangMasuk);
        return mapToResponse(barangMasuk);
    }

    @Override
    @Transactional(readOnly = true)
    public BarangMasukResponse getById(Long id) {
        BarangMasuk bm = barangMasukRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transaksi Barang Masuk tidak ditemukan dengan ID: " + id));
        return mapToResponse(bm);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BarangMasukResponse> getAll(Pageable pageable) {
        return barangMasukRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        BarangMasuk bm = barangMasukRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transaksi Barang Masuk tidak ditemukan dengan ID: " + id));
        // Reverse stock changes
        for (BarangMasukDetail det : bm.getDetails()) {
            Produk produk = det.getProduk();
            produk.setStok(Math.max(0, produk.getStok() - det.getQty()));
            produkRepository.save(produk);
        }
        barangMasukRepository.deleteById(id);
    }

    private String generateNomorTransaksi(String dateStr) {
        String prefix = "BM-" + dateStr + "-";
        Optional<BarangMasuk> lastTx = barangMasukRepository
                .findFirstByNomorTransaksiStartingWithOrderByNomorTransaksiDesc(prefix);
        int nextSeq = 1;
        if (lastTx.isPresent()) {
            try {
                String last = lastTx.get().getNomorTransaksi();
                nextSeq = Integer.parseInt(last.substring(last.lastIndexOf("-") + 1)) + 1;
            } catch (Exception ignored) {}
        }
        return prefix + String.format("%04d", nextSeq);
    }

    private BarangMasukResponse mapToResponse(BarangMasuk bm) {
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
}
