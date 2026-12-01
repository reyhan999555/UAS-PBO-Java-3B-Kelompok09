package dao;

import database.Koneksi;
import java.sql.*;
import java.time.*;
import java.util.*;

public class BookingDAO {
    public List<String[]> getTrainers() {
        List<String[]> data = new ArrayList<>();
        String sql = "SELECT trainer_id,nama_trainer,tarif_sesi FROM trainers " +
                "WHERE status='AKTIF' ORDER BY nama_trainer";
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            while (r.next())
                data.add(new String[] {
                        r.getString("trainer_id"), r.getString("nama_trainer"),
                        r.getString("tarif_sesi")
                });
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return data;
    }

    public List<String[]> getMembers() {
        List<String[]> data = new ArrayList<>();
        String sql = "SELECT m.member_id,m.kode_member,m.nama_member FROM members m " +
                "WHERE m.status_membership='AKTIF' AND m.tanggal_berakhir>=CURDATE() " +
                "AND EXISTS (SELECT 1 FROM payments p WHERE p.member_id=m.member_id " +
                "AND p.jenis_pembayaran='MEMBERSHIP' AND p.status_pembayaran='LUNAS') " +
                "ORDER BY m.member_id ASC";
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            while (r.next())
                data.add(new String[] {
                        r.getString("member_id"), r.getString("kode_member"),
                        r.getString("nama_member")
                });
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return data;
    }

    public boolean tambah(int member, int trainer, LocalDate date, LocalTime time,
            int duration, double cost) throws SQLException {
        String overlap = "SELECT COUNT(*) FROM bookings WHERE trainer_id=? " +
                "AND tanggal_booking=? AND status_booking IN ('PENDING','DIKONFIRMASI') " +
                "AND (? < ADDTIME(jam_mulai,SEC_TO_TIME(durasi_menit*60))) " +
                "AND (ADDTIME(?,SEC_TO_TIME(?*60)) > jam_mulai)";
        try (Connection c = Koneksi.getConnection()) {
            try (PreparedStatement p = c.prepareStatement(overlap)) {
                p.setInt(1, trainer);
                p.setDate(2, java.sql.Date.valueOf(date));
                p.setTime(3, Time.valueOf(time));
                p.setTime(4, Time.valueOf(time));
                p.setInt(5, duration);
                try (ResultSet r = p.executeQuery()) {
                    r.next();
                    if (r.getInt(1) > 0)
                        throw new SQLException("Jadwal trainer bentrok.");
                }
            }
            String sql = "INSERT INTO bookings(member_id,trainer_id,tanggal_booking," +
                    "jam_mulai,durasi_menit,total_biaya,status_booking) VALUES(?,?,?,?,?,?,?)";
            try (PreparedStatement p = c.prepareStatement(sql)) {
                p.setInt(1, member);
                p.setInt(2, trainer);
                p.setDate(3, java.sql.Date.valueOf(date));
                p.setTime(4, Time.valueOf(time));
                p.setInt(5, duration);
                p.setDouble(6, cost);
                p.setString(7, "PENDING");
                return p.executeUpdate() > 0;
            }
        }
    }

    // Encapsulation / Data Access: perubahan status booking dipusatkan di DAO.
    // Validasi status dilakukan sebelum perintah UPDATE dikirim ke database.
    public boolean ubahStatus(int bookingId, String status) throws SQLException {
        Set<String> statusValid = new HashSet<>(Arrays.asList(
                "PENDING", "DIKONFIRMASI", "DIBATALKAN"));
        if (!statusValid.contains(status)) {
            throw new IllegalArgumentException("Status booking tidak valid.");
        }
        String sql = "UPDATE bookings SET status_booking=? WHERE booking_id=?";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, status);
            p.setInt(2, bookingId);
            return p.executeUpdate() > 0;
        }
    }

    // ID yang ditampilkan adalah ID anggota; booking_id hanya dipakai internal
    // untuk update status.
    public List<Object[]> list() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT m.member_id,m.kode_member,m.nama_member," +
                "t.nama_trainer,b.tanggal_booking,b.jam_mulai,b.durasi_menit," +
                "b.total_biaya,b.status_booking,b.booking_id " +
                "FROM bookings b JOIN members m ON b.member_id=m.member_id " +
                "JOIN trainers t ON b.trainer_id=t.trainer_id " +
                "ORDER BY b.tanggal_booking DESC,b.jam_mulai DESC";
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            while (r.next())
                data.add(new Object[] {
                        r.getInt("member_id"), r.getString("kode_member"),
                        r.getString("nama_member"), r.getString("nama_trainer"),
                        r.getDate("tanggal_booking"), r.getTime("jam_mulai"),
                        r.getInt("durasi_menit"), r.getDouble("total_biaya"),
                        r.getString("status_booking"), r.getInt("booking_id")
                });
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return data;
    }
}
