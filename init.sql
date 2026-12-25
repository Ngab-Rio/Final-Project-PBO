-- =====================================================================
-- Aplikasi Kasir dan Manajemen Penjualan Komponen Elektronika
-- Skrip inisialisasi database MySQL
--
-- Cara menjalankan:
--   mysql -u root -p < init.sql
--
-- Catatan: skrip ini akan MENGHAPUS database projek_oop yang lama
-- lalu membuat ulang seluruh tabel beserta data awal.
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
    tanggal_penjualan DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total_harga DECIMAL(12,2) NOT NULL DEFAULT 0,
    metode_pembayaran VARCHAR(50),
    status_penjualan ENUM('Diproses', 'Selesai', 'Dibatalkan')
        NOT NULL DEFAULT 'Diproses',
    id_pengguna INT NOT NULL,
    CONSTRAINT fk_penjualan_pelanggan
        FOREIGN KEY (id_pelanggan)
        REFERENCES pelanggan(id_pelanggan)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,
    CONSTRAINT fk_penjualan_pengguna
        FOREIGN KEY (id_pengguna)
        REFERENCES pengguna(id_pengguna)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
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
-- Stored procedure: menambah produk ke transaksi penjualan
-- (memvalidasi jumlah & stok, mengurangi stok, menghitung subtotal
--  dan total harga transaksi). Dipanggil dari dalam transaksi JDBC.
-- ---------------------------------------------------------------------
DELIMITER $$

DROP PROCEDURE IF EXISTS tambah_produk_penjualan$$

CREATE PROCEDURE tambah_produk_penjualan (
    IN p_id_penjualan INT,
    IN p_id_produk INT,
    IN p_jumlah INT
)
BEGIN
    DECLARE v_stok INT DEFAULT NULL;
    DECLARE v_harga DECIMAL(12,2) DEFAULT NULL;
    DECLARE v_status VARCHAR(20) DEFAULT NULL;

    IF p_jumlah IS NULL OR p_jumlah <= 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Jumlah pembelian harus lebih dari 0';
    END IF;

    SELECT stok, harga INTO v_stok, v_harga
    FROM produk
    WHERE id_produk = p_id_produk
    FOR UPDATE;

    IF v_stok IS NULL THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Produk tidak ditemukan';
    END IF;

    IF v_stok < p_jumlah THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Stok produk tidak mencukupi';
    END IF;

    SELECT status_penjualan INTO v_status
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
-- Data awal
-- ---------------------------------------------------------------------
INSERT INTO kategori (nama_kategori, deskripsi) VALUES
('Mikrokontroler', 'Komponen pengendali sistem elektronika'),
('Sensor', 'Komponen untuk mendeteksi kondisi lingkungan'),
('Kabel dan Konektor', 'Komponen penghubung rangkaian elektronika'),
('Komponen Pasif', 'Komponen elektronika pasif'),
('Komponen Aktif', 'Komponen elektronika aktif'),
('Modul Elektronika', 'Modul pendukung rangkaian elektronika'),
('Peralatan Elektronika', 'Peralatan untuk kebutuhan elektronika');

INSERT INTO supplier (nama_supplier, no_telepon, email, alamat) VALUES
('PT Elektronika Jaya', '081298765401', 'elektronikajaya@gmail.com', 'Yogyakarta'),
('CV Sumber Komponen', '081298765402', 'sumberkomponen@gmail.com', 'Semarang'),
('PT Mitra Teknologi', '081298765403', 'mitrateknologi@gmail.com', 'Jakarta'),
('CV Digital Elektronik', '081298765404', 'digitalelektronik@gmail.com', 'Magelang'),
('PT Sentra Elektronika', '081298765405', 'sentraelektronika@gmail.com', 'Surabaya');

INSERT INTO produk
(id_kategori, id_supplier, nama_produk, merek, harga, stok, deskripsi) VALUES
(1, 1, 'Arduino Uno R3', 'Arduino', 85000, 20, 'Board mikrokontroler Arduino Uno R3'),
(1, 1, 'ESP32 DevKit V1', 'Espressif', 75000, 25, 'Board mikrokontroler berbasis ESP32'),
(1, 2, 'NodeMCU ESP8266', 'NodeMCU', 55000, 15, 'Board mikrokontroler dengan WiFi'),
(2, 2, 'Sensor Ultrasonik HC-SR04', 'Generic', 18000, 30, 'Sensor pengukur jarak'),
(2, 3, 'Sensor DHT22', 'Aosong', 45000, 20, 'Sensor suhu dan kelembapan'),
(3, 3, 'Kabel Jumper Male to Male', 'Generic', 10000, 50, 'Kabel penghubung rangkaian elektronika'),
(3, 4, 'Breadboard 830 Point', 'Generic', 15000, 35, 'Papan percobaan rangkaian elektronika'),
(4, 4, 'Resistor 220 Ohm', 'Generic', 500, 100, 'Resistor dengan nilai hambatan 220 Ohm'),
(5, 5, 'Transistor BC547', 'Generic', 1500, 80, 'Transistor NPN untuk rangkaian elektronika'),
(6, 5, 'Modul Relay 1 Channel', 'Generic', 12000, 25, 'Modul relay satu channel');

INSERT INTO pelanggan (nama_pelanggan, no_telepon, email, alamat) VALUES
('Andi Saputra', '081234567801', 'andi@gmail.com', 'Magelang'),
('Budi Santoso', '081234567802', 'budi@gmail.com', 'Yogyakarta'),
('Citra Lestari', '081234567803', 'citra@gmail.com', 'Semarang'),
('Dimas Pratama', '081234567804', 'dimas@gmail.com', 'Solo'),
('Eka Ramadhan', '081234567805', 'eka@gmail.com', 'Magelang');

-- Password disimpan dalam bentuk hash SHA-256.
-- admin / admin123  (Admin)
-- kasir / kasir123  (Kasir)
INSERT INTO pengguna (nama_pengguna, username, PASSWORD, ROLE, no_telepon, STATUS) VALUES
('Administrator', 'admin', SHA2('admin123', 256), 'Admin', '081200000001', 'Aktif'),
('Kasir Toko', 'kasir', SHA2('kasir123', 256), 'Kasir', '081200000002', 'Aktif');

INSERT INTO penjualan
(id_pelanggan, tanggal_penjualan, total_harga, metode_pembayaran, status_penjualan, id_pengguna) VALUES
(1, '2026-12-15 09:30:00', 170000, 'Transfer Bank', 'Selesai', 2),
(2, '2026-12-15 10:15:00', 75000, 'Tunai', 'Selesai', 2),
(3, '2026-12-16 13:20:00', 63000, 'QRIS', 'Selesai', 2),
(4, '2026-12-17 14:00:00', 90000, 'Transfer Bank', 'Selesai', 2),
(5, '2026-12-18 16:45:00', 120000, 'Tunai', 'Diproses', 2);

INSERT INTO detail_penjualan
(id_penjualan, id_produk, jumlah, harga_satuan, subtotal) VALUES
(1, 1, 2, 85000, 170000),
(2, 2, 1, 75000, 75000),
(3, 4, 1, 18000, 18000),
(3, 5, 1, 45000, 45000),
(4, 2, 1, 75000, 75000),
(4, 6, 1, 10000, 10000),
(4, 8, 10, 500, 5000),
(5, 10, 10, 12000, 120000);
