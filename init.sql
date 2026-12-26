-- =====================================================================
-- Aplikasi Kasir dan Manajemen Penjualan Komponen Elektronika
-- Skrip inisialisasi database MySQL (gabungan init.sql + projectoop.sql)
--
-- Cara menjalankan:
--   mysql -u root -p < init.sql
--
-- Catatan: skrip ini akan MENGHAPUS database projek_oop yang lama
-- lalu membuat ulang seluruh tabel, view, stored procedure, dan data awal.
--
-- Perbedaan yang diambil dari projectoop.sql:
--   - kolom jenis_transaksi pada penjualan (default Eceran)
--   - view_produk dan view_penjualan
-- Kolom password tetap bernama PASSWORD (bukan password_hash) agar cocok
-- dengan aplikasi Java yang sudah ada. Isinya hash SHA-256 dari aplikasi.
-- =====================================================================

DROP DATABASE IF EXISTS projek_oop;
CREATE DATABASE projek_oop;
USE projek_oop;

-- ---------------------------------------------------------------------
-- Tabel master
-- ---------------------------------------------------------------------
CREATE TABLE kategori (
    id_kategori INT AUTO_INCREMENT PRIMARY KEY,
    nama_kategori VARCHAR(100) NOT NULL,
    deskripsi TEXT
);

CREATE TABLE supplier (
    id_supplier INT AUTO_INCREMENT PRIMARY KEY,
    nama_supplier VARCHAR(100) NOT NULL,
    no_telepon VARCHAR(20),
    email VARCHAR(100),
    alamat TEXT
);

CREATE TABLE pelanggan (
    id_pelanggan INT AUTO_INCREMENT PRIMARY KEY,
    nama_pelanggan VARCHAR(100) NOT NULL,
    no_telepon VARCHAR(20),
    email VARCHAR(100),
    alamat TEXT
);

CREATE TABLE produk (
    id_produk INT AUTO_INCREMENT PRIMARY KEY,
    id_kategori INT NOT NULL,
    id_supplier INT NOT NULL,
    nama_produk VARCHAR(150) NOT NULL,
    merek VARCHAR(100),
    harga DECIMAL(12,2) NOT NULL,
    stok INT NOT NULL DEFAULT 0,
    deskripsi TEXT,
    CONSTRAINT fk_produk_kategori
        FOREIGN KEY (id_kategori)
        REFERENCES kategori(id_kategori)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_produk_supplier
        FOREIGN KEY (id_supplier)
        REFERENCES supplier(id_supplier)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_produk_harga CHECK (harga >= 0),
    CONSTRAINT chk_produk_stok CHECK (stok >= 0)
);

CREATE TABLE pengguna (
    id_pengguna INT AUTO_INCREMENT PRIMARY KEY,
    nama_pengguna VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    PASSWORD VARCHAR(255) NOT NULL,
    ROLE ENUM('Admin', 'Kasir') NOT NULL,
    no_telepon VARCHAR(20),
    STATUS ENUM('Aktif', 'Nonaktif') NOT NULL DEFAULT 'Aktif'
);

-- ---------------------------------------------------------------------
-- Tabel transaksi
-- ---------------------------------------------------------------------
CREATE TABLE penjualan (
    id_penjualan INT AUTO_INCREMENT PRIMARY KEY,
    id_pelanggan INT NULL,
    id_pengguna INT NOT NULL,
    tanggal_penjualan DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    jenis_transaksi ENUM('Eceran', 'Grosir') NOT NULL DEFAULT 'Eceran',
    total_harga DECIMAL(12,2) NOT NULL DEFAULT 0,
    metode_pembayaran VARCHAR(50),
    status_penjualan ENUM('Diproses', 'Selesai', 'Dibatalkan')
        NOT NULL DEFAULT 'Diproses',
    CONSTRAINT fk_penjualan_pelanggan
        FOREIGN KEY (id_pelanggan)
        REFERENCES pelanggan(id_pelanggan)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_penjualan_pengguna
        FOREIGN KEY (id_pengguna)
        REFERENCES pengguna(id_pengguna)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_penjualan_total CHECK (total_harga >= 0)
);

CREATE TABLE detail_penjualan (
    id_detail INT AUTO_INCREMENT PRIMARY KEY,
    id_penjualan INT NOT NULL,
    id_produk INT NOT NULL,
    jumlah INT NOT NULL,
    harga_satuan DECIMAL(12,2) NOT NULL,
    subtotal DECIMAL(12,2) NOT NULL,
    CONSTRAINT fk_detail_penjualan
        FOREIGN KEY (id_penjualan)
        REFERENCES penjualan(id_penjualan)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_detail_produk
        FOREIGN KEY (id_produk)
        REFERENCES produk(id_produk)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT chk_detail_jumlah CHECK (jumlah > 0)
);

-- ---------------------------------------------------------------------
-- Stored procedure: menambah produk ke transaksi penjualan.
-- Memvalidasi status transaksi & stok, mengurangi stok, lalu menghitung
-- ulang total harga dari detail transaksi.
--
-- Aturan harga:
--   Eceran = harga normal produk, jumlah berapa pun
--   Grosir = minimal 5 pcs per produk, harga normal x 0.90 (diskon 10% per item)
-- Angka minimal dan rumus diskon ini sama dengan Util.MIN_WHOLESALE_QUANTITY
-- dan Util.calculateUnitPrice di aplikasi Java.
--
-- Procedure ini TIDAK memakai START TRANSACTION/COMMIT sendiri karena
-- dipanggil dari dalam transaksi JDBC milik PenjualanDao.createSale.
-- Dengan begitu beberapa item dalam satu transaksi tetap atomik:
-- kalau satu item gagal, semua item dan pengurangan stok ikut di-rollback.
-- ---------------------------------------------------------------------
DROP PROCEDURE IF EXISTS tambah_produk_penjualan;

DELIMITER $$

CREATE PROCEDURE tambah_produk_penjualan (
    IN p_id_penjualan INT,
    IN p_id_produk INT,
    IN p_jumlah INT
)
BEGIN
    DECLARE v_status VARCHAR(20) DEFAULT NULL;
    DECLARE v_jenis VARCHAR(20) DEFAULT NULL;
    DECLARE v_stok INT DEFAULT NULL;
    DECLARE v_harga DECIMAL(12,2) DEFAULT NULL;

    IF p_jumlah IS NULL OR p_jumlah <= 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Jumlah pembelian harus lebih dari 0';
    END IF;

    -- Kunci transaksi lebih dulu, lalu produk, supaya urutan lock konsisten.
    SELECT status_penjualan, jenis_transaksi INTO v_status, v_jenis
    FROM penjualan
    WHERE id_penjualan = p_id_penjualan
    FOR UPDATE;

    IF v_status IS NULL THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Transaksi penjualan tidak ditemukan';
    END IF;

    IF v_status <> 'Diproses' THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Hanya transaksi berstatus Diproses yang dapat ditambah produk';
    END IF;

    IF v_jenis = 'Grosir' AND p_jumlah < 5 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Minimal pembelian grosir adalah 5 pcs per produk';
    END IF;

    SELECT stok, harga INTO v_stok, v_harga
    FROM produk
    WHERE id_produk = p_id_produk
    FOR UPDATE;

    IF v_stok IS NULL OR v_harga IS NULL THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Produk tidak ditemukan';
    END IF;

    IF v_stok < p_jumlah THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Stok produk tidak mencukupi';
    END IF;

    -- Diskon grosir 10% per item, dibulatkan 2 angka desimal.
    IF v_jenis = 'Grosir' THEN
        SET v_harga = ROUND(v_harga * 0.90, 2);
    END IF;

    INSERT INTO detail_penjualan
        (id_penjualan, id_produk, jumlah, harga_satuan, subtotal)
    VALUES
        (p_id_penjualan, p_id_produk, p_jumlah, v_harga, v_harga * p_jumlah);

    UPDATE produk
    SET stok = stok - p_jumlah
    WHERE id_produk = p_id_produk;

    UPDATE penjualan
    SET total_harga = (
        SELECT COALESCE(SUM(subtotal), 0)
        FROM detail_penjualan
        WHERE id_penjualan = p_id_penjualan
    )
    WHERE id_penjualan = p_id_penjualan;
END$$

DELIMITER ;

-- ---------------------------------------------------------------------
-- View
-- ---------------------------------------------------------------------
CREATE SQL SECURITY INVOKER VIEW view_produk AS
SELECT
    p.id_produk,
    p.nama_produk,
    p.merek,
    k.nama_kategori,
    s.nama_supplier,
    p.harga,
    p.stok
FROM produk p
JOIN kategori k ON p.id_kategori = k.id_kategori
JOIN supplier s ON p.id_supplier = s.id_supplier;

CREATE SQL SECURITY INVOKER VIEW view_penjualan AS
SELECT
    p.id_penjualan,
    pl.nama_pelanggan,
    pg.nama_pengguna,
    p.tanggal_penjualan,
    p.jenis_transaksi,
    p.metode_pembayaran,
    p.total_harga,
    p.status_penjualan
FROM penjualan p
LEFT JOIN pelanggan pl ON p.id_pelanggan = pl.id_pelanggan
LEFT JOIN pengguna pg ON p.id_pengguna = pg.id_pengguna;

-- ---------------------------------------------------------------------
-- Data awal
-- ---------------------------------------------------------------------

-- Stok produk di bawah ini sudah memperhitungkan transaksi contoh
-- (transaksi berstatus Selesai maupun Diproses sama-sama sudah mengurangi stok).
INSERT INTO kategori (id_kategori, nama_kategori, deskripsi) VALUES
(1, 'Mikrokontroler', 'Komponen pengendali sistem elektronika'),
(2, 'Sensor', 'Komponen untuk mendeteksi kondisi lingkungan'),
(3, 'Kabel dan Konektor', 'Komponen penghubung rangkaian elektronika'),
(4, 'Komponen Pasif', 'Komponen elektronika pasif'),
(5, 'Komponen Aktif', 'Komponen elektronika aktif'),
(6, 'Modul Elektronika', 'Modul pendukung rangkaian elektronika'),
(7, 'Peralatan Elektronika', 'Peralatan untuk kebutuhan elektronika');

INSERT INTO supplier (id_supplier, nama_supplier, no_telepon, email, alamat) VALUES
(1, 'PT Elektronika Jaya', '081298765401', 'elektronikajaya@gmail.com', 'Yogyakarta'),
(2, 'CV Sumber Komponen', '081298765402', 'sumberkomponen@gmail.com', 'Semarang'),
(3, 'PT Mitra Teknologi', '081298765403', 'mitrateknologi@gmail.com', 'Jakarta'),
(4, 'CV Digital Elektronik', '081298765404', 'digitalelektronik@gmail.com', 'Magelang'),
(5, 'PT Sentra Elektronika', '081298765405', 'sentraelektronika@gmail.com', 'Surabaya');

INSERT INTO produk
(id_produk, id_kategori, id_supplier, nama_produk, merek, harga, stok, deskripsi) VALUES
(1, 1, 1, 'Arduino Uno R3', 'Arduino', 85000, 18, 'Board mikrokontroler Arduino Uno R3'),
(2, 1, 1, 'ESP32 DevKit V1', 'Espressif', 75000, 23, 'Board mikrokontroler berbasis ESP32'),
(3, 1, 2, 'NodeMCU ESP8266', 'NodeMCU', 55000, 15, 'Board mikrokontroler dengan WiFi'),
(4, 2, 2, 'Sensor Ultrasonik HC-SR04', 'Generic', 18000, 29, 'Sensor pengukur jarak'),
(5, 2, 3, 'Sensor DHT22', 'Aosong', 45000, 19, 'Sensor suhu dan kelembapan'),
(6, 3, 3, 'Kabel Jumper Male to Male', 'Generic', 10000, 49, 'Kabel penghubung rangkaian elektronika'),
(7, 3, 4, 'Breadboard 830 Point', 'Generic', 15000, 35, 'Papan percobaan rangkaian elektronika'),
(8, 4, 4, 'Resistor 220 Ohm', 'Generic', 500, 90, 'Resistor dengan nilai hambatan 220 Ohm'),
(9, 5, 5, 'Transistor BC547', 'Generic', 1500, 80, 'Transistor NPN untuk rangkaian elektronika'),
(10, 6, 5, 'Modul Relay 1 Channel', 'Generic', 12000, 15, 'Modul relay satu channel');

INSERT INTO pelanggan
(id_pelanggan, nama_pelanggan, no_telepon, email, alamat) VALUES
(1, 'Andi Saputra', '081234567801', 'andi@gmail.com', 'Magelang'),
(2, 'Budi Santoso', '081234567802', 'budi@gmail.com', 'Yogyakarta'),
(3, 'Citra Lestari', '081234567803', 'citra@gmail.com', 'Semarang'),
(4, 'Dimas Pratama', '081234567804', 'dimas@gmail.com', 'Solo'),
(5, 'Eka Ramadhan', '081234567805', 'eka@gmail.com', 'Magelang');

-- Password disimpan sebagai hash SHA-256, bukan teks biasa.
-- admin / admin123  (Admin)
-- kasir / kasir123  (Kasir)
INSERT INTO pengguna
(id_pengguna, nama_pengguna, username, PASSWORD, ROLE, no_telepon, STATUS) VALUES
(1, 'Administrator', 'admin', SHA2('admin123', 256), 'Admin', '081200000001', 'Aktif'),
(2, 'Kasir Toko', 'kasir', SHA2('kasir123', 256), 'Kasir', '081200000002', 'Aktif');

INSERT INTO penjualan
(id_penjualan, id_pelanggan, id_pengguna, tanggal_penjualan, jenis_transaksi,
 total_harga, metode_pembayaran, status_penjualan) VALUES
(1, 1, 2, '2026-12-15 09:30:00', 'Eceran', 170000, 'Transfer Bank', 'Selesai'),
(2, 2, 2, '2026-12-15 10:15:00', 'Eceran', 75000, 'Tunai', 'Selesai'),
(3, 3, 2, '2026-12-16 13:20:00', 'Eceran', 63000, 'QRIS', 'Selesai'),
(4, 4, 2, '2026-12-17 14:00:00', 'Eceran', 90000, 'Transfer Bank', 'Selesai'),
(5, 5, 2, '2026-12-18 16:45:00', 'Grosir', 108000, 'Tunai', 'Diproses');

INSERT INTO detail_penjualan
(id_detail, id_penjualan, id_produk, jumlah, harga_satuan, subtotal) VALUES
(1, 1, 1, 2, 85000, 170000),
(2, 2, 2, 1, 75000, 75000),
(3, 3, 4, 1, 18000, 18000),
(4, 3, 5, 1, 45000, 45000),
(5, 4, 2, 1, 75000, 75000),
(6, 4, 6, 1, 10000, 10000),
(7, 4, 8, 10, 500, 5000),
(8, 5, 10, 10, 10800, 108000);
