-- Jalankan sekali di phpMyAdmin pada database db_fitzone.
CREATE TABLE IF NOT EXISTS membership_package_prices (
 package_id INT PRIMARY KEY,
 harga_regular DECIMAL(12,2) NOT NULL,
 harga_vip DECIMAL(12,2) NOT NULL,
 CONSTRAINT fk_package_price FOREIGN KEY(package_id) REFERENCES membership_packages(package_id) ON UPDATE CASCADE ON DELETE CASCADE
) ENGINE=InnoDB;

-- Tarif simulasi FITZONE GYM. Bisa diubah sesuai kebijakan harga gym.
INSERT INTO membership_package_prices(package_id,harga_regular,harga_vip)
SELECT package_id,
 CASE nama_paket
  WHEN 'Harian' THEN 30000
  WHEN 'Mingguan' THEN 100000
  WHEN 'Bulanan' THEN 250000
  WHEN 'Tiga Bulan' THEN 650000
  WHEN 'Tahunan' THEN 2200000
  ELSE harga
 END,
 CASE nama_paket
  WHEN 'Harian' THEN 40000
  WHEN 'Mingguan' THEN 130000
  WHEN 'Bulanan' THEN 350000
  WHEN 'Tiga Bulan' THEN 900000
  WHEN 'Tahunan' THEN 3000000
  ELSE harga
 END
FROM membership_packages
ON DUPLICATE KEY UPDATE
 harga_regular=VALUES(harga_regular),
 harga_vip=VALUES(harga_vip);
