package com.example.parfumstock.repository;

import com.example.parfumstock.entity.Aroma;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AromaRepository extends JpaRepository<Aroma, Long> {
    Page<Aroma> findByNamaAromaContainingIgnoreCase(String namaAroma, Pageable pageable);
}
