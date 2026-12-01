import database.Koneksi;
import java.sql.Connection;

public class TestKoneksi {
    public static void main(String[] args) {
        try (Connection c = Koneksi.getConnection()) {
            System.out.println("KONEKSI FITZONE GYM BERHASIL!");
            System.out.println("Database: db_fitzone");
        } catch (Exception e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
