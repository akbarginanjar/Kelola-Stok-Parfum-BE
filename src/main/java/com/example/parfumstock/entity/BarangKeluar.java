package com.example.parfumstock.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "barang_keluar", uniqueConstraints = {
    @UniqueConstraint(columnNames = "nomor_transaksi")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BarangKeluar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nomor_transaksi", nullable = false, unique = true)
    private String nomorTransaksi;

    @Column(name = "tanggal", nullable = false)
    private LocalDate tanggal;

    @Column(name = "total_item", nullable = false)
    private Integer totalItem;

    @Column(name = "total_qty", nullable = false)
    private Integer totalQty;

    @Column(name = "total_harga", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalHarga;

    @OneToMany(mappedBy = "barangKeluar", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<BarangKeluarDetail> details = new ArrayList<>();

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
