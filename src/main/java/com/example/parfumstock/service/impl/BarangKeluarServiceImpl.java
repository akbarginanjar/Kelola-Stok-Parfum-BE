package com.example.parfumstock.service.impl;

import com.example.parfumstock.dto.request.BarangKeluarRequest;
import com.example.parfumstock.dto.request.BarangKeluarDetailRequest;
import com.example.parfumstock.dto.response.BarangKeluarResponse;
import com.example.parfumstock.dto.response.BarangKeluarDetailResponse;
import com.example.parfumstock.entity.BarangKeluar;
import com.example.parfumstock.entity.BarangKeluarDetail;
import com.example.parfumstock.entity.Produk;
import com.example.parfumstock.exception.ResourceNotFoundException;
import com.example.parfumstock.repository.BarangKeluarRepository;
import com.example.parfumstock.repository.ProdukRepository;
import com.example.parfumstock.service.BarangKeluarService;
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
public class BarangKeluarServiceImpl implements BarangKeluarService {

    private final BarangKeluarRepository barangKeluarRepository;
    private final ProdukRepository produkRepository;

    @Override
    @Transactional
    public BarangKeluarResponse create(BarangKeluarRequest request) {
        String nomorTransaksi = generateNomorTransaksi(
                request.getTanggal().format(DateTimeFormatter.ofPattern("yyyyMMdd")));

        BigDecimal totalHarga = BigDecimal.ZERO;
        int totalQty = 0;

        BarangKeluar barangKeluar = BarangKeluar.builder()
                .nomorTransaksi(nomorTransaksi)
                .tanggal(request.getTanggal())
                .totalItem(request.getDetails().size())
                .totalQty(0)
                .totalHarga(BigDecimal.ZERO)
                .build();

        List<BarangKeluarDetail> details = new ArrayList<>();
        for (BarangKeluarDetailRequest detailReq : request.getDetails()) {
            Produk produk = produkRepository.findById(detailReq.getProdukId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Produk tidak ditemukan dengan ID: " + detailReq.getProdukId()));

            if (detailReq.getQty() <= 0) {
                throw new IllegalArgumentException("Qty harus lebih besar dari 0");
            }
            if (detailReq.getHargaJual().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Harga jual harus lebih besar dari 0");
            }
            if (produk.getStok() < detailReq.getQty()) {
                throw new IllegalArgumentException(
                        "Stok produk '" + produk.getNamaProduk() + "' tidak mencukupi. Stok tersedia: " + produk.getStok());
            }

            BigDecimal subtotal = detailReq.getHargaJual().multiply(BigDecimal.valueOf(detailReq.getQty()));

            BarangKeluarDetail detail = BarangKeluarDetail.builder()
                    .barangKeluar(barangKeluar)
                    .produk(produk)
                    .qty(detailReq.getQty())
                    .hargaJual(detailReq.getHargaJual())
                    .subtotal(subtotal)
                    .build();

            details.add(detail);
            totalQty += detailReq.getQty();
            totalHarga = totalHarga.add(subtotal);

            // Update harga jual default on product & reduce stock
            produk.setHargaJualDefault(detailReq.getHargaJual());
            produk.setStok(produk.getStok() - detailReq.getQty());
            produkRepository.save(produk);
        }

        barangKeluar.setDetails(details);
        barangKeluar.setTotalQty(totalQty);
        barangKeluar.setTotalHarga(totalHarga);

        barangKeluar = barangKeluarRepository.save(barangKeluar);
        return mapToResponse(barangKeluar);
    }

    @Override
    @Transactional(readOnly = true)
    public BarangKeluarResponse getById(Long id) {
        BarangKeluar bk = barangKeluarRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transaksi Barang Keluar tidak ditemukan dengan ID: " + id));
        return mapToResponse(bk);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BarangKeluarResponse> getAll(Pageable pageable) {
        return barangKeluarRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        BarangKeluar bk = barangKeluarRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transaksi Barang Keluar tidak ditemukan dengan ID: " + id));
        // Reverse stock changes
        for (BarangKeluarDetail det : bk.getDetails()) {
            Produk produk = det.getProduk();
            produk.setStok(produk.getStok() + det.getQty());
            produkRepository.save(produk);
        }
        barangKeluarRepository.deleteById(id);
    }

    private String generateNomorTransaksi(String dateStr) {
        String prefix = "BK-" + dateStr + "-";
        Optional<BarangKeluar> lastTx = barangKeluarRepository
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

    private BarangKeluarResponse mapToResponse(BarangKeluar bk) {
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
