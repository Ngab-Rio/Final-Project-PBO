/*
SQLyog Community v13.3.1 (64 bit)
MySQL - 10.4.32-MariaDB : Database - projek_oop_revisi
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`projek_oop_revisi` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;

USE `projek_oop_revisi`;

/*Table structure for table `detail_penjualan` */

DROP TABLE IF EXISTS `detail_penjualan`;

CREATE TABLE `detail_penjualan` (
  `id_detail` int(11) NOT NULL AUTO_INCREMENT,
  `id_penjualan` int(11) NOT NULL,
  `id_produk` int(11) NOT NULL,
  `jumlah` int(11) NOT NULL,
  `harga_satuan` decimal(12,2) NOT NULL,
  `subtotal` decimal(12,2) NOT NULL,
  PRIMARY KEY (`id_detail`),
  KEY `fk_detail_penjualan` (`id_penjualan`),
  KEY `fk_detail_produk` (`id_produk`),
  CONSTRAINT `fk_detail_penjualan` FOREIGN KEY (`id_penjualan`) REFERENCES `penjualan` (`id_penjualan`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_detail_produk` FOREIGN KEY (`id_produk`) REFERENCES `produk` (`id_produk`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `detail_penjualan` */

insert  into `detail_penjualan`(`id_detail`,`id_penjualan`,`id_produk`,`jumlah`,`harga_satuan`,`subtotal`) values 
(1,1,1,2,85000.00,170000.00),
(2,2,2,1,75000.00,75000.00),
(3,3,4,1,18000.00,18000.00),
(4,3,5,1,45000.00,45000.00),
(5,4,2,1,75000.00,75000.00),
(6,4,6,1,10000.00,10000.00),
(7,4,8,10,500.00,5000.00),
(8,5,10,10,12000.00,120000.00),
(9,6,1,2,85000.00,170000.00),
(10,6,6,2,10000.00,20000.00),
(11,6,6,2,10000.00,20000.00);

/*Table structure for table `kategori` */

DROP TABLE IF EXISTS `kategori`;

CREATE TABLE `kategori` (
  `id_kategori` int(11) NOT NULL AUTO_INCREMENT,
  `nama_kategori` varchar(100) NOT NULL,
  `deskripsi` text DEFAULT NULL,
  PRIMARY KEY (`id_kategori`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `kategori` */

insert  into `kategori`(`id_kategori`,`nama_kategori`,`deskripsi`) values 
(1,'Mikrokontroler','Komponen pengendali sistem elektronika'),
(2,'Sensor','Komponen untuk mendeteksi kondisi lingkungan'),
(3,'Kabel dan Konektor','Komponen penghubung rangkaian elektronika'),
(4,'Komponen Pasif','Komponen elektronika pasif'),
(5,'Komponen Aktif','Komponen elektronika aktif'),
(6,'Modul Elektronika','Modul pendukung rangkaian elektronika'),
(7,'Peralatan Elektronika','Peralatan untuk kebutuhan elektronika');

/*Table structure for table `pelanggan` */

DROP TABLE IF EXISTS `pelanggan`;

CREATE TABLE `pelanggan` (
  `id_pelanggan` int(11) NOT NULL AUTO_INCREMENT,
  `nik` varchar(20) NOT NULL,
  `nama_pelanggan` varchar(100) NOT NULL,
  `no_telepon` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `alamat` text DEFAULT NULL,
  PRIMARY KEY (`id_pelanggan`),
  UNIQUE KEY `nik` (`nik`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `pelanggan` */

insert  into `pelanggan`(`id_pelanggan`,`nik`,`nama_pelanggan`,`no_telepon`,`email`,`alamat`) values 
(1,'3374010101010001','Andi Saputra','081234567801','andi@gmail.com','Magelang'),
(2,'3471010202020002','Budi Santoso','081234567802','budi@gmail.com','Yogyakarta'),
(3,'3374010303030003','Citra Lestari','081234567803','citra@gmail.com','Semarang'),
(4,'3372010404040004','Dimas Pratama','081234567804','dimas@gmail.com','Solo'),
(5,'3374010505050005','Eka Ramadhan','081234567805','eka@gmail.com','Magelang');

/*Table structure for table `pengguna` */

DROP TABLE IF EXISTS `pengguna`;

CREATE TABLE `pengguna` (
  `id_pengguna` int(11) NOT NULL AUTO_INCREMENT,
  `nama_pengguna` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password_hash` varchar(255) NOT NULL,
  `role` enum('Admin','Kasir') NOT NULL,
  `no_telepon` varchar(20) DEFAULT NULL,
  `status_pengguna` enum('Aktif','Nonaktif') NOT NULL DEFAULT 'Aktif',
  PRIMARY KEY (`id_pengguna`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `pengguna` */

insert  into `pengguna`(`id_pengguna`,`nama_pengguna`,`username`,`password_hash`,`role`,`no_telepon`,`status_pengguna`) values 
(1,'Administrator','admin','GANTI_DENGAN_HASH_PASSWORD','Admin','081200000001','Aktif'),
(2,'Kasir Toko','kasir','GANTI_DENGAN_HASH_PASSWORD','Kasir','081200000002','Aktif');

/*Table structure for table `penjualan` */

DROP TABLE IF EXISTS `penjualan`;

CREATE TABLE `penjualan` (
  `id_penjualan` int(11) NOT NULL AUTO_INCREMENT,
  `id_pelanggan` int(11) DEFAULT NULL,
  `id_pengguna` int(11) DEFAULT NULL,
  `tanggal_penjualan` datetime NOT NULL DEFAULT current_timestamp(),
  `jenis_transaksi` enum('Eceran','Grosir') NOT NULL DEFAULT 'Eceran',
  `total_harga` decimal(12,2) NOT NULL DEFAULT 0.00,
  `metode_pembayaran` varchar(50) DEFAULT NULL,
  `status_penjualan` enum('Diproses','Selesai','Dibatalkan') NOT NULL DEFAULT 'Diproses',
  PRIMARY KEY (`id_penjualan`),
  KEY `fk_penjualan_pelanggan` (`id_pelanggan`),
  KEY `fk_penjualan_pengguna` (`id_pengguna`),
  CONSTRAINT `fk_penjualan_pelanggan` FOREIGN KEY (`id_pelanggan`) REFERENCES `pelanggan` (`id_pelanggan`) ON UPDATE CASCADE,
  CONSTRAINT `fk_penjualan_pengguna` FOREIGN KEY (`id_pengguna`) REFERENCES `pengguna` (`id_pengguna`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `penjualan` */

insert  into `penjualan`(`id_penjualan`,`id_pelanggan`,`id_pengguna`,`tanggal_penjualan`,`jenis_transaksi`,`total_harga`,`metode_pembayaran`,`status_penjualan`) values 
(1,1,2,'2026-12-15 09:30:00','Eceran',170000.00,'Transfer Bank','Selesai'),
(2,2,2,'2026-12-15 10:15:00','Eceran',75000.00,'Tunai','Selesai'),
(3,3,2,'2026-12-16 13:20:00','Eceran',63000.00,'QRIS','Selesai'),
(4,4,2,'2026-12-17 14:00:00','Grosir',90000.00,'Transfer Bank','Selesai'),
(5,5,2,'2026-12-18 16:45:00','Grosir',120000.00,'Tunai','Diproses'),
(6,1,2,'2026-12-23 23:51:06','Eceran',210000.00,'Tunai','Diproses');

/*Table structure for table `produk` */

DROP TABLE IF EXISTS `produk`;

CREATE TABLE `produk` (
  `id_produk` int(11) NOT NULL AUTO_INCREMENT,
  `id_kategori` int(11) NOT NULL,
  `id_supplier` int(11) NOT NULL,
  `nama_produk` varchar(150) NOT NULL,
  `merek` varchar(100) DEFAULT NULL,
  `harga` decimal(12,2) NOT NULL,
  `stok` int(11) NOT NULL DEFAULT 0,
  `deskripsi` text DEFAULT NULL,
  PRIMARY KEY (`id_produk`),
  KEY `fk_produk_kategori` (`id_kategori`),
  KEY `fk_produk_supplier` (`id_supplier`),
  CONSTRAINT `fk_produk_kategori` FOREIGN KEY (`id_kategori`) REFERENCES `kategori` (`id_kategori`) ON UPDATE CASCADE,
  CONSTRAINT `fk_produk_supplier` FOREIGN KEY (`id_supplier`) REFERENCES `supplier` (`id_supplier`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `produk` */

insert  into `produk`(`id_produk`,`id_kategori`,`id_supplier`,`nama_produk`,`merek`,`harga`,`stok`,`deskripsi`) values 
(1,1,1,'Arduino Uno R3','Arduino',85000.00,18,'Board mikrokontroler Arduino Uno R3'),
(2,1,1,'ESP32 DevKit V1','Espressif',75000.00,25,'Board mikrokontroler berbasis ESP32'),
(3,1,2,'NodeMCU ESP8266','NodeMCU',55000.00,15,'Board mikrokontroler dengan WiFi'),
(4,2,2,'Sensor Ultrasonik HC-SR04','Generic',18000.00,30,'Sensor pengukur jarak'),
(5,2,3,'Sensor DHT22','Aosong',45000.00,20,'Sensor suhu dan kelembapan'),
(6,3,3,'Kabel Jumper Male to Male','Generic',10000.00,46,'Kabel penghubung rangkaian elektronika'),
(7,3,4,'Breadboard 830 Point','Generic',15000.00,35,'Papan percobaan rangkaian elektronika'),
(8,4,4,'Resistor 220 Ohm','Generic',500.00,100,'Resistor dengan nilai hambatan 220 Ohm'),
(9,5,5,'Transistor BC547','Generic',1500.00,80,'Transistor NPN untuk rangkaian elektronika'),
(10,6,5,'Modul Relay 1 Channel','Generic',12000.00,25,'Modul relay satu channel');

/*Table structure for table `supplier` */

DROP TABLE IF EXISTS `supplier`;

CREATE TABLE `supplier` (
  `id_supplier` int(11) NOT NULL AUTO_INCREMENT,
  `nama_supplier` varchar(100) NOT NULL,
  `no_telepon` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `alamat` text DEFAULT NULL,
  PRIMARY KEY (`id_supplier`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

/*Data for the table `supplier` */

insert  into `supplier`(`id_supplier`,`nama_supplier`,`no_telepon`,`email`,`alamat`) values 
(1,'PT Elektronika Jaya','081298765401','elektronikajaya@gmail.com','Yogyakarta'),
(2,'CV Sumber Komponen','081298765402','sumberkomponen@gmail.com','Semarang'),
(3,'PT Mitra Teknologi','081298765403','mitrateknologi@gmail.com','Jakarta'),
(4,'CV Digital Elektronik','081298765404','digitalelektronik@gmail.com','Magelang'),
(5,'PT Sentra Elektronika','081298765405','sentraelektronika@gmail.com','Surabaya');

/* Procedure structure for procedure `tambah_produk_penjualan` */

/*!50003 DROP PROCEDURE IF EXISTS  `tambah_produk_penjualan` */;

DELIMITER $$

/*!50003 CREATE DEFINER=`root`@`localhost` PROCEDURE `tambah_produk_penjualan`(
    IN p_id_penjualan INT,
    IN p_id_produk INT,
    IN p_jumlah INT
)
BEGIN
    DECLARE v_stok INT DEFAULT NULL;
    DECLARE v_harga DECIMAL(12,2) DEFAULT NULL;
    DECLARE v_status VARCHAR(20) DEFAULT NULL;
    DECLARE v_subtotal DECIMAL(12,2);

    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    IF p_jumlah IS NULL OR p_jumlah <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Jumlah produk harus lebih dari 0';
    END IF;

    START TRANSACTION;

    SELECT status_penjualan
    INTO v_status
    FROM penjualan
    WHERE id_penjualan = p_id_penjualan
    FOR UPDATE;

    IF v_status IS NULL THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Transaksi tidak ditemukan';
    END IF;

    IF v_status <> 'Diproses' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Transaksi bukan berstatus Diproses';
    END IF;

    SELECT stok, harga
    INTO v_stok, v_harga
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

    SET v_subtotal = v_harga * p_jumlah;

    INSERT INTO detail_penjualan
    (id_penjualan, id_produk, jumlah, harga_satuan, subtotal)
    VALUES
    (p_id_penjualan, p_id_produk, p_jumlah, v_harga, v_subtotal);

    UPDATE produk
    SET stok = stok - p_jumlah
    WHERE id_produk = p_id_produk;

    UPDATE penjualan
    SET total_harga = total_harga + v_subtotal
    WHERE id_penjualan = p_id_penjualan;

    COMMIT;
END */$$
DELIMITER ;

/*Table structure for table `view_penjualan` */

DROP TABLE IF EXISTS `view_penjualan`;

/*!50001 DROP VIEW IF EXISTS `view_penjualan` */;
/*!50001 DROP TABLE IF EXISTS `view_penjualan` */;

/*!50001 CREATE TABLE  `view_penjualan`(
 `id_penjualan` int(11) ,
 `nama_pelanggan` varchar(100) ,
 `nama_pengguna` varchar(100) ,
 `tanggal_penjualan` datetime ,
 `jenis_transaksi` enum('Eceran','Grosir') ,
 `metode_pembayaran` varchar(50) ,
 `total_harga` decimal(12,2) ,
 `status_penjualan` enum('Diproses','Selesai','Dibatalkan') 
)*/;

/*Table structure for table `view_produk` */

DROP TABLE IF EXISTS `view_produk`;

/*!50001 DROP VIEW IF EXISTS `view_produk` */;
/*!50001 DROP TABLE IF EXISTS `view_produk` */;

/*!50001 CREATE TABLE  `view_produk`(
 `id_produk` int(11) ,
 `nama_produk` varchar(150) ,
 `merek` varchar(100) ,
 `nama_kategori` varchar(100) ,
 `nama_supplier` varchar(100) ,
 `harga` decimal(12,2) ,
 `stok` int(11) 
)*/;

/*View structure for view view_penjualan */

/*!50001 DROP TABLE IF EXISTS `view_penjualan` */;
/*!50001 DROP VIEW IF EXISTS `view_penjualan` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `view_penjualan` AS select `p`.`id_penjualan` AS `id_penjualan`,`pl`.`nama_pelanggan` AS `nama_pelanggan`,`pg`.`nama_pengguna` AS `nama_pengguna`,`p`.`tanggal_penjualan` AS `tanggal_penjualan`,`p`.`jenis_transaksi` AS `jenis_transaksi`,`p`.`metode_pembayaran` AS `metode_pembayaran`,`p`.`total_harga` AS `total_harga`,`p`.`status_penjualan` AS `status_penjualan` from ((`penjualan` `p` left join `pelanggan` `pl` on(`p`.`id_pelanggan` = `pl`.`id_pelanggan`)) left join `pengguna` `pg` on(`p`.`id_pengguna` = `pg`.`id_pengguna`)) */;

/*View structure for view view_produk */

/*!50001 DROP TABLE IF EXISTS `view_produk` */;
/*!50001 DROP VIEW IF EXISTS `view_produk` */;

/*!50001 CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `view_produk` AS select `p`.`id_produk` AS `id_produk`,`p`.`nama_produk` AS `nama_produk`,`p`.`merek` AS `merek`,`k`.`nama_kategori` AS `nama_kategori`,`s`.`nama_supplier` AS `nama_supplier`,`p`.`harga` AS `harga`,`p`.`stok` AS `stok` from ((`produk` `p` join `kategori` `k` on(`p`.`id_kategori` = `k`.`id_kategori`)) join `supplier` `s` on(`p`.`id_supplier` = `s`.`id_supplier`)) */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
