package view;

import dao.PresensiDAO;
import util.UITheme;
import util.ImageBackgroundPanel;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FormPresensi extends JPanel {
    private final JComboBox<String> member = new JComboBox<>();
    private final DefaultTableModel tm = new DefaultTableModel(
        new String[]{"No.", "ID Anggota", "Anggota", "Tanggal", "Check-in", "Check-out"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(tm);
    private final PresensiDAO dao = new PresensiDAO();

    public FormPresensi() {
        setLayout(new BorderLayout(0, 14));
        setBackground(UITheme.BG);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JLabel title = UITheme.sectionTitle("Riwayat Kunjungan Anggota");
        JLabel subtitle = UITheme.muted(
            "Catat waktu kedatangan dan kepulangan anggota gym."
        );

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(title);
        heading.add(Box.createVerticalStrut(4));
        heading.add(subtitle);

        JPanel controls = new JPanel(new GridBagLayout());
        controls.setBackground(UITheme.PANEL);
        controls.setBorder(new CompoundBorder(
            new LineBorder(UITheme.BORDER, 1),
            new EmptyBorder(12, 14, 12, 14)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 6, 4, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; g.weightx = 0;
        controls.add(new JLabel("Anggota aktif"), g);

        member.setPreferredSize(new Dimension(220, 34));
        g.gridx = 1; g.weightx = 1;
        controls.add(member, g);

        JButton checkIn = new JButton("Check-in");
        UITheme.styleButton(checkIn);
        g.gridx = 2; g.weightx = 0;
        controls.add(checkIn, g);

        JButton checkOut = new JButton("Check-out");
        UITheme.styleButton(checkOut);
        g.gridx = 3; g.weightx = 0;
        controls.add(checkOut, g);

        JPanel top = new ImageBackgroundPanel("/assets/images/background-presensi-power.png",
            new BorderLayout(0, 10), 0.48f, 0.48f);
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        top.add(heading, BorderLayout.NORTH);
        top.add(controls, BorderLayout.CENTER);

        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        UITheme.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(UITheme.BORDER, 1));
        scroll.getViewport().setBackground(new Color(29, 36, 44));

        ImageBackgroundPanel canvas = new ImageBackgroundPanel("/assets/images/background-presensi-power.png",
            new BorderLayout(12,12), 0.82f, 0.62f);
        canvas.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        canvas.add(top,BorderLayout.NORTH);
        canvas.add(scroll,BorderLayout.CENTER);
        add(canvas,BorderLayout.CENTER);

        checkIn.addActionListener(e -> checkin());
        checkOut.addActionListener(e -> checkout());

        refreshData();
        UITheme.stylePanel(this);
        UITheme.styleTable(table);
    }

    public void refreshData() {
        try {
            Object selected = member.getSelectedItem();
            String selectedId = null;
            if (selected != null) selectedId = selected.toString().split("\\s+\\|\\s+", 2)[0];
            member.removeAllItems();
            for (String[] x : dao.getMembers()) {
                member.addItem(x[0] + " | " + x[2]);
            }
            if (selectedId != null) {
                for (int i = 0; i < member.getItemCount(); i++) {
                    if (member.getItemAt(i).startsWith(selectedId + " |")) {
                        member.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            error(e);
        }
        reload();
    }

    private void checkin() {
        try {
            if (member.getSelectedItem() == null)
                throw new Exception("Tidak ada anggota aktif yang dapat check-in.");
            int id = Integer.parseInt(
                member.getSelectedItem().toString().split("\\s+\\|\\s+", 2)[0]
            );
            dao.checkin(id);
            reload();
            JOptionPane.showMessageDialog(this, "Check-in berhasil dicatat.");
        } catch (Exception e) {
            error(e);
        }
    }

    private void checkout() {
        try {
            if (member.getSelectedItem() == null)
                throw new Exception("Pilih anggota yang akan check-out.");
            int memberId = Integer.parseInt(
                member.getSelectedItem().toString().split("\\s+\\|\\s+", 2)[0]
            );
            if (!dao.checkout(memberId))
                throw new Exception("Check-out gagal. Anggota tidak memiliki sesi check-in aktif.");
            reload();
            JOptionPane.showMessageDialog(this, "Check-out berhasil dicatat.");
        } catch (NumberFormatException e) {
            error(new Exception("ID Anggota harus berupa angka."));
        } catch (Exception e) {
            error(e);
        }
    }

    private void reload() {
        try {
            tm.setRowCount(0);
            int no=1;
            for (Object[] row : dao.list()) {
                Object[] tampil=new Object[row.length+1];
                tampil[0]=no++;
                System.arraycopy(row,0,tampil,1,row.length);
                tm.addRow(tampil);
            }
        } catch (Exception e) {
            error(e);
        }
    }

    private void error(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(),
            "Informasi Presensi", JOptionPane.WARNING_MESSAGE);
    }
}
