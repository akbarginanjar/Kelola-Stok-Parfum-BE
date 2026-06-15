package com.example.parfumstock.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "barang_keluar_detail")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BarangKeluarDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barang_keluar_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private BarangKeluar barangKeluar;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produk_id", nullable = false)
    private Produk produk;

    @Column(name = "qty", nullable = false)
    private Integer qty;

    @Column(name = "harga_jual", nullable = false, precision = 15, scale = 2)
    private BigDecimal hargaJual;

    @Column(name = "subtotal", nullable = false, precision = 15, scale = 2)
    private BigDecimal subtotal;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
