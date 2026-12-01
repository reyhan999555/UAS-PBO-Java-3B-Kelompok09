-- MariaDB dump 10.19  Distrib 10.4.32-MariaDB, for Win64 (AMD64)
--
-- Host: localhost    Database: db_fitzone
-- ------------------------------------------------------
-- Server version	10.4.32-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `db_fitzone`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `db_fitzone` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci */;

USE `db_fitzone`;

--
-- Table structure for table `attendance`
--

DROP TABLE IF EXISTS `attendance`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `attendance` (
  `attendance_id` int(11) NOT NULL AUTO_INCREMENT,
  `member_id` int(11) NOT NULL,
  `tanggal` date NOT NULL,
  `jam_checkin` time NOT NULL,
  `jam_checkout` time DEFAULT NULL,
  `keterangan` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`attendance_id`),
  KEY `member_id` (`member_id`),
  CONSTRAINT `attendance_ibfk_1` FOREIGN KEY (`member_id`) REFERENCES `members` (`member_id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `attendance`
--

LOCK TABLES `attendance` WRITE;
/*!40000 ALTER TABLE `attendance` DISABLE KEYS */;
INSERT INTO `attendance` VALUES (1,2,'2026-11-10','07:02:00','08:20:00','');
INSERT INTO `attendance` VALUES (2,3,'2026-11-10','08:15:00','09:30:00','Selesai latihan');
INSERT INTO `attendance` VALUES (3,4,'2026-11-10','09:05:00','15:56:12','Check-out');
INSERT INTO `attendance` VALUES (4,5,'2026-11-09','06:55:00','08:00:00','Selesai latihan');
INSERT INTO `attendance` VALUES (5,7,'2026-11-09','10:10:00','11:25:00','Selesai latihan');
INSERT INTO `attendance` VALUES (6,8,'2026-11-10','11:00:00','16:02:37','Check-out');
INSERT INTO `attendance` VALUES (7,9,'2026-11-08','13:20:00','14:30:00','Selesai latihan');
INSERT INTO `attendance` VALUES (8,10,'2026-11-08','15:00:00','16:10:00','Selesai latihan');
INSERT INTO `attendance` VALUES (9,11,'2026-11-07','07:30:00','08:40:00','Selesai latihan');
INSERT INTO `attendance` VALUES (10,13,'2026-11-07','08:45:00','10:00:00','Selesai latihan');
INSERT INTO `attendance` VALUES (11,14,'2026-11-06','09:00:00','09:50:00','Selesai latihan');
INSERT INTO `attendance` VALUES (12,15,'2026-11-06','16:00:00','17:10:00','Selesai latihan');
INSERT INTO `attendance` VALUES (13,16,'2026-11-05','17:05:00','18:20:00','Selesai latihan');
INSERT INTO `attendance` VALUES (14,2,'2026-11-04','06:50:00','08:00:00','Selesai latihan');
INSERT INTO `attendance` VALUES (15,3,'2026-11-03','07:10:00','08:30:00','Selesai latihan');
INSERT INTO `attendance` VALUES (16,4,'2026-11-02','12:00:00','13:15:00','Selesai latihan');
INSERT INTO `attendance` VALUES (17,5,'2026-11-01','14:10:00','15:25:00','Selesai latihan');
INSERT INTO `attendance` VALUES (18,7,'2026-10-31','18:00:00','19:10:00','Selesai latihan');
INSERT INTO `attendance` VALUES (19,9,'2026-10-30','08:00:00','09:15:00','Selesai latihan');
INSERT INTO `attendance` VALUES (20,11,'2026-10-29','09:30:00','10:45:00','Selesai latihan');
INSERT INTO `attendance` VALUES (21,5,'2026-11-10','15:57:02','15:57:47','Check-out');
INSERT INTO `attendance` VALUES (22,8,'2026-11-10','15:58:11','22:29:26','Check-in');
INSERT INTO `attendance` VALUES (23,20,'2026-11-12','22:29:03','22:29:16',NULL);
INSERT INTO `attendance` VALUES (24,21,'2026-11-17','16:49:55','16:50:34',NULL);
INSERT INTO `attendance` VALUES (25,17,'2026-11-24','19:48:02','19:48:06',NULL);
INSERT INTO `attendance` VALUES (26,21,'2026-11-24','23:27:18','01:26:45',NULL);
INSERT INTO `attendance` VALUES (28,20,'2026-11-25','14:21:58',NULL,NULL);
INSERT INTO `attendance` VALUES (29,26,'2026-11-25','14:23:22',NULL,NULL);
/*!40000 ALTER TABLE `attendance` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `bookings`
--

DROP TABLE IF EXISTS `bookings`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `bookings` (
  `booking_id` int(11) NOT NULL AUTO_INCREMENT,
  `member_id` int(11) NOT NULL,
  `trainer_id` int(11) NOT NULL,
  `tanggal_booking` date NOT NULL,
  `jam_mulai` time NOT NULL,
  `durasi_menit` int(11) NOT NULL,
  `total_biaya` decimal(12,2) NOT NULL,
  `status_booking` enum('PENDING','DIKONFIRMASI','SELESAI','DIBATALKAN') DEFAULT 'PENDING',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`booking_id`),
  KEY `member_id` (`member_id`),
  KEY `trainer_id` (`trainer_id`),
  CONSTRAINT `bookings_ibfk_1` FOREIGN KEY (`member_id`) REFERENCES `members` (`member_id`) ON UPDATE CASCADE,
  CONSTRAINT `bookings_ibfk_2` FOREIGN KEY (`trainer_id`) REFERENCES `trainers` (`trainer_id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bookings`
--

LOCK TABLES `bookings` WRITE;
/*!40000 ALTER TABLE `bookings` DISABLE KEYS */;
INSERT INTO `bookings` VALUES (1,2,1,'2026-11-10','08:00:00',60,100000.00,'SELESAI','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (2,3,2,'2026-11-10','09:30:00',60,120000.00,'DIKONFIRMASI','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (3,4,3,'2026-11-10','11:00:00',60,100000.00,'PENDING','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (4,5,4,'2026-11-11','10:00:00',60,150000.00,'DIKONFIRMASI','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (5,7,1,'2026-11-09','13:00:00',60,100000.00,'SELESAI','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (6,8,2,'2026-11-12','15:00:00',60,120000.00,'PENDING','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (7,9,3,'2026-11-08','16:00:00',60,100000.00,'SELESAI','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (8,10,4,'2026-11-13','17:00:00',60,150000.00,'DIBATALKAN','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (9,11,1,'2026-11-11','18:00:00',60,100000.00,'DIKONFIRMASI','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (10,13,2,'2026-11-07','07:00:00',60,120000.00,'SELESAI','2026-11-10 08:25:34');
INSERT INTO `bookings` VALUES (11,20,4,'2026-11-13','07:00:00',120,300000.00,'DIKONFIRMASI','2026-11-12 15:16:55');
INSERT INTO `bookings` VALUES (12,2,2,'2026-11-17','09:00:00',60,120000.00,'PENDING','2026-11-17 06:42:49');
INSERT INTO `bookings` VALUES (13,21,4,'2026-11-17','09:00:00',60,150000.00,'DIBATALKAN','2026-11-17 06:43:30');
INSERT INTO `bookings` VALUES (15,3,4,'2026-11-25','09:00:00',60,150000.00,'DIKONFIRMASI','2026-11-25 07:20:22');
/*!40000 ALTER TABLE `bookings` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `members`
--

DROP TABLE IF EXISTS `members`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `members` (
  `member_id` int(11) NOT NULL AUTO_INCREMENT,
  `kode_member` varchar(20) NOT NULL,
  `nama_member` varchar(100) NOT NULL,
  `jenis_kelamin` enum('Laki-laki','Perempuan') NOT NULL,
  `nomor_hp` varchar(20) NOT NULL,
  `alamat` text DEFAULT NULL,
  `tipe_member` enum('REGULAR','VIP') NOT NULL,
  `package_id` int(11) NOT NULL,
  `tanggal_daftar` date NOT NULL,
  `tanggal_mulai` date NOT NULL,
  `tanggal_berakhir` date NOT NULL,
  `status_membership` enum('AKTIF','EXPIRED','FROZEN','NONAKTIF') NOT NULL DEFAULT 'AKTIF',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  PRIMARY KEY (`member_id`),
  UNIQUE KEY `kode_member` (`kode_member`),
  KEY `package_id` (`package_id`),
  CONSTRAINT `members_ibfk_1` FOREIGN KEY (`package_id`) REFERENCES `membership_packages` (`package_id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `members`
--

LOCK TABLES `members` WRITE;
/*!40000 ALTER TABLE `members` DISABLE KEYS */;
INSERT INTO `members` VALUES (2,'FZ-DEMO001','Ahmad Rizky','Laki-laki','081234560001','Bekasi','REGULAR',3,'2026-10-20','2026-10-20','2026-11-18','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (3,'FZ-DEMO002','Budi Santoso','Laki-laki','081234560002','Tambun','VIP',5,'2026-01-10','2026-01-10','2027-01-09','AKTIF','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (4,'FZ-DEMO003','Citra Amelia','Perempuan','081234560003','Cibitung','REGULAR',2,'2026-11-06','2026-11-06','2026-11-12','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (5,'FZ-DEMO004','Dinda Putri','Perempuan','081234560004','Bekasi Timur','VIP',4,'2026-09-01','2026-09-01','2026-11-29','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (6,'FZ-DEMO005','Fajar Ramadhan','Laki-laki','081234560005','Jatiasih','REGULAR',3,'2026-10-01','2026-11-12','2026-12-11','AKTIF','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (7,'FZ-DEMO006','Gina Maharani','Perempuan','081234560006','Pondok Gede','VIP',3,'2026-10-25','2026-10-25','2026-11-23','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (8,'FZ-DEMO007','Hendra Wijaya','Laki-laki','081234560007','Rawalumbu','REGULAR',1,'2026-11-10','2026-11-10','2026-11-10','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (9,'FZ-DEMO008','Intan Permata','Perempuan','081234560008','Mustika Jaya','REGULAR',4,'2026-08-15','2026-08-15','2026-11-12','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (10,'FZ-DEMO009','Joko Prasetyo','Laki-laki','081234560009','Setu','VIP',5,'2025-12-01','2025-12-01','2026-11-30','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (11,'FZ-DEMO010','Kartika Sari','Perempuan','081234560010','Bekasi Selatan','REGULAR',3,'2026-11-01','2026-11-01','2026-11-30','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (12,'FZ-DEMO011','Lukman Hakim','Laki-laki','081234560011','Bantargebang','VIP',3,'2026-10-15','2026-11-12','2026-12-11','AKTIF','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (13,'FZ-DEMO012','Maya Lestari','Perempuan','081234560012','Pekayon','VIP',5,'2026-03-12','2026-03-12','2027-03-11','AKTIF','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (14,'FZ-DEMO013','Naufal Akbar','Laki-laki','081234560013','Medan Satria','REGULAR',1,'2026-11-09','2026-11-09','2026-11-09','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (15,'FZ-DEMO014','Olivia Natalia','Perempuan','081234560014','Harapan Indah','REGULAR',3,'2026-10-28','2026-10-28','2026-11-26','EXPIRED','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (16,'FZ-DEMO015','Rangga Firmansyah','Laki-laki','081234560015','Kranji','VIP',4,'2026-10-05','2026-10-05','2027-01-02','AKTIF','2026-11-10 08:25:34');
INSERT INTO `members` VALUES (17,'FZ-7CD76E2A','Reyhan','Laki-laki','085899617718','Mustika','REGULAR',1,'2026-11-10','2026-11-10','2026-11-10','EXPIRED','2026-11-10 08:56:52');
INSERT INTO `members` VALUES (19,'FZ-1C3902E9','Khalid','Laki-laki','0819231313135','Klari','REGULAR',1,'2026-11-12','2026-11-12','2026-11-12','EXPIRED','2026-11-12 15:07:10');
INSERT INTO `members` VALUES (20,'FZ-6AD01F47','Fatih Labib','Laki-laki','081398120958','Cikampek','VIP',5,'2026-11-12','2026-11-12','2027-11-11','AKTIF','2026-11-12 15:16:23');
INSERT INTO `members` VALUES (21,'FZ-CCA8F6D5','Bunga Aulia','Perempuan','0812345678','Karawang','VIP',4,'2026-11-17','2026-11-17','2027-02-14','AKTIF','2026-11-17 06:42:25');
INSERT INTO `members` VALUES (26,'FZ-16099186','pak taufik','Laki-laki','089129318313','karawang','VIP',2,'2026-11-25','2026-11-25','2026-12-01','AKTIF','2026-11-25 07:23:16');
/*!40000 ALTER TABLE `members` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `membership_package_prices`
--

DROP TABLE IF EXISTS `membership_package_prices`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `membership_package_prices` (
  `package_id` int(11) NOT NULL,
  `harga_regular` decimal(12,2) NOT NULL,
  `harga_vip` decimal(12,2) NOT NULL,
  PRIMARY KEY (`package_id`),
  CONSTRAINT `fk_package_price` FOREIGN KEY (`package_id`) REFERENCES `membership_packages` (`package_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `membership_package_prices`
--

LOCK TABLES `membership_package_prices` WRITE;
/*!40000 ALTER TABLE `membership_package_prices` DISABLE KEYS */;
INSERT INTO `membership_package_prices` VALUES (1,30000.00,40000.00);
INSERT INTO `membership_package_prices` VALUES (2,100000.00,130000.00);
INSERT INTO `membership_package_prices` VALUES (3,250000.00,350000.00);
INSERT INTO `membership_package_prices` VALUES (4,650000.00,900000.00);
INSERT INTO `membership_package_prices` VALUES (5,2200000.00,3000000.00);
/*!40000 ALTER TABLE `membership_package_prices` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `membership_packages`
--

DROP TABLE IF EXISTS `membership_packages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `membership_packages` (
  `package_id` int(11) NOT NULL AUTO_INCREMENT,
  `nama_paket` varchar(50) NOT NULL,
  `durasi_hari` int(11) NOT NULL,
  `harga` decimal(12,2) NOT NULL,
  `deskripsi` varchar(255) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT 1,
  PRIMARY KEY (`package_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `membership_packages`
--

LOCK TABLES `membership_packages` WRITE;
/*!40000 ALTER TABLE `membership_packages` DISABLE KEYS */;
INSERT INTO `membership_packages` VALUES (1,'Harian',1,30000.00,'Akses gym satu hari',1);
INSERT INTO `membership_packages` VALUES (2,'Mingguan',7,100000.00,'Akses gym tujuh hari',1);
INSERT INTO `membership_packages` VALUES (3,'Bulanan',30,250000.00,'Akses gym tiga puluh hari',1);
INSERT INTO `membership_packages` VALUES (4,'Tiga Bulan',90,650000.00,'Akses gym sembilan puluh hari',1);
INSERT INTO `membership_packages` VALUES (5,'Tahunan',365,2200000.00,'Akses gym satu tahun',1);
/*!40000 ALTER TABLE `membership_packages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payments`
--

DROP TABLE IF EXISTS `payments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `payments` (
  `payment_id` int(11) NOT NULL AUTO_INCREMENT,
  `kode_transaksi` varchar(30) NOT NULL,
  `member_id` int(11) NOT NULL,
  `booking_id` int(11) DEFAULT NULL,
  `jenis_pembayaran` enum('MEMBERSHIP','TRAINER') NOT NULL,
  `jumlah_bayar` decimal(12,2) NOT NULL,
  `metode_pembayaran` enum('TUNAI','TRANSFER') NOT NULL,
  `tanggal_bayar` datetime DEFAULT current_timestamp(),
  `status_pembayaran` enum('LUNAS','BELUM_LUNAS') DEFAULT 'LUNAS',
  PRIMARY KEY (`payment_id`),
  UNIQUE KEY `kode_transaksi` (`kode_transaksi`),
  KEY `member_id` (`member_id`),
  KEY `booking_id` (`booking_id`),
  CONSTRAINT `payments_ibfk_1` FOREIGN KEY (`member_id`) REFERENCES `members` (`member_id`) ON UPDATE CASCADE,
  CONSTRAINT `payments_ibfk_2` FOREIGN KEY (`booking_id`) REFERENCES `bookings` (`booking_id`) ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=30 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payments`
--

LOCK TABLES `payments` WRITE;
/*!40000 ALTER TABLE `payments` DISABLE KEYS */;
INSERT INTO `payments` VALUES (1,'TRX-DEMO001',2,NULL,'MEMBERSHIP',250000.00,'TRANSFER','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (2,'TRX-DEMO002',3,NULL,'MEMBERSHIP',2200000.00,'TRANSFER','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (3,'TRX-DEMO003',4,NULL,'MEMBERSHIP',100000.00,'TUNAI','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (4,'TRX-DEMO004',5,NULL,'MEMBERSHIP',650000.00,'TRANSFER','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (5,'TRX-DEMO005',6,NULL,'MEMBERSHIP',250000.00,'TUNAI','2026-10-31 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (6,'TRX-DEMO006',7,NULL,'MEMBERSHIP',250000.00,'TRANSFER','2026-11-10 00:00:00','BELUM_LUNAS');
INSERT INTO `payments` VALUES (7,'TRX-DEMO007',8,NULL,'MEMBERSHIP',30000.00,'TUNAI','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (8,'TRX-DEMO008',9,NULL,'MEMBERSHIP',650000.00,'TRANSFER','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (9,'TRX-DEMO009',10,NULL,'MEMBERSHIP',2200000.00,'TRANSFER','2026-10-21 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (10,'TRX-DEMO010',11,NULL,'MEMBERSHIP',250000.00,'TUNAI','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (11,'TRX-DEMO011',2,1,'TRAINER',100000.00,'TRANSFER','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (12,'TRX-DEMO012',3,2,'TRAINER',120000.00,'TUNAI','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (13,'TRX-DEMO013',4,3,'TRAINER',100000.00,'TRANSFER','2026-11-10 00:00:00','BELUM_LUNAS');
INSERT INTO `payments` VALUES (14,'TRX-DEMO014',5,4,'TRAINER',150000.00,'TRANSFER','2026-11-10 00:00:00','BELUM_LUNAS');
INSERT INTO `payments` VALUES (15,'TRX-DEMO015',7,5,'TRAINER',100000.00,'TUNAI','2026-11-10 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (16,'TRX-1794494726650',17,NULL,'MEMBERSHIP',300000.00,'TUNAI','2026-11-12 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (17,'TRX-1794495677752',6,NULL,'MEMBERSHIP',250000.00,'TRANSFER','2026-11-12 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (18,'TRX-C654717F-EDF',19,NULL,'MEMBERSHIP',30000.00,'TUNAI','2026-11-12 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (19,'TRX-1794496075641',12,NULL,'MEMBERSHIP',250000.00,'TUNAI','2026-11-12 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (20,'TRX-33C87577-F6A',20,NULL,'MEMBERSHIP',2200000.00,'TRANSFER','2026-11-12 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (21,'TRX-8D63D545-0EE',21,NULL,'MEMBERSHIP',900000.00,'TRANSFER','2026-11-17 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (22,'TRX-1794897841775',21,NULL,'TRAINER',150000.00,'TUNAI','2026-11-17 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (28,'TRX-1795591287338',2,NULL,'MEMBERSHIP',3000000.00,'TUNAI','2026-11-25 00:00:00','LUNAS');
INSERT INTO `payments` VALUES (29,'TRX-C9794094-92B',26,NULL,'MEMBERSHIP',130000.00,'TUNAI','2026-11-25 00:00:00','LUNAS');
/*!40000 ALTER TABLE `payments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `trainers`
--

DROP TABLE IF EXISTS `trainers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `trainers` (
  `trainer_id` int(11) NOT NULL AUTO_INCREMENT,
  `nama_trainer` varchar(100) NOT NULL,
  `spesialisasi` varchar(100) DEFAULT NULL,
  `nomor_hp` varchar(20) DEFAULT NULL,
  `tarif_sesi` decimal(12,2) NOT NULL,
  `status` enum('AKTIF','NONAKTIF') DEFAULT 'AKTIF',
  PRIMARY KEY (`trainer_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `trainers`
--

LOCK TABLES `trainers` WRITE;
/*!40000 ALTER TABLE `trainers` DISABLE KEYS */;
INSERT INTO `trainers` VALUES (1,'Andi Pratama','Weight Training','081234567801',100000.00,'AKTIF');
INSERT INTO `trainers` VALUES (2,'Budi Santoso','Muscle Building','081234567802',120000.00,'AKTIF');
INSERT INTO `trainers` VALUES (3,'Rizky Maulana','Fat Loss','081234567803',100000.00,'AKTIF');
INSERT INTO `trainers` VALUES (4,'Dimas Saputra','Strength Training','081234567804',150000.00,'AKTIF');
/*!40000 ALTER TABLE `trainers` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed
