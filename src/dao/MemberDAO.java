package dao;

import database.Koneksi;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;
import model.*;

public class MemberDAO {
    private Member map(ResultSet r) throws SQLException {
        String tipe = r.getString("tipe_member");
        java.sql.Date dm = r.getDate("tanggal_mulai"), da = r.getDate("tanggal_berakhir");
        LocalDate mulai = dm == null ? null : dm.toLocalDate(), akhir = da == null ? null : da.toLocalDate();
        Object[] a = { r.getInt("member_id"), r.getString("kode_member"), r.getString("nama_member"),
                r.getString("jenis_kelamin"), r.getString("nomor_hp"), r.getString("alamat"), r.getString("nama_paket"),
                mulai, akhir, r.getString("status_membership") };
        // Polymorphism (Polimorfisme): referensi bertipe Member dapat menunjuk objek
        // MemberVIP atau MemberRegular.
        if ("VIP".equalsIgnoreCase(tipe))
            return new MemberVIP((int) a[0], (String) a[1], (String) a[2], (String) a[3], (String) a[4], (String) a[5],
                    (String) a[6], (LocalDate) a[7], (LocalDate) a[8], (String) a[9]);
        return new MemberRegular((int) a[0], (String) a[1], (String) a[2], (String) a[3], (String) a[4], (String) a[5],
                (String) a[6], (LocalDate) a[7], (LocalDate) a[8], (String) a[9]);
    }

    private String select() {
        return "SELECT m.*,p.nama_paket FROM members m JOIN membership_packages p ON m.package_id=p.package_id ";
    }

    public List<Member> getSemuaMember() {
        List<Member> l = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
                PreparedStatement p = c.prepareStatement(select() + "ORDER BY m.member_id DESC");
                ResultSet r = p.executeQuery()) {
            while (r.next())
                l.add(map(r));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return l;
    }

    public List<Member> cariMember(String k) {
        List<Member> l = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
                PreparedStatement p = c.prepareStatement(
                        select() + "WHERE m.nama_member LIKE ? OR m.kode_member LIKE ? ORDER BY m.member_id DESC")) {
            p.setString(1, "%" + k + "%");
            p.setString(2, "%" + k + "%");
            try (ResultSet r = p.executeQuery()) {
                while (r.next())
                    l.add(map(r));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return l;
    }

    public double getHargaMembership(int packageId, String tipe, double fallback) {
        String col = "VIP".equalsIgnoreCase(tipe) ? "harga_vip" : "harga_regular";
        String q = "SELECT " + col + " FROM membership_package_prices WHERE package_id=?";
        try (Connection c = Koneksi.getConnection(); PreparedStatement p = c.prepareStatement(q)) {
            p.setInt(1, packageId);
            try (ResultSet r = p.executeQuery()) {
                if (r.next())
                    return r.getDouble(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal membaca tarif membership: " + e.getMessage(), e);
        }
        return fallback;
    }

    public boolean tambahMember(String nama, String gender, String hp, String alamat, String tipe, int packageId) {
        String q = "SELECT durasi_hari FROM membership_packages WHERE package_id=? AND is_active=1";
        try (Connection c = Koneksi.getConnection()) {
            int days;
            try (PreparedStatement p = c.prepareStatement(q)) {
                p.setInt(1, packageId);
                try (ResultSet r = p.executeQuery()) {
                    if (!r.next())
                        return false;
                    days = r.getInt(1);
                }
            }
            LocalDate now = LocalDate.now();
            String code = "FZ-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            String ins = "INSERT INTO members(kode_member,nama_member,jenis_kelamin,nomor_hp,alamat,tipe_member,package_id,tanggal_daftar,tanggal_mulai,tanggal_berakhir,status_membership) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
            try (PreparedStatement p = c.prepareStatement(ins)) {
                p.setString(1, code);
                p.setString(2, nama);
                p.setString(3, gender);
                p.setString(4, hp);
                p.setString(5, alamat);
                p.setString(6, tipe);
                p.setInt(7, packageId);
                p.setDate(8, java.sql.Date.valueOf(now));
                p.setDate(9, java.sql.Date.valueOf(now));
                p.setDate(10, java.sql.Date.valueOf(now.plusDays(days - 1L)));
                p.setString(11, "AKTIF");
                return p.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menyimpan anggota: " + e.getMessage(), e);
        }
    }

    public String tambahMemberDenganPembayaran(String nama, String gender, String hp, String alamat, String tipe,
            int packageId, String metode, String status) {
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                int days;
                java.math.BigDecimal price;
                try (PreparedStatement q = c.prepareStatement(
                        "SELECT durasi_hari,harga FROM membership_packages WHERE package_id=? AND is_active=1")) {
                    q.setInt(1, packageId);
                    try (ResultSet r = q.executeQuery()) {
                        if (!r.next())
                            throw new SQLException("Paket tidak ditemukan.");
                        days = r.getInt(1);
                        price = r.getBigDecimal(2);
                    }
                }
                try (PreparedStatement q = c.prepareStatement(
                        "SELECT harga_regular,harga_vip FROM membership_package_prices WHERE package_id=?")) {
                    q.setInt(1, packageId);
                    try (ResultSet r = q.executeQuery()) {
                        if (r.next())
                            price = "VIP".equalsIgnoreCase(tipe) ? r.getBigDecimal("harga_vip")
                                    : r.getBigDecimal("harga_regular");
                    }
                }
                LocalDate now = LocalDate.now();
                String code = "FZ-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                int id;
                String ins = "INSERT INTO members(kode_member,nama_member,jenis_kelamin,nomor_hp,alamat,tipe_member,package_id,tanggal_daftar,tanggal_mulai,tanggal_berakhir,status_membership) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
                try (PreparedStatement q = c.prepareStatement(ins, Statement.RETURN_GENERATED_KEYS)) {
                    q.setString(1, code);
                    q.setString(2, nama);
                    q.setString(3, gender);
                    q.setString(4, hp);
                    q.setString(5, alamat);
                    q.setString(6, tipe);
                    q.setInt(7, packageId);
                    q.setDate(8, java.sql.Date.valueOf(now));
                    q.setDate(9, java.sql.Date.valueOf(now));
                    q.setDate(10, java.sql.Date.valueOf(now.plusDays(days - 1L)));
                    q.setString(11, "AKTIF");
                    q.executeUpdate();
                    try (ResultSet k = q.getGeneratedKeys()) {
                        if (!k.next())
                            throw new SQLException("ID anggota tidak terbentuk.");
                        id = k.getInt(1);
                    }
                }
                String pay = "INSERT INTO payments(kode_transaksi,member_id,booking_id,jenis_pembayaran,jumlah_bayar,metode_pembayaran,tanggal_bayar,status_pembayaran) VALUES(?,?,NULL,'MEMBERSHIP',?,?,?,?)";
                try (PreparedStatement q = c.prepareStatement(pay)) {
                    q.setString(1, "TRX-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase());
                    q.setInt(2, id);
                    q.setBigDecimal(3, price);
                    q.setString(4, metode);
                    q.setDate(5, java.sql.Date.valueOf(now));
                    q.setString(6, status);
                    q.executeUpdate();
                }
                c.commit();
                return code + "|" + price.toPlainString();
            } catch (Exception e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        } catch (Exception e) {
            throw new RuntimeException("Registrasi/pembayaran gagal: " + e.getMessage(), e);
        }
    }

    public boolean updateMember(int id, String nama, String gender, String hp, String alamat, String tipe,
            int packageId) {
        String q = "SELECT durasi_hari FROM membership_packages WHERE package_id=? AND is_active=1";
        try (Connection c = Koneksi.getConnection()) {
            int days;
            try (PreparedStatement p = c.prepareStatement(q)) {
                p.setInt(1, packageId);
                try (ResultSet r = p.executeQuery()) {
                    if (!r.next())
                        return false;
                    days = r.getInt(1);
                }
            }
            LocalDate now = LocalDate.now();
            String u = "UPDATE members SET nama_member=?,jenis_kelamin=?,nomor_hp=?,alamat=?,tipe_member=?,package_id=?,tanggal_mulai=?,tanggal_berakhir=?,status_membership='AKTIF' WHERE member_id=?";
            try (PreparedStatement p = c.prepareStatement(u)) {
                p.setString(1, nama);
                p.setString(2, gender);
                p.setString(3, hp);
                p.setString(4, alamat);
                p.setString(5, tipe);
                p.setInt(6, packageId);
                p.setDate(7, java.sql.Date.valueOf(now));
                p.setDate(8, java.sql.Date.valueOf(now.plusDays(days - 1L)));
                p.setInt(9, id);
                return p.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah anggota: " + e.getMessage(), e);
        }
    }

    public int updateExpiredMemberships() {
        String sql = "UPDATE members SET status_membership='EXPIRED' WHERE status_membership='AKTIF' AND tanggal_berakhir<CURDATE()";
        try (Connection c = Koneksi.getConnection(); Statement st = c.createStatement()) {
            return st.executeUpdate(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Gagal memperbarui status membership kedaluwarsa: " + e.getMessage(), e);
        }
    }

    public boolean hapusMember(int id) {
        // Hapus seluruh data turunan dalam satu transaksi agar tidak tertahan foreign
        // key.
        // Payments dihapus lebih dahulu karena dapat merujuk ke booking.
        String[] sql = {
                "DELETE FROM payments WHERE member_id=?",
                "DELETE FROM attendance WHERE member_id=?",
                "DELETE FROM bookings WHERE member_id=?",
                "DELETE FROM members WHERE member_id=?"
        };
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                int deletedMember = 0;
                for (int i = 0; i < sql.length; i++) {
                    try (PreparedStatement q = c.prepareStatement(sql[i])) {
                        q.setInt(1, id);
                        int affected = q.executeUpdate();
                        if (i == sql.length - 1)
                            deletedMember = affected;
                    }
                }
                c.commit();
                return deletedMember > 0;
            } catch (Exception e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        } catch (Exception e) {
            throw new RuntimeException("Penghapusan anggota dan seluruh riwayat gagal: " + e.getMessage(), e);
        }
    }

    public int count() {
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery("SELECT COUNT(*) FROM members")) {
            r.next();
            return r.getInt(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
