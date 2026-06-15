package com.example.parfumstock.repository;

import com.example.parfumstock.entity.UkuranBotol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UkuranBotolRepository extends JpaRepository<UkuranBotol, Long> {
}
