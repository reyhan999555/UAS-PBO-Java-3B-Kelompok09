package dao;

import database.Koneksi;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class PembayaranDAO {
    public List<String[]> getMembers() {
        List<String[]> data = new ArrayList<>();
        String sql = "SELECT member_id,kode_member,nama_member,tipe_member FROM members ORDER BY nama_member";
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            while (r.next())
                data.add(new String[] { r.getString(1), r.getString(2), r.getString(3), r.getString(4) });
        } catch (SQLException e) {
            throw new RuntimeException("Gagal memuat anggota: " + e.getMessage(), e);
        }
        return data;
    }

    public double getHargaMembership(int packageId, String tipe, double fallback) {
        boolean vip = "VIP".equalsIgnoreCase(tipe == null ? "" : tipe.trim());
        String sql = "SELECT mp.nama_paket, mpp.harga_regular, mpp.harga_vip "
                + "FROM membership_packages mp "
                + "LEFT JOIN membership_package_prices mpp ON mpp.package_id=mp.package_id "
                + "WHERE mp.package_id=?";
        try (Connection c = Koneksi.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, packageId);
            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    double value = r.getDouble(vip ? "harga_vip" : "harga_regular");
                    if (!r.wasNull())
                        return value;
                    return hargaDefault(r.getString("nama_paket"), vip, fallback);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil harga membership: " + e.getMessage(), e);
        }
        return fallback;
    }

    private double hargaDefault(String namaPaket, boolean vip, double fallback) {
        String nama = namaPaket == null ? "" : namaPaket.trim().toLowerCase(Locale.ROOT);
        switch (nama) {
            case "harian":
                return vip ? 40000 : 30000;
            case "mingguan":
                return vip ? 130000 : 100000;
            case "bulanan":
                return vip ? 350000 : 250000;
            case "tiga bulan":
                return vip ? 900000 : 650000;
            case "tahunan":
                return vip ? 3000000 : 2200000;
            default:
                return fallback;
        }
    }

    public boolean tambah(int member, Integer booking, String jenis, double jumlah, String metode, String status) {
        String sql = "INSERT INTO payments(kode_transaksi,member_id,booking_id,jenis_pembayaran,jumlah_bayar,metode_pembayaran,tanggal_bayar,status_pembayaran) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection c = Koneksi.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, "TRX-" + System.currentTimeMillis());
            p.setInt(2, member);
            if (booking == null)
                p.setNull(3, Types.INTEGER);
            else
                p.setInt(3, booking);
            p.setString(4, jenis);
            p.setBigDecimal(5, java.math.BigDecimal.valueOf(jumlah));
            p.setString(6, metode);
            p.setDate(7, java.sql.Date.valueOf(LocalDate.now()));
            p.setString(8, status);
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menyimpan pembayaran: " + e.getMessage(), e);
        }
    }

    public List<Object[]> list() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT p.member_id,p.kode_transaksi,m.nama_member,p.jenis_pembayaran,p.jumlah_bayar,p.metode_pembayaran,p.tanggal_bayar,p.status_pembayaran "
                + "FROM payments p JOIN members m ON p.member_id=m.member_id ORDER BY p.payment_id DESC";
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            while (r.next())
                data.add(new Object[] { r.getInt(1), r.getString(2), r.getString(3), r.getString(4), r.getBigDecimal(5),
                        r.getString(6), r.getDate(7), r.getString(8) });
        } catch (SQLException e) {
            throw new RuntimeException("Gagal memuat riwayat pembayaran: " + e.getMessage(), e);
        }
        return data;
    }
}
