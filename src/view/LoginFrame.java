package view;

import util.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.Arrays;

/** Layar autentikasi awal FITZONE GYM. */
// Inheritance (Pewarisan): LoginFrame mewarisi kemampuan dasar window dari JFrame.
public class LoginFrame extends JFrame {
    // Encapsulation (Enkapsulasi): komponen dan status login dibatasi sebagai atribut private.
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JLabel usernameStatus = new JLabel(" ");
    private final JLabel passwordStatus = new JLabel(" ");
    private final JLabel message = new JLabel("Masukkan akun untuk melanjutkan.");
    private final JButton loginButton = new JButton("MASUK KE FITZONE");
    private final JPanel formCard = new JPanel();
    private boolean passwordVisible;

    public LoginFrame() {
        setTitle("FITZONE GYM | Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setMinimumSize(new Dimension(1000, 650));
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2, 0, 0));
        getContentPane().setBackground(UITheme.BG);
        add(buildVisualPanel());
        add(buildLoginPanel());
    }

    private JPanel buildVisualPanel() {
        // Foto latihan gym dimuat melalui resource proyek, bukan emoji atau simbol font.
        return new GymPhotoPanel();
    }

    private JPanel buildLoginPanel() {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(UITheme.BG);

        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setBackground(UITheme.PANEL);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER, 1, true),
                new EmptyBorder(38, 40, 38, 40)));
        formCard.setPreferredSize(new Dimension(410, 455));
        formCard.setMinimumSize(new Dimension(410, 455));
        formCard.setMaximumSize(new Dimension(410, 455));
        formCard.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel eyebrow = new JLabel("MEMBERSHIP MANAGEMENT");
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        eyebrow.setForeground(UITheme.ACCENT);
        JLabel title = new JLabel("Welcome Back");
        title.setFont(new Font("Segoe UI", Font.BOLD, 29));
        title.setForeground(UITheme.TEXT);
        JLabel desc = new JLabel("Login untuk mengakses dashboard gym.");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        desc.setForeground(UITheme.MUTED);

        formCard.add(eyebrow);
        formCard.add(Box.createVerticalStrut(8));
        formCard.add(title);
        formCard.add(Box.createVerticalStrut(5));
        formCard.add(desc);
        formCard.add(Box.createVerticalStrut(25));

        formCard.add(fieldLabel("USERNAME"));
        formCard.add(Box.createVerticalStrut(5));
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        styleInput(usernameField);
        formCard.add(usernameField);
        usernameStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        usernameStatus.setForeground(UITheme.MUTED);
        usernameStatus.setIconTextGap(6);
        formCard.add(usernameStatus);
        formCard.add(Box.createVerticalStrut(12));

        formCard.add(fieldLabel("PASSWORD"));
        formCard.add(Box.createVerticalStrut(5));
        JPanel passwordRow = new JPanel(new BorderLayout(8, 0));
        passwordRow.setBackground(UITheme.PANEL);
        passwordRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordRow.setPreferredSize(new Dimension(330, 44));
        passwordRow.setMaximumSize(new Dimension(330, 44));
        passwordRow.setMinimumSize(new Dimension(330, 44));
        styleInput(passwordField);
        passwordField.setPreferredSize(new Dimension(270, 44));
        passwordRow.add(passwordField, BorderLayout.CENTER);

        // Tombol ikon mata digambar sendiri agar tidak bergantung pada font/emoji sistem.
        JButton toggle = new JButton(new EyeIcon(false));
        toggle.setToolTipText("Tampilkan password");
        toggle.getAccessibleContext().setAccessibleName("Tampilkan atau sembunyikan password");
        toggle.setForeground(UITheme.ACCENT);
        toggle.setBackground(UITheme.INPUT);
        toggle.setFocusPainted(false);
        toggle.setBorder(BorderFactory.createLineBorder(UITheme.BORDER, 1, true));
        toggle.setPreferredSize(new Dimension(48, 44));
        toggle.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        toggle.addActionListener(e -> {
            passwordVisible = !passwordVisible;
            passwordField.setEchoChar(passwordVisible ? (char) 0 : '\u2022');
            toggle.setIcon(new EyeIcon(passwordVisible));
            toggle.setToolTipText(passwordVisible ? "Sembunyikan password" : "Tampilkan password");
        });
        passwordRow.add(toggle, BorderLayout.EAST);
        formCard.add(passwordRow);

        passwordStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        passwordStatus.setForeground(UITheme.MUTED);
        passwordStatus.setIconTextGap(6);
        formCard.add(passwordStatus);
        formCard.add(Box.createVerticalStrut(18));

        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        loginButton.setForeground(new Color(23, 28, 35));
        loginButton.setBackground(UITheme.ACCENT);
        loginButton.setOpaque(true);
        loginButton.setContentAreaFilled(true);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createLineBorder(UITheme.ACCENT, 1, true));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setPreferredSize(new Dimension(330, 46));
        loginButton.setMaximumSize(new Dimension(330, 46));
        loginButton.setMinimumSize(new Dimension(330, 46));
        loginButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(this::attemptLogin);
        formCard.add(loginButton);
        formCard.add(Box.createVerticalStrut(12));

        message.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        message.setForeground(UITheme.MUTED);
        formCard.add(message);
        // Keterangan akun demo sengaja dihilangkan dari layar login.

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 20, 20, 20);
        outer.add(formCard, gbc);
        return outer;
    }

    private JLabel fieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 10));
        label.setForeground(UITheme.ACCENT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void styleInput(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(UITheme.TEXT);
        field.setCaretColor(UITheme.ACCENT);
        field.setBackground(UITheme.INPUT);
        field.setCaretColor(UITheme.ACCENT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                new EmptyBorder(10, 12, 10, 12)));
        field.setPreferredSize(new Dimension(330, 44));
        field.setMaximumSize(new Dimension(330, 44));
        field.setMinimumSize(new Dimension(330, 44));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void attemptLogin(ActionEvent event) {
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();
        boolean userOk = "admin".equals(username);
        boolean passOk = Arrays.equals(password, "fitzone123".toCharArray());
        setStatus(usernameStatus, userOk, "Username");
        setStatus(passwordStatus, passOk, "Password");
        if (userOk && passOk) {
            message.setForeground(UITheme.MUTED);
            message.setText("Login berhasil. Membuka dashboard...");
            loginButton.setEnabled(false);
            Timer timer = new Timer(450, e -> { dispose(); new Dashboard().setVisible(true); });
            timer.setRepeats(false);
            timer.start();
        } else {
            message.setForeground(UITheme.MUTED);
            message.setText("Username atau password tidak sesuai.");
            shakeForm();
        }
        Arrays.fill(password, '\0');
    }

    private void setStatus(JLabel label, boolean valid, String field) {
        label.setIcon(new StatusIcon(valid));
        label.setText(valid ? field + " sesuai" : field + " tidak sesuai");
        label.setForeground(valid ? new Color(91, 205, 130) : new Color(255, 105, 105));
    }

    private void shakeForm() {
        Point origin = getLocation();
        final int[] step = {0};
        Timer timer = new Timer(22, null);
        timer.addActionListener(e -> {
            int[] offsets = {0, -9, 9, -7, 7, -4, 4, 0};
            setLocation(origin.x + offsets[Math.min(step[0], offsets.length - 1)], origin.y);
            step[0]++;
            if (step[0] >= offsets.length) { ((Timer) e.getSource()).stop(); setLocation(origin); }
        });
        timer.start();
    }

    // Ikon status vector agar centang/silang tetap terlihat di semua sistem operasi.
    private static class StatusIcon implements Icon {
        private final boolean valid;
        StatusIcon(boolean valid) { this.valid = valid; }
        public int getIconWidth() { return 16; }
        public int getIconHeight() { return 16; }
        public void paintIcon(Component c, Graphics graphics, int x, int y) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(UITheme.NAVY_LIGHT);
            g.fillOval(x + 1, y + 1, 14, 14);
            g.setColor(UITheme.NAVY);
            g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            if (valid) {
                g.drawLine(x + 4, y + 8, x + 7, y + 11);
                g.drawLine(x + 7, y + 11, x + 12, y + 5);
            } else {
                g.drawLine(x + 5, y + 5, x + 11, y + 11);
                g.drawLine(x + 11, y + 5, x + 5, y + 11);
            }
            g.dispose();
        }
    }

    // Ikon mata dan mata dicoret dibuat vector, tanpa karakter Unicode.
    private static class EyeIcon implements Icon {
        private final boolean crossed;
        EyeIcon(boolean crossed) { this.crossed = crossed; }
        public int getIconWidth() { return 22; }
        public int getIconHeight() { return 22; }
        public void paintIcon(Component c, Graphics graphics, int x, int y) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(UITheme.NAVY);
            g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.drawArc(x + 2, y + 5, 18, 12, 0, 180);
            g.drawArc(x + 2, y + 5, 18, 12, 180, 180);
            g.drawOval(x + 8, y + 8, 6, 6);
            if (crossed) {
                g.setStroke(new BasicStroke(2.1f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawLine(x + 3, y + 3, x + 19, y + 19);
            }
            g.dispose();
        }
    }

    // Panel foto gym memakai dua gambar referensi dengan overlay navy agar tulisan FITZONE tetap terbaca.
    private static class GymPhotoPanel extends JPanel {
        private final Image topPhoto = loadImage("/assets/fitzone_go_big.jpg");
        private final Image bottomPhoto = loadImage("/assets/fitzone_prove_them_wrong.jpg");

        GymPhotoPanel() { setBackground(UITheme.NAVY); }

        private static Image loadImage(String path) {
            URL url = GymPhotoPanel.class.getResource(path);
            return url == null ? null : new ImageIcon(url).getImage();
        }

        private void drawCover(Graphics2D g, Image image, int x, int y, int w, int h) {
            if (image == null) return;
            int iw = image.getWidth(this), ih = image.getHeight(this);
            if (iw <= 0 || ih <= 0) return;
            double scale = Math.max((double) w / iw, (double) h / ih);
            int sw = (int) (iw * scale), sh = (int) (ih * scale);
            int sx = x + (w - sw) / 2, sy = y + (h - sh) / 2;
            g.drawImage(image, sx, sy, sw, sh, this);
        }

        @Override protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            int half = h / 2;
            drawCover(g, topPhoto, 0, 0, w, half + 30);
            drawCover(g, bottomPhoto, 0, half - 20, w, h - half + 20);

            // Lapisan gelap membuat foto lebih dramatis dan kontras dengan teks soft gray.
            g.setColor(new Color(7, 24, 48, 168));
            g.fillRect(0, 0, w, h);
            g.setColor(new Color(7, 24, 48, 105));
            g.fillRect(0, half - 20, w, h - half + 20);

            g.setColor(UITheme.TEXT);
            g.setFont(new Font("Segoe UI", Font.BOLD, 39));
            g.drawString("FITZONE", 42, 78);
            g.setFont(new Font("Segoe UI", Font.BOLD, 18));
            g.drawString("FITZONE  •  TRAIN HARD", 44, 108);
            g.setFont(new Font("Segoe UI", Font.BOLD, 26));
            g.drawString("FITZONE", 42, h - 54);
            g.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            g.drawString("MEMBERSHIP  •  TRAINING  •  PERFORMANCE", 44, h - 30);
            g.dispose();
        }
    }
}
