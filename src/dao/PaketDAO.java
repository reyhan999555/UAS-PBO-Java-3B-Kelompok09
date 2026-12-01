package dao;

import database.Koneksi;
import java.sql.*;
import java.util.*;
import model.PaketMembership;

public class PaketDAO {
    public List<PaketMembership> getPaketAktif() {
        List<PaketMembership> out = new ArrayList<>();
        String q = "SELECT * FROM membership_packages WHERE is_active=1 ORDER BY durasi_hari";
        try (Connection c = Koneksi.getConnection();
                PreparedStatement p = c.prepareStatement(q);
                ResultSet r = p.executeQuery()) {
            while (r.next())
                out.add(new PaketMembership(r.getInt("package_id"), r.getString("nama_paket"), r.getInt("durasi_hari"),
                        r.getDouble("harga"), r.getString("deskripsi"), r.getBoolean("is_active")));
        } catch (SQLException e) {
            throw new RuntimeException("Gagal memuat paket: " + e.getMessage(), e);
        }
        return out;
    }
}
