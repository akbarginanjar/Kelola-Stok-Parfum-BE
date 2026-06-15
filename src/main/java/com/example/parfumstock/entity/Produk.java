package com.example.parfumstock.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "produk", uniqueConstraints = {
    @UniqueConstraint(columnNames = "kode_produk")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kode_produk", nullable = false, unique = true)
    private String kodeProduk;

    @Column(name = "nama_produk", nullable = false)
    private String namaProduk;

    @Column(name = "harga_beli_default", nullable = false, precision = 15, scale = 2)
    private BigDecimal hargaBeliDefault;

    @Column(name = "harga_jual_default", nullable = false, precision = 15, scale = 2)
    private BigDecimal hargaJualDefault;

    @Column(name = "stok", nullable = false)
    private Integer stok;

    @Column(name = "stok_minimum", nullable = false)
    private Integer stokMinimum;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "aroma_id", nullable = false)
    private Aroma aroma;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
