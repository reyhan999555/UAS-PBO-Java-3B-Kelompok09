package view;

import database.Koneksi;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.*;
import util.ImageBackgroundPanel;
import util.ImageBanner;
import util.UITheme;

// Inheritance (Pewarisan): form mewarisi kemampuan dasar window dari JFrame.

public class Dashboard extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar kelas.
    private JLabel pageTitle;
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar kelas.
    private JLabel memberValue, activeValue, bookingValue, revenueValue;

    // Encapsulation (Enkapsulasi): komponen/state disimpan sebagai atribut private dan dikelola oleh kelas.
    private final Color ink = new Color(213, 220, 227);
    private final Color navy = new Color(213, 220, 227);
    private final Color blueWash = new Color(37, 45, 55);
    private final Color canvas = new Color(23, 28, 35);
    private final Color line = new Color(66, 77, 89);

    public Dashboard() {
        setTitle("FITZONE GYM | Membership & Booking Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1120, 720));
        setSize(1320, 820);
        setLocationRelativeTo(null);
        getContentPane().setBackground(canvas);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);
        add(buildWorkspace(), BorderLayout.CENTER);
        showPage("Dashboard");
        refreshStats();
    }

    private JPanel buildSidebar() {
        JPanel side = new ImageBackgroundPanel("/assets/images/background-dashboard-lifter.png",
            new BorderLayout(), 0.82f, 0.60f);
        side.setBackground(blueWash);
        side.setPreferredSize(new Dimension(218, 0));
        side.setBorder(new EmptyBorder(25, 18, 20, 18));

        JPanel brand = new JPanel();
        brand.setOpaque(false);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        JLabel mark = new JLabel("FZ / 01");
        mark.setFont(new Font("Segoe UI", Font.BOLD, 11));
        mark.setForeground(navy);
        JLabel name = new JLabel("FITZONE");
        name.setFont(new Font("Segoe UI", Font.BOLD, 27));
        name.setForeground(navy);
        JLabel descriptor = new JLabel("FITNESS MANAGEMENT");
        descriptor.setFont(new Font("Segoe UI", Font.PLAIN, 9));
        descriptor.setForeground(ink);
        brand.add(mark);
        brand.add(Box.createVerticalStrut(8));
        brand.add(name);
        brand.add(Box.createVerticalStrut(2));
        brand.add(descriptor);

        JPanel nav = new JPanel();
        nav.setOpaque(false);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        JLabel section = new JLabel("WORKSPACE");
        section.setFont(new Font("Segoe UI", Font.BOLD, 10));
        section.setForeground(UITheme.ACCENT);
        section.setBorder(new EmptyBorder(0, 8, 12, 0));
        nav.add(section);
        addNav(nav, "Dashboard", "01");
        addNav(nav, "Data Anggota", "02");
        addNav(nav, "Booking Trainer", "03");
        addNav(nav, "Pembayaran", "04");
        addNav(nav, "Presensi", "05");

        JPanel foot = new JPanel();
        foot.setOpaque(false);
        foot.setLayout(new BoxLayout(foot, BoxLayout.Y_AXIS));
        foot.add(new JSeparator());
        foot.add(Box.createVerticalStrut(12));
        JLabel version = new JLabel("FITZONE GYM  /  UAS PROJECT");
        version.setFont(new Font("Segoe UI", Font.BOLD, 9));
        version.setForeground(UITheme.ACCENT);
        JLabel version2 = new JLabel("Membership & Booking System");
        version2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        version2.setForeground(ink);
        foot.add(version);
        foot.add(Box.createVerticalStrut(4));
        foot.add(version2);

        side.add(brand, BorderLayout.NORTH);
        side.add(nav, BorderLayout.CENTER);
        side.add(foot, BorderLayout.SOUTH);
        return side;
    }

    private void addNav(JPanel nav, String label, String number) {
        JButton b = new JButton("<html><span style='color:#C6F54B'>" + number +
            "</span>&nbsp;&nbsp;&nbsp;" + label + "</html>");
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setForeground(UITheme.TEXT);
        b.setBackground(new Color(37, 45, 55));
        b.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        b.setBorder(new CompoundBorder(new LineBorder(new Color(66,77,89),1,true),
                                       new EmptyBorder(10, 9, 10, 9)));
        b.setFocusPainted(false);
        b.setContentAreaFilled(true);
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> showPage(label));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(new Color(55, 67, 78));
                b.setForeground(UITheme.TEXT);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(new Color(37, 45, 55));
                b.setForeground(UITheme.TEXT);
            }
        });
        nav.add(b);
        nav.add(Box.createVerticalStrut(5));
    }

    private JPanel buildWorkspace() {
        JPanel workspace = new ImageBackgroundPanel("/assets/images/background-gym-equipment.png",
            new BorderLayout(), 0.84f, 0.58f);
        workspace.setBackground(canvas);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.setBackground(UITheme.PANEL);
        top.setBorder(new EmptyBorder(17, 30, 17, 30));
        pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 21));
        pageTitle.setForeground(UITheme.TEXT);
        JLabel admin = new JLabel("ADMIN  /  FITZONE");
        admin.setFont(new Font("Segoe UI", Font.BOLD, 10));
        admin.setForeground(UITheme.ACCENT);
        top.add(pageTitle, BorderLayout.WEST);
        top.add(admin, BorderLayout.EAST);

        content.setBackground(canvas);
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(25, 30, 28, 30));
        content.add(buildDashboard(), "Dashboard");
        content.add(new FormMember(), "Data Anggota");
        content.add(new FormBooking(), "Booking Trainer");
        content.add(new FormPembayaran(), "Pembayaran");
        content.add(new FormPresensi(), "Presensi");

        workspace.add(top, BorderLayout.NORTH);
        workspace.add(content, BorderLayout.CENTER);
        return workspace;
    }

    private JPanel buildDashboard() {
        JPanel page = new JPanel(new BorderLayout(0, 20));
        page.setBackground(canvas);
        page.setOpaque(false);

        JPanel intro = new JPanel(new BorderLayout());
        intro.setBackground(canvas);
        intro.setOpaque(false);
        JPanel words = new JPanel();
        words.setOpaque(false);
        words.setLayout(new BoxLayout(words, BoxLayout.Y_AXIS));
        JLabel eyebrow = new JLabel("OVERVIEW  /  OPERASIONAL HARIAN");
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        eyebrow.setForeground(UITheme.MUTED);
        JLabel headline = new JLabel("Fasilkom.");
        headline.setFont(new Font("Segoe UI", Font.BOLD, 28));
        headline.setForeground(UITheme.ACCENT);
        JLabel sub = new JLabel("Pantau anggota, sesi latihan, pembayaran, dan kehadiran dalam satu tempat.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(UITheme.MUTED);
        words.add(eyebrow);
        words.add(Box.createVerticalStrut(7));
        words.add(headline);
        words.add(Box.createVerticalStrut(5));
        words.add(sub);

        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", new Locale("id","ID")));
        JLabel dateLabel = new JLabel("<html><div style='text-align:right'><b>HARI INI</b><br>" + date + "</div></html>");
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        dateLabel.setForeground(new Color(174,183,194));
        dateLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        intro.add(words, BorderLayout.WEST);
        intro.add(dateLabel, BorderLayout.EAST);

        JPanel metrics = new JPanel(new GridLayout(1,4,0,0));
        metrics.setBackground(UITheme.PANEL);
        metrics.setBorder(new CompoundBorder(new LineBorder(line,1), new EmptyBorder(17,8,17,8)));
        memberValue = new JLabel("0");
        activeValue = new JLabel("0");
        bookingValue = new JLabel("0");
        revenueValue = new JLabel("Rp0");
        metrics.add(metric("01  /  TOTAL ANGGOTA", memberValue, "Seluruh anggota terdaftar"));
        metrics.add(metric("02  /  MEMBERSHIP AKTIF", activeValue, "Masa keanggotaan berjalan"));
        metrics.add(metric("03  /  BOOKING HARI INI", bookingValue, "Sesi trainer hari ini"));
        metrics.add(metric("04  /  PENDAPATAN LUNAS", revenueValue, "Akumulasi pembayaran lunas"));

        JPanel middle = new JPanel(new GridLayout(1,2,16,0));
        middle.setBackground(canvas); middle.setOpaque(false);
        middle.add(buildFeaturePanel());
        middle.add(buildQuickPanel());

        JPanel lower = new JPanel(new BorderLayout());
        lower.setBackground(canvas); lower.setOpaque(false);
        JLabel foot = new JLabel("FITZONE  —  KEEP MOVING. KEEP IMPROVING.");
        foot.setFont(new Font("Segoe UI", Font.BOLD, 10));
        foot.setForeground(UITheme.MUTED);
        lower.add(foot, BorderLayout.WEST);

        JPanel stack = new JPanel();
        stack.setBackground(canvas); stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.add(intro);
        stack.add(Box.createVerticalStrut(22));
        stack.add(metrics);
        stack.add(Box.createVerticalStrut(18));
        stack.add(middle);
        stack.add(Box.createVerticalStrut(18));
        stack.add(lower);
        page.add(stack, BorderLayout.NORTH);
        return page;
    }

    private JPanel metric(String label, JLabel value, String note) {
        JPanel p = new JPanel();
        p.setBackground(UITheme.PANEL);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(new EmptyBorder(3,17,3,12));
        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI",Font.BOLD,9));
        l.setForeground(new Color(174,183,194));
        value.setFont(new Font("Segoe UI",Font.BOLD,27));
        value.setForeground(UITheme.ACCENT);
        JLabel n = new JLabel(note);
        n.setFont(new Font("Segoe UI",Font.PLAIN,10));
        n.setForeground(UITheme.ACCENT);
        p.add(l); p.add(Box.createVerticalStrut(8)); p.add(value);
        p.add(Box.createVerticalStrut(4)); p.add(n);
        return p;
    }

    private JPanel buildFeaturePanel() {
        // Background gym dibuat redup dan diberi lapisan terang agar teks tetap terbaca.
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UITheme.PANEL);
        wrapper.setBorder(new LineBorder(line, 1));
        wrapper.add(new ImageBanner("/assets/images/background-booking-training.png",
            "FITZONE — KEEP MOVING.",
            "Kelola anggota, sesi latihan, pembayaran, dan presensi dalam satu tempat.", 190),
            BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildQuickPanel() {
        JPanel p = new JPanel(new BorderLayout(0,12));
        p.setBackground(UITheme.PANEL);
        p.setBorder(new CompoundBorder(new LineBorder(line,1),new EmptyBorder(19,20,19,20)));
        JLabel title = new JLabel("AKSES CEPAT");
        title.setFont(new Font("Segoe UI",Font.BOLD,11));
        title.setForeground(navy);
        JPanel actions = new JPanel(new GridLayout(4,1,0,8));
        actions.setBackground(UITheme.PANEL);
        actions.add(quickButton("01   Tambah anggota baru", "Data Anggota"));
        actions.add(quickButton("02   Buat booking trainer", "Booking Trainer"));
        actions.add(quickButton("03   Catat pembayaran", "Pembayaran"));
        actions.add(quickButton("04   Input presensi", "Presensi"));
        p.add(title,BorderLayout.NORTH);
        p.add(actions,BorderLayout.CENTER);
        return p;
    }

    private JButton quickButton(String label, String page) {
        JButton b = new JButton(label);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(new Font("Segoe UI",Font.BOLD,11));
        b.setForeground(UITheme.TEXT);
        b.setBackground(new Color(37,45,55));
        b.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(true);
        b.setBorder(new CompoundBorder(new LineBorder(line,1),new EmptyBorder(9,12,9,12)));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> showPage(page));
        return b;
    }

    private void showPage(String name) {
        pageTitle.setText(name);
        cardLayout.show(content,name);
        if ("Dashboard".equals(name)) refreshStats();
        if ("Pembayaran".equals(name)) {
            for (Component c : content.getComponents())
                if (c instanceof FormPembayaran) ((FormPembayaran)c).refreshData();
        }
        if ("Booking Trainer".equals(name)) {
            for (Component c : content.getComponents())
                if (c instanceof FormBooking) ((FormBooking)c).refreshData();
        }
        if ("Presensi".equals(name)) {
            for (Component c : content.getComponents())
                if (c instanceof FormPresensi) ((FormPresensi)c).refreshData();
        }
    }

    private void refreshStats() {
        try (Connection c=Koneksi.getConnection(); Statement s=c.createStatement()) {
            memberValue.setText(queryCount(s,"SELECT COUNT(*) FROM members"));
            activeValue.setText(queryCount(s,"SELECT COUNT(*) FROM members WHERE status_membership='AKTIF' AND tanggal_berakhir>=CURDATE()"));
            bookingValue.setText(queryCount(s,"SELECT COUNT(*) FROM bookings WHERE tanggal_booking=CURDATE()"));
            try(ResultSet r=s.executeQuery("SELECT COALESCE(SUM(jumlah_bayar),0) FROM payments WHERE status_pembayaran='LUNAS'")) {
                if(r.next()) revenueValue.setText("Rp"+String.format("%,.0f",r.getDouble(1)));
            }
        } catch(Exception e) {
            memberValue.setText("—"); activeValue.setText("—");
            bookingValue.setText("—"); revenueValue.setText("—");
        }
    }

    private String queryCount(Statement s,String sql)throws SQLException {
        try(ResultSet r=s.executeQuery(sql)){r.next();return String.valueOf(r.getInt(1));}
    }
}
