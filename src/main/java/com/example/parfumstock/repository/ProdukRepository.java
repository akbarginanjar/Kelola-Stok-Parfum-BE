package com.example.parfumstock.repository;

import com.example.parfumstock.entity.Produk;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {
    
    boolean existsByKodeProduk(String kodeProduk);
    
    boolean existsByKodeProdukAndIdNot(String kodeProduk, Long id);
    
    Page<Produk> findByNamaProdukContainingIgnoreCase(String namaProduk, Pageable pageable);
    
    Optional<Produk> findByKodeProduk(String kodeProduk);

    @Query("SELECT COALESCE(SUM(p.stok), 0) FROM Produk p")
    Long sumTotalStok();

    @Query("SELECT COALESCE(SUM(p.stok * p.hargaBeliDefault), 0) FROM Produk p")
    java.math.BigDecimal sumTotalNilaiPersediaan();
}
