-- =============================================================
-- DATA SEED: parfumstock_db
-- =============================================================
USE parfumstock_db;

-- Admin default (password: admin123)
INSERT INTO admin (username, password, nama, email) VALUES
  ('admin', 'admin123', 'Administrator', 'admin@parfumstock.com')
ON DUPLICATE KEY UPDATE username = username;

-- Master Aroma
INSERT INTO aroma (nama_aroma, kategori) VALUES
  ('Rose Elixir', 'Floral'),
  ('Oud Noir', 'Oriental'),
  ('Jasmine Pearl', 'Floral'),
  ('Lavender Pure', 'Fresh'),
  ('Vanilla Cream', 'Sweet'),
  ('Cedar Wood', 'Woody')
ON DUPLICATE KEY UPDATE nama_aroma = nama_aroma;

-- Master Produk (kode auto-generated pattern)
INSERT INTO produk (kode_produk, nama_produk, harga_beli_default, harga_jual_default, stok, stok_minimum, aroma_id) VALUES
  ('PRD-A1B2C3D4', 'Rose Elixir', 50000.00, 120000.00, 100, 10, (SELECT id FROM aroma WHERE nama_aroma = 'Rose Elixir')),
  ('PRD-E5F6G7H8', 'Oud Noir',    75000.00, 180000.00, 80,  10, (SELECT id FROM aroma WHERE nama_aroma = 'Oud Noir')),
  ('PRD-I9J0K1L2', 'Jasmine Pearl',45000.00, 110000.00, 60,  5,  (SELECT id FROM aroma WHERE nama_aroma = 'Jasmine Pearl')),
  ('PRD-M3N4O5P6', 'Lavender Pure',40000.00, 95000.00,  8,   10, (SELECT id FROM aroma WHERE nama_aroma = 'Lavender Pure')),
  ('PRD-Q7R8S9T0', 'Vanilla Cream',35000.00, 85000.00,  120, 10, (SELECT id FROM aroma WHERE nama_aroma = 'Vanilla Cream')),
  ('PRD-U1V2W3X4', 'Cedar Wood',   55000.00, 130000.00, 45,  10, (SELECT id FROM aroma WHERE nama_aroma = 'Cedar Wood'))
ON DUPLICATE KEY UPDATE kode_produk = kode_produk;
