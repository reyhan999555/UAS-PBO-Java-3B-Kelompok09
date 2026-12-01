USE db_fitzone;

-- Tambahkan NONAKTIF ke pilihan status agar skema kompatibel dengan versi aplikasi.
-- Status EXPIRED diperbarui otomatis oleh aplikasi saat dijalankan.
ALTER TABLE members
MODIFY status_membership ENUM('AKTIF','EXPIRED','FROZEN','NONAKTIF')
NOT NULL DEFAULT 'AKTIF';
