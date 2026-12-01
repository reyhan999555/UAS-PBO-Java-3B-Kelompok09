package view;

import dao.MemberDAO;
import dao.PaketDAO;
import model.Member;
import model.PaketMembership;
import util.UITheme;

import util.ImageBackgroundPanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class FormMember extends JPanel {
    private final JTextField nama = new JTextField();
    private final JTextField hp = new JTextField();
    private final JTextField alamat = new JTextField();
    private final JTextField cari = new JTextField();

    // Encapsulation (Enkapsulasi): komponen/state disimpan sebagai atribut private dan dikelola oleh kelas.
    private final JComboBox<String> gender =
        new JComboBox<>(new String[]{"Laki-laki", "Perempuan"});
    // Encapsulation (Enkapsulasi): komponen/state disimpan sebagai atribut private dan dikelola oleh kelas.
    private final JComboBox<String> tipe =
        new JComboBox<>(new String[]{"REGULAR", "VIP"});
    private final JComboBox<PaketMembership> paket = new JComboBox<>();
    private final JLabel hargaMembership = new JLabel("Pilih tipe dan paket membership");
    private final JComboBox<String> metodeBayar = new JComboBox<>(new String[]{"TUNAI", "TRANSFER"});
    private final JComboBox<String> statusBayar = new JComboBox<>(new String[]{"LUNAS", "BELUM_LUNAS"});

    // Encapsulation (Enkapsulasi): komponen/state disimpan sebagai atribut private dan dikelola oleh kelas.
    private final String[] columns = {
        "No.", "ID", "Kode", "Nama", "Gender", "HP", "Alamat",
        "Tipe", "Paket", "Mulai", "Berakhir", "Status"
    };

    private final DefaultTableModel tm = new DefaultTableModel(columns, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
        @Override public Class<?> getColumnClass(int c) {
            if (c <= 1) return Integer.class;
            return String.class;
        }
    };

    private final JTable table = new JTable(tm);
    // Encapsulation (Enkapsulasi): komponen/state disimpan sebagai atribut private dan dikelola oleh kelas.
    private final TableRowSorter<DefaultTableModel> sorter =
        new TableRowSorter<>(tm);

    private final MemberDAO dao = new MemberDAO();
    private final PaketDAO paketDAO = new PaketDAO();
    private final JTabbedPane tabs = new JTabbedPane();
    private int selectedId = -1;

    public FormMember() {
        setLayout(new BorderLayout());
        setBackground(UITheme.BG);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        tabs.addTab("Daftar Anggota", buildListPanel());
        tabs.addTab("Input Anggota", buildFormPanel());
        JPanel page = new ImageBackgroundPanel("/assets/images/background-member-deadlift.png",
            new BorderLayout(0, 12), 0.82f, 0.62f);
        page.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        tabs.setOpaque(false);
        tabs.setBackground(UITheme.PANEL);
        page.add(tabs, BorderLayout.CENTER);
        add(page, BorderLayout.CENTER);

        table.setRowSorter(sorter);
        table.setAutoCreateRowSorter(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        UITheme.styleTable(table);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                selectedId = (Integer) tm.getValueAt(
                    table.convertRowIndexToModel(table.getSelectedRow()), 1
                );
            }
        });

        muatPaket();
        muatData("");
        UITheme.stylePanel(this);
        UITheme.styleTable(table);
        // Pasang ulang renderer setelah styling global agar harga VIP/REGULAR tidak tertimpa UITheme.
        pasangRendererPaket();
        perbaruiHargaMembership();
    }

    private void pasangRendererPaket() {
        paket.setRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean selected, boolean focus) {
                super.getListCellRendererComponent(list, value, index, selected, focus);
                if (value instanceof PaketMembership) {
                    PaketMembership item = (PaketMembership) value;
                    String kategori = String.valueOf(tipe.getSelectedItem());
                    double harga = dao.getHargaMembership(
                        item.getPackageId(), kategori, item.getHarga()
                    );
                    setText(item.getNamaPaket() + " - Rp" + String.format("%,.0f", harga));
                }
                return this;
            }
        });
        paket.repaint();
    }

    private JPanel buildListPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBackground(UITheme.BG);
        panel.setOpaque(false);

        JLabel title = UITheme.sectionTitle("Data Anggota");
        JLabel subtitle = UITheme.muted(
            "Cari, urutkan, pilih, ubah, atau hapus data anggota gym."
        );

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(UITheme.BG);
        heading.setOpaque(false);
        heading.add(title);
        heading.add(Box.createVerticalStrut(4));
        heading.add(subtitle);

        JPanel search = new JPanel(new GridBagLayout());
        search.setBackground(UITheme.INPUT);
        search.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 5, 4, 5);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; g.weightx = 0;
        search.add(new JLabel("Cari nama / kode / HP"), g);
        g.gridx = 1; g.weightx = 1;
        search.add(cari, g);

        JButton btnCari = new JButton("Cari");
        JButton btnRefresh = new JButton("Muat Ulang");
        JButton btnTambah = new JButton("+ Anggota Baru");
        g.gridx = 2; g.weightx = 0;
        search.add(btnCari, g);
        g.gridx = 3;
        search.add(btnRefresh, g);
        g.gridx = 4;
        search.add(btnTambah, g);

        JPanel sorting = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        sorting.setBackground(UITheme.INPUT);
        JComboBox<String> sortBy = new JComboBox<>(new String[]{
            "ID", "Kode", "Nama", "Nomor HP", "Tipe", "Paket",
            "Tanggal Mulai", "Tanggal Berakhir", "Status"
        });
        JComboBox<String> direction = new JComboBox<>(
            new String[]{"A - Z / Kecil - Besar", "Z - A / Besar - Kecil"}
        );
        // Default sorting direction is ascending (A-Z / smallest-largest).
        direction.setSelectedIndex(0);
        JButton applySort = new JButton("Terapkan Sorting");
        sorting.add(new JLabel("Urutkan berdasarkan:"));
        sorting.add(sortBy);
        sorting.add(direction);
        sorting.add(applySort);

        JPanel top = new JPanel(new BorderLayout(0, 8));
        top.setBackground(UITheme.BG);
        top.setOpaque(false);
        top.add(heading, BorderLayout.NORTH);
        JPanel controls = new JPanel(new BorderLayout(0, 6));
        controls.setBackground(UITheme.BG);
        controls.setOpaque(false);
        controls.add(search, BorderLayout.NORTH);
        controls.add(sorting, BorderLayout.SOUTH);
        top.add(controls, BorderLayout.CENTER);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(UITheme.BORDER));
        scroll.getViewport().setBackground(new Color(29, 36, 44));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        actions.setBackground(UITheme.BG);
        JButton edit = new JButton("Ubah Anggota Terpilih");
        JButton delete = new JButton("Hapus Anggota Terpilih");
        actions.add(edit);
        actions.add(delete);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(actions, BorderLayout.SOUTH);

        btnCari.addActionListener(e -> muatData(cari.getText().trim()));
        cari.addActionListener(e -> muatData(cari.getText().trim()));
        btnRefresh.addActionListener(e -> {
            cari.setText("");
            sorter.setSortKeys(null);
            muatData("");
        });
        btnTambah.addActionListener(e -> {
            resetForm();
            tabs.setSelectedIndex(1);
        });
        applySort.addActionListener(e -> {
            // Map visible sorting options to the actual JTable model columns.
            // Model: 0 No., 1 ID, 2 Kode, 3 Nama, 4 Gender, 5 HP,
            //        6 Alamat, 7 Tipe, 8 Paket, 9 Mulai, 10 Berakhir, 11 Status.
            int[] modelColumns = {1, 2, 3, 5, 7, 8, 9, 10, 11};
            int modelColumn = modelColumns[sortBy.getSelectedIndex()];
            SortOrder order = direction.getSelectedIndex() == 0
                ? SortOrder.ASCENDING : SortOrder.DESCENDING;
            sorter.setSortKeys(List.of(new RowSorter.SortKey(modelColumn, order)));
            sorter.sort();
        });
        edit.addActionListener(e -> editSelected());
        delete.addActionListener(e -> deleteSelected());

        // Klik header tabel juga dapat mengurutkan kolom secara langsung.
        table.setRowSorter(sorter);
        return panel;
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBackground(UITheme.BG);
        panel.setOpaque(false);

        JPanel heading = new JPanel();
        heading.setBackground(UITheme.BG);
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(UITheme.sectionTitle("Input Anggota Baru"));
        heading.add(Box.createVerticalStrut(4));
        heading.add(UITheme.muted("Isi data berikut untuk mendaftarkan anggota gym."));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.PANEL);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(22, 22, 22, 22)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(9, 8, 9, 8);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 0;
        addField(form, g, 0, "Nama Anggota", nama);
        addField(form, g, 1, "Jenis Kelamin", gender);
        addField(form, g, 2, "Nomor HP", hp);
        addField(form, g, 3, "Alamat", alamat);
        addField(form, g, 4, "Tipe Member", tipe);
        addField(form, g, 5, "Paket Membership", paket);
        addField(form, g, 6, "Harga Membership", hargaMembership);
        addField(form, g, 7, "Metode Pembayaran", metodeBayar);
        addField(form, g, 8, "Status Pembayaran", statusBayar);

        JButton save = new JButton("Simpan Anggota");
        JButton reset = new JButton("Reset Form");
        JButton back = new JButton("Kembali ke Daftar");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        buttons.setBackground(UITheme.PANEL);
        buttons.add(save);
        buttons.add(reset);
        buttons.add(back);

        g.gridx = 0; g.gridy = 9; g.gridwidth = 2; g.weightx = 1;
        form.add(buttons, g);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(form, BorderLayout.CENTER);

        tipe.addActionListener(e -> { paket.repaint(); perbaruiHargaMembership(); });
        paket.addActionListener(e -> perbaruiHargaMembership());
        save.addActionListener(e -> saveMember());
        reset.addActionListener(e -> resetForm());
        back.addActionListener(e -> tabs.setSelectedIndex(0));
        return panel;
    }

    private void addField(JPanel form, GridBagConstraints g,
                          int row, String label, Component input) {
        g.gridy = row; g.gridx = 0; g.gridwidth = 1; g.weightx = 0;
        form.add(new JLabel(label), g);
        g.gridx = 1; g.weightx = 1;
        form.add(input, g);
    }

    private void muatPaket() {
        paket.removeAllItems();
        try {
            for (PaketMembership p : paketDAO.getPaketAktif()) paket.addItem(p);
        } catch (Exception e) {
            error(e);
        }
        perbaruiHargaMembership();
    }

    private void perbaruiHargaMembership() {
        PaketMembership selected = (PaketMembership) paket.getSelectedItem();
        if (selected == null) {
            hargaMembership.setText("Paket belum tersedia");
            return;
        }
        try {
            double harga = dao.getHargaMembership(
                selected.getPackageId(), tipe.getSelectedItem().toString(), selected.getHarga()
            );
            hargaMembership.setText("Rp " + String.format("%,.0f", harga));
        } catch (Exception e) {
            hargaMembership.setText("Tarif belum tersedia");
            error(e);
        }
    }

    private void muatData(String keyword) {
        try {
            tm.setRowCount(0);
            List<Member> data = keyword == null || keyword.isBlank()
                ? dao.getSemuaMember() : dao.cariMember(keyword);
            int no = 1;
            for (Member m : data) {
                tm.addRow(new Object[]{
                    no++, m.getMemberId(), m.getKodeMember(), m.getNamaMember(),
                    m.getJenisKelamin(), m.getNomorHp(), m.getAlamat(),
                    m.getTipeMember(), m.getNamaPaket(), m.getTanggalMulai(),
                    m.getTanggalBerakhir(), m.getStatusMembership()
                });
            }
            selectedId = -1;
        } catch (Exception e) {
            error(e);
        }
    }

    private boolean validForm() {
        if (nama.getText().isBlank() || hp.getText().isBlank()
                || alamat.getText().isBlank() || paket.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Lengkapi semua data anggota.");
            return false;
        }
        if (!hp.getText().matches("[0-9]{10,15}")) {
            JOptionPane.showMessageDialog(this, "Nomor HP harus 10-15 digit angka.");
            return false;
        }
        return true;
    }

    private void saveMember() {
        if (!validForm()) return;
        try {
            PaketMembership p = (PaketMembership) paket.getSelectedItem();
            String hasil = dao.tambahMemberDenganPembayaran(nama.getText().trim(), gender.getSelectedItem().toString(),
                hp.getText().trim(), alamat.getText().trim(), tipe.getSelectedItem().toString(), p.getPackageId(),
                metodeBayar.getSelectedItem().toString(), statusBayar.getSelectedItem().toString());
            resetForm();
            muatData("");
            tabs.setSelectedIndex(0);
            String[] info = hasil.split("\\|");
            JOptionPane.showMessageDialog(this, "Anggota berhasil ditambahkan dan pembayaran membership dibuat otomatis.\nKode: "+info[0]+"\nJumlah: Rp "+String.format("%,.0f", Double.parseDouble(info[1])));
        } catch (Exception e) {
            error(e);
        }
    }

    private void editSelected() {
        if (selectedId < 0) {
            JOptionPane.showMessageDialog(this, "Pilih satu anggota pada tabel terlebih dahulu.");
            return;
        }
        int r = table.convertRowIndexToModel(table.getSelectedRow());
        // Indeks kolom model: 3 Nama, 4 Gender, 5 HP, 6 Alamat, 7 Tipe, 8 Paket.
        nama.setText(String.valueOf(tm.getValueAt(r, 3)));
        gender.setSelectedItem(tm.getValueAt(r, 4));
        hp.setText(String.valueOf(tm.getValueAt(r, 5)));
        alamat.setText(String.valueOf(tm.getValueAt(r, 6)));
        tipe.setSelectedItem(tm.getValueAt(r, 7));
        String namaPaket = String.valueOf(tm.getValueAt(r, 8));
        for (int i = 0; i < paket.getItemCount(); i++) {
            if (paket.getItemAt(i).getNamaPaket().equals(namaPaket)) {
                paket.setSelectedIndex(i);
                break;
            }
        }
        tabs.setSelectedIndex(1);

        JButton save = findButton("Simpan Anggota");
        if (save != null) {
            for (java.awt.event.ActionListener a : save.getActionListeners()) save.removeActionListener(a);
            save.setText("Simpan Perubahan");
            save.addActionListener(e -> updateSelected());
        }
    }

    private void updateSelected() {
        if (selectedId < 0 || !validForm()) return;
        try {
            PaketMembership p = (PaketMembership) paket.getSelectedItem();
            dao.updateMember(selectedId, nama.getText().trim(),
                gender.getSelectedItem().toString(), hp.getText().trim(),
                alamat.getText().trim(), tipe.getSelectedItem().toString(), p.getPackageId());
            resetSaveButton();
            resetForm();
            muatData("");
            tabs.setSelectedIndex(0);
            JOptionPane.showMessageDialog(this, "Data anggota berhasil diperbarui.");
        } catch (Exception e) { error(e); }
    }

    private JButton findButton(String text) {
        return findButtonRecursive(this, text);
    }
    private JButton findButtonRecursive(Container c, String text) {
        for (Component x : c.getComponents()) {
            if (x instanceof JButton && ((JButton)x).getText().equals(text)) return (JButton)x;
            if (x instanceof Container) {
                JButton b = findButtonRecursive((Container)x, text);
                if (b != null) return b;
            }
        }
        return null;
    }
    private void resetSaveButton() {
        JButton b = findButton("Simpan Perubahan");
        if (b != null) {
            for (java.awt.event.ActionListener a : b.getActionListeners()) b.removeActionListener(a);
            b.setText("Simpan Anggota");
            b.addActionListener(e -> saveMember());
        }
    }

    private void deleteSelected() {
        if (selectedId < 0) {
            JOptionPane.showMessageDialog(this, "Pilih anggota yang akan dihapus.");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this,
            "HAPUS PERMANEN anggota terpilih beserta SELURUH riwayat pembayaran, booking, dan presensi?\n\n" +
            "Tindakan ini tidak dapat dibatalkan.",
            "Konfirmasi Hapus Permanen", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (ok == JOptionPane.YES_OPTION) {
            try {
                boolean berhasil = dao.hapusMember(selectedId);
                muatData(cari.getText().trim());
                if (berhasil) JOptionPane.showMessageDialog(this,
                    "Anggota dan seluruh riwayat terkait berhasil dihapus permanen.");
                else JOptionPane.showMessageDialog(this, "Data anggota tidak ditemukan.");
                selectedId = -1;
            } catch (Exception e) { error(e); }
        }
    }

    private void resetForm() {
        selectedId = -1;
        nama.setText(""); hp.setText(""); alamat.setText("");
        gender.setSelectedIndex(0); tipe.setSelectedIndex(0);
        if (paket.getItemCount() > 0) paket.setSelectedIndex(0);
        resetSaveButton();
    }

    private void error(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(),
            "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
}
