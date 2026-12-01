package view;

import util.UITheme;
import util.ImageBackgroundPanel;
import dao.PembayaranDAO;
import dao.PaketDAO;
import model.PaketMembership;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class FormPembayaran extends JPanel {
    private final JComboBox<String> member = new JComboBox<>();
    private final JComboBox<String> jenis = new JComboBox<>(new String[]{"MEMBERSHIP", "TRAINER"});
    private final JComboBox<String> tipe = new JComboBox<>(new String[]{"REGULAR", "VIP"});
    private final JComboBox<String> paket = new JComboBox<>();
    private final JComboBox<String> metode = new JComboBox<>(new String[]{"TUNAI", "TRANSFER"});
    private final JComboBox<String> status = new JComboBox<>(new String[]{"LUNAS", "BELUM_LUNAS"});
    private final JTextField jumlah = new JTextField();
    private final DefaultTableModel tm = new DefaultTableModel(
        new String[]{"No.", "ID", "Transaksi", "Anggota", "Jenis", "Jumlah", "Metode", "Tanggal", "Status"}, 0);
    private final JTable table = new JTable(tm);
    private final PembayaranDAO dao = new PembayaranDAO();
    private final PaketDAO paketDAO = new PaketDAO();
    private final List<PaketMembership> daftarPaket = new ArrayList<>();
    private boolean sedangMemperbaruiPaket = false;

    public FormPembayaran() {
        setLayout(new BorderLayout(10, 10));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setBackground(UITheme.BG);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBackground(UITheme.PANEL);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(14, 14, 14, 14)));
        form.add(new JLabel("Anggota")); form.add(member);
        form.add(new JLabel("Jenis Pembayaran")); form.add(jenis);
        form.add(new JLabel("Tipe Member")); form.add(tipe);
        form.add(new JLabel("Paket Membership")); form.add(paket);
        form.add(new JLabel("Jumlah (Rp)")); form.add(jumlah);
        form.add(new JLabel("Metode")); form.add(metode);
        form.add(new JLabel("Status")); form.add(status);

        JButton refresh = new JButton("Refresh Anggota");
        JButton save = new JButton("Simpan Pembayaran");
        form.add(refresh); form.add(save);

        JPanel top = new ImageBackgroundPanel("/assets/images/background-payment-strength.png",
            new BorderLayout(0, 10), 0.50f, 0.48f);
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        top.add(form, BorderLayout.CENTER);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(new Color(29, 36, 44));
        ImageBackgroundPanel canvas = new ImageBackgroundPanel("/assets/images/background-payment-strength.png",
            new BorderLayout(12, 12), 0.82f, 0.62f);
        canvas.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        canvas.add(top, BorderLayout.NORTH);
        canvas.add(scroll, BorderLayout.CENTER);
        add(canvas, BorderLayout.CENTER);

        refresh.addActionListener(e -> { muatAnggota(); sinkronTipeAnggota(); });
        member.addActionListener(e -> sinkronTipeAnggota());
        save.addActionListener(e -> save());
        jenis.addActionListener(e -> aturMode());
        tipe.addActionListener(e -> { perbaruiLabelPaket(); hitungHarga(); });
        paket.addActionListener(e -> { if (!sedangMemperbaruiPaket) hitungHarga(); });

        muatPaket();
        muatAnggota();
        sinkronTipeAnggota();
        muat();
        UITheme.stylePanel(this);
        UITheme.styleTable(table);
    }

    public void refreshData() {
        muatAnggota();
        muat();
    }

    private void muatPaket() {
        daftarPaket.clear();
        try {
            daftarPaket.addAll(paketDAO.getPaketAktif());
            perbaruiLabelPaket();
        } catch (Exception e) {
            err(e);
        }
    }

    private void perbaruiLabelPaket() {
        int selected = paket.getSelectedIndex();
        String tipeDipilih = String.valueOf(tipe.getSelectedItem()).trim().toUpperCase(Locale.ROOT);
        NumberFormat rupiah = NumberFormat.getIntegerInstance(new Locale("id", "ID"));
        sedangMemperbaruiPaket = true;
        paket.removeAllItems();
        for (PaketMembership item : daftarPaket) {
            double harga = dao.getHargaMembership(item.getPackageId(), tipeDipilih, item.getHarga());
            paket.addItem(tipeDipilih + " | " + item.getNamaPaket() + " - Rp" + rupiah.format(harga));
        }
        if (!daftarPaket.isEmpty()) {
            paket.setSelectedIndex(Math.max(0, Math.min(selected, daftarPaket.size() - 1)));
        }
        sedangMemperbaruiPaket = false;
    }

    private void muatAnggota() {
        member.removeAllItems();
        try {
            for (String[] x : dao.getMembers()) {
                member.addItem(x[0] + " | " + x[1] + " | " + x[2] + " | " + x[3]);
            }
        } catch (Exception e) {
            err(e);
        }
    }

    private void sinkronTipeAnggota() {
        if (member.getSelectedItem() != null) {
            String[] a = member.getSelectedItem().toString().split(" \\| ");
            if (a.length >= 4) {
                String tipeAnggota = a[3].trim().toUpperCase(Locale.ROOT);
                if ("REGULAR".equals(tipeAnggota) || "VIP".equals(tipeAnggota)) {
                    tipe.setSelectedItem(tipeAnggota);
                }
            }
        }
        perbaruiLabelPaket();
        hitungHarga();
    }

    private void aturMode() {
        boolean membership = "MEMBERSHIP".equals(jenis.getSelectedItem());
        tipe.setEnabled(membership);
        paket.setEnabled(membership);
        if (membership) {
            perbaruiLabelPaket();
            hitungHarga();
        }
    }

    private void hitungHarga() {
        if (!"MEMBERSHIP".equals(jenis.getSelectedItem())) return;
        int index = paket.getSelectedIndex();
        if (index < 0 || index >= daftarPaket.size()) return;
        PaketMembership item = daftarPaket.get(index);
        double harga = dao.getHargaMembership(item.getPackageId(),
            String.valueOf(tipe.getSelectedItem()), item.getHarga());
        jumlah.setText(String.format(Locale.US, "%.0f", harga));
    }

    private void save() {
        try {
            if (member.getSelectedItem() == null) throw new Exception("Belum ada anggota.");
            double amount = Double.parseDouble(jumlah.getText().replace(",", ""));
            if (amount <= 0) throw new Exception("Jumlah harus lebih dari nol.");
            int id = Integer.parseInt(member.getSelectedItem().toString().split(" \\| ")[0]);
            dao.tambah(id, null, String.valueOf(jenis.getSelectedItem()), amount,
                String.valueOf(metode.getSelectedItem()), String.valueOf(status.getSelectedItem()));
            muat();
            jumlah.setText("");
            JOptionPane.showMessageDialog(this, "Pembayaran tersimpan.");
        } catch (Exception e) {
            err(e);
        }
    }

    private void muat() {
        try {
            tm.setRowCount(0);
            int no = 1;
            for (Object[] x : dao.list()) {
                Object[] row = new Object[x.length + 1];
                row[0] = no++;
                System.arraycopy(x, 0, row, 1, x.length);
                tm.addRow(row);
            }
        } catch (Exception e) {
            err(e);
        }
    }

    private void err(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
}
