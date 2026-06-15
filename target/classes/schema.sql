CREATE DATABASE IF NOT EXISTS parfumstock_db;
USE parfumstock_db;

-- =========================================================
-- DROP in reverse-dependency order to avoid FK violations
-- =========================================================
DROP TABLE IF EXISTS barang_keluar_detail;
DROP TABLE IF EXISTS barang_keluar;
DROP TABLE IF EXISTS barang_masuk_detail;
DROP TABLE IF EXISTS barang_masuk;
DROP TABLE IF EXISTS produk;
DROP TABLE IF EXISTS aroma;
DROP TABLE IF EXISTS admin;
-- Drop legacy tables that no longer exist in the new schema
DROP TABLE IF EXISTS supplier;
DROP TABLE IF EXISTS ukuran_botol;
DROP TABLE IF EXISTS kualitas_bibit;

-- =========================================================
-- CREATE TABLES
-- =========================================================

-- 1. Table Admin
CREATE TABLE admin (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    nama VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    token VARCHAR(255),
    token_expired_at TIMESTAMP NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. Table Aroma
CREATE TABLE aroma (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nama_aroma VARCHAR(255) NOT NULL,
    kategori VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nama_aroma (nama_aroma)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. Table Produk (simplified — no ukuran_botol, no kualitas_bibit, no supplier)
CREATE TABLE produk (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    kode_produk VARCHAR(100) NOT NULL UNIQUE,
    nama_produk VARCHAR(255) NOT NULL,
    harga_beli_default DECIMAL(15, 2) NOT NULL,
    harga_jual_default DECIMAL(15, 2) NOT NULL,
    stok INT NOT NULL DEFAULT 0,
    stok_minimum INT NOT NULL DEFAULT 0,
    aroma_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nama_produk (nama_produk),
    CONSTRAINT fk_produk_aroma FOREIGN KEY (aroma_id) REFERENCES aroma(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. Table Barang Masuk (Header) — no supplier reference
CREATE TABLE barang_masuk (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nomor_transaksi VARCHAR(100) NOT NULL UNIQUE,
    tanggal DATE NOT NULL,
    total_item INT NOT NULL DEFAULT 0,
    total_qty INT NOT NULL DEFAULT 0,
    total_harga DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_tanggal_bm (tanggal)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. Table Barang Masuk Detail
CREATE TABLE barang_masuk_detail (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    barang_masuk_id BIGINT NOT NULL,
    produk_id BIGINT NOT NULL,
    qty INT NOT NULL,
    harga_beli DECIMAL(15, 2) NOT NULL,
    subtotal DECIMAL(15, 2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_bmd_header FOREIGN KEY (barang_masuk_id) REFERENCES barang_masuk(id) ON DELETE CASCADE,
    CONSTRAINT fk_bmd_produk FOREIGN KEY (produk_id) REFERENCES produk(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 6. Table Barang Keluar (Header)
CREATE TABLE barang_keluar (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nomor_transaksi VARCHAR(100) NOT NULL UNIQUE,
    tanggal DATE NOT NULL,
    total_item INT NOT NULL DEFAULT 0,
    total_qty INT NOT NULL DEFAULT 0,
    total_harga DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_tanggal_bk (tanggal)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 7. Table Barang Keluar Detail
CREATE TABLE barang_keluar_detail (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    barang_keluar_id BIGINT NOT NULL,
    produk_id BIGINT NOT NULL,
    qty INT NOT NULL,
    harga_jual DECIMAL(15, 2) NOT NULL,
    subtotal DECIMAL(15, 2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_bkd_header FOREIGN KEY (barang_keluar_id) REFERENCES barang_keluar(id) ON DELETE CASCADE,
    CONSTRAINT fk_bkd_produk FOREIGN KEY (produk_id) REFERENCES produk(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
