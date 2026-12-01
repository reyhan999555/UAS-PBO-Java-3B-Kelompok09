package dao;

import database.Koneksi;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PresensiDAO {
    public List<String[]> getMembers() {
        List<String[]> data = new ArrayList<>();
        String sql = "SELECT member_id,kode_member,nama_member FROM members " +
                "WHERE status_membership='AKTIF' AND tanggal_mulai<=CURDATE() " +
                "AND tanggal_berakhir>=CURDATE() ORDER BY nama_member";
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            while (r.next())
                data.add(new String[] {
                        r.getString(1), r.getString(2), r.getString(3)
                });
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return data;
    }

    public boolean checkin(int memberId) {
        String sql = "INSERT INTO attendance(member_id,tanggal,jam_checkin) VALUES(?,?,?)";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, memberId);
            p.setDate(2, java.sql.Date.valueOf(LocalDate.now()));
            p.setTime(3, Time.valueOf(LocalTime.now()));
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Check-in gagal: " + e.getMessage(), e);
        }
    }

    // Check-out menggunakan ID Anggota dan menutup sesi check-in aktif yang paling
    // baru.
    public boolean checkout(int memberId) {
        String sql = "UPDATE attendance SET jam_checkout=? " +
                "WHERE member_id=? AND jam_checkout IS NULL " +
                "ORDER BY attendance_id DESC LIMIT 1";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement p = c.prepareStatement(sql)) {
            p.setTime(1, Time.valueOf(LocalTime.now()));
            p.setInt(2, memberId);
            return p.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Check-out gagal: " + e.getMessage(), e);
        }
    }

    public List<Object[]> list() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT a.member_id,m.nama_member,a.tanggal," +
                "a.jam_checkin,a.jam_checkout FROM attendance a " +
                "JOIN members m ON a.member_id=m.member_id " +
                "ORDER BY a.attendance_id DESC";
        try (Connection c = Koneksi.getConnection();
                Statement s = c.createStatement();
                ResultSet r = s.executeQuery(sql)) {
            while (r.next())
                data.add(new Object[] {
                        r.getInt(1), r.getString(2), r.getDate(3),
                        r.getTime(4), r.getTime(5)
                });
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return data;
    }
}
