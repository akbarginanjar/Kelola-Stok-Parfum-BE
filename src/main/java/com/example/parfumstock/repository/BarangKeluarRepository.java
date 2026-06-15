package com.example.parfumstock.repository;

import com.example.parfumstock.entity.BarangKeluar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BarangKeluarRepository extends JpaRepository<BarangKeluar, Long> {
    
    Optional<BarangKeluar> findFirstByNomorTransaksiStartingWithOrderByNomorTransaksiDesc(String prefix);
    
    List<BarangKeluar> findByTanggalBetweenOrderByTanggalAsc(LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT COALESCE(SUM(b.totalQty), 0) FROM BarangKeluar b")
    Long sumTotalQty();
}
