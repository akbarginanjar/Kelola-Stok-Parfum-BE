package com.example.parfumstock.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "barang_masuk_detail")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BarangMasukDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "barang_masuk_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private BarangMasuk barangMasuk;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produk_id", nullable = false)
    private Produk produk;

    @Column(name = "qty", nullable = false)
    private Integer qty;

    @Column(name = "harga_beli", nullable = false, precision = 15, scale = 2)
    private BigDecimal hargaBeli;

    @Column(name = "subtotal", nullable = false, precision = 15, scale = 2)
    private BigDecimal subtotal;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
