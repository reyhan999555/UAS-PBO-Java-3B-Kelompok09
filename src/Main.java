import dao.MemberDAO;
import javax.swing.*;
import util.UITheme;
import view.LoginFrame;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            // Perbarui status membership yang masa berlakunya sudah lewat saat aplikasi
            // dibuka.
            try {
                int expired = new MemberDAO().updateExpiredMemberships();
                if (expired > 0)
                    System.out.println("Membership otomatis EXPIRED: " + expired + " anggota.");
            } catch (Exception ex) {
                System.err.println("Pembaruan status EXPIRED belum berhasil: " + ex.getMessage());
            }
            // Default warna dipasang setelah Look & Feel agar tidak ditimpa tema Windows.
            UITheme.installGlobalDefaults();
            new LoginFrame().setVisible(true);
        });
    }
}
