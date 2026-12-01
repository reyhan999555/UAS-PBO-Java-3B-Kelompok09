package view;

import util.UITheme;
import util.ImageBackgroundPanel;
import dao.BookingDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.*;

// Inheritance (Pewarisan): FormBooking mewarisi JPanel sehingga menjadi komponen GUI Swing.
// Encapsulation (Enkapsulasi): data dan komponen internal disimpan sebagai atribut private.
public class FormBooking extends JPanel {
    private JComboBox<String> member=new JComboBox<>(), trainer=new JComboBox<>();
    private JTextField tanggal=new JTextField(LocalDate.now().toString());
    private JTextField jam=new JTextField("09:00");
    private JTextField durasi=new JTextField("60");
    // Encapsulation: status yang dipilih pengguna disimpan pada komponen privat.
    private final JComboBox<String> statusBooking = new JComboBox<>(
        new String[]{"PENDING", "DIKONFIRMASI", "DIBATALKAN"}
    );

    private DefaultTableModel tm=new DefaultTableModel(
        new String[]{"No.","ID","Kode Member","Nama Anggota",
        "Trainer","Tanggal","Jam","Durasi (menit)","Biaya","Status","_booking_key"},0) {
        @Override public boolean isCellEditable(int r,int c){return false;}
    };
    private JTable table=new JTable(tm);
    private BookingDAO dao=new BookingDAO();

    public FormBooking() {
        setLayout(new BorderLayout(10,10));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        setBackground(UITheme.BG);

        JLabel title=UITheme.sectionTitle("Booking Personal Trainer");
        JLabel hint=UITheme.muted("ID menampilkan nomor identitas anggota yang melakukan booking.");

        JPanel heading=new JPanel();
        heading.setLayout(new BoxLayout(heading,BoxLayout.Y_AXIS));
        heading.setBackground(UITheme.BG);
        heading.setOpaque(false);
        heading.add(title); heading.add(Box.createVerticalStrut(4)); heading.add(hint);

        JPanel form=new JPanel(new GridLayout(0,2,8,8));
        form.setBackground(UITheme.PANEL);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(14,14,14,14)));

        form.add(new JLabel("Anggota aktif (ID Member | Kode | Nama)")); form.add(member);
        form.add(new JLabel("Personal Trainer")); form.add(trainer);
        form.add(new JLabel("Tanggal (YYYY-MM-DD)")); form.add(tanggal);
        form.add(new JLabel("Jam (HH:MM)")); form.add(jam);
        form.add(new JLabel("Durasi (menit)")); form.add(durasi);

        JButton save=new JButton("Buat Booking");
        form.add(new JLabel()); form.add(save);

        JPanel statusControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        statusControls.setBackground(UITheme.PANEL);
        statusControls.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        statusControls.add(new JLabel("Status booking terpilih:"));
        statusControls.add(statusBooking);
        JButton updateStatus = new JButton("Simpan Perubahan Status");
        UITheme.styleButton(updateStatus);
        statusControls.add(updateStatus);

        JPanel bookingArea = new JPanel(new BorderLayout(0, 8));
        bookingArea.setOpaque(false);
        bookingArea.add(form, BorderLayout.CENTER);
        bookingArea.add(statusControls, BorderLayout.SOUTH);

        JPanel top=new ImageBackgroundPanel("/assets/images/background-booking-training.png",
            new BorderLayout(0,10), 0.48f, 0.48f);
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        top.setBackground(UITheme.BG);
        top.add(heading,BorderLayout.NORTH);
        top.add(bookingArea,BorderLayout.CENTER);

        table.setAutoCreateRowSorter(true);
        UITheme.styleTable(table);
        JScrollPane scroll=new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(UITheme.BORDER));

        ImageBackgroundPanel canvas = new ImageBackgroundPanel("/assets/images/background-booking-training.png",
            new BorderLayout(12,12), 0.82f, 0.62f);
        canvas.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        canvas.add(top,BorderLayout.NORTH);
        canvas.add(scroll,BorderLayout.CENTER);
        add(canvas,BorderLayout.CENTER);

        save.addActionListener(e->simpan());
        updateStatus.addActionListener(e->simpanStatusTerpilih());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int row = table.convertRowIndexToModel(table.getSelectedRow());
                Object current = tm.getValueAt(row, 9);
                if (current != null) statusBooking.setSelectedItem(current.toString());
            }
        });
        muatPilihan(); muat();
        UITheme.stylePanel(this); UITheme.styleTable(table);
    }

    public void refreshData() {
        muatPilihan();
        muat();
    }

    private void muatPilihan() {
        try {
            member.removeAllItems(); trainer.removeAllItems();
            for(String[] x:dao.getMembers())
                member.addItem(x[0]+" | "+x[1]+" | "+x[2]);
            for(String[] x:dao.getTrainers())
                trainer.addItem(x[0]+" | "+x[1]+" | "+x[2]);
        } catch(Exception e) { err(e); }
    }

    private void simpan() {
        try {
            if(member.getSelectedItem()==null) throw new Exception("Belum ada anggota aktif.");
            if(trainer.getSelectedItem()==null) throw new Exception("Belum ada trainer aktif.");
            int memberId=Integer.parseInt(member.getSelectedItem().toString().split(" \\| ")[0]);
            String[] t=trainer.getSelectedItem().toString().split(" \\| ");
            int trainerId=Integer.parseInt(t[0]);
            int minutes=Integer.parseInt(durasi.getText().trim());
            if(minutes<=0) throw new Exception("Durasi harus lebih dari 0 menit.");
            double cost=Double.parseDouble(t[2])*(minutes/60.0);
            dao.tambah(memberId,trainerId,LocalDate.parse(tanggal.getText().trim()),
                LocalTime.parse(jam.getText().trim()),minutes,cost);
            muat();
            JOptionPane.showMessageDialog(this,"Booking berhasil dibuat untuk ID Member "+memberId+".");
        } catch(Exception e) { err(e); }
    }

    // Controller logic: menghubungkan pilihan status pada GUI dengan operasi DAO.
    private void simpanStatusTerpilih() {
        int selected = table.getSelectedRow();
        if (selected < 0) {
            err(new Exception("Pilih satu baris booking pada tabel terlebih dahulu."));
            return;
        }
        int modelRow = table.convertRowIndexToModel(selected);
        int bookingId = Integer.parseInt(tm.getValueAt(modelRow, 10).toString());
        int memberId = Integer.parseInt(tm.getValueAt(modelRow, 1).toString());
        String status = String.valueOf(statusBooking.getSelectedItem());
        int confirm = JOptionPane.showConfirmDialog(this,
            "Ubah status booking milik anggota ID " + memberId + " menjadi " + status + "?",
            "Konfirmasi Perubahan Status", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            if (!dao.ubahStatus(bookingId, status))
                throw new Exception("Data booking tidak ditemukan atau tidak berubah.");
            muat();
            JOptionPane.showMessageDialog(this,
                "Status booking untuk anggota ID " + memberId + " berhasil diubah menjadi " + status + ".");
        } catch (Exception e) {
            err(e);
        }
    }

    private void muat() {
        try {
            tm.setRowCount(0);
            int no=1;
            for(Object[] row:dao.list()) {
                Object[] tampil=new Object[row.length+1];
                tampil[0]=no++;
                System.arraycopy(row,0,tampil,1,row.length);
                tm.addRow(tampil);
            }
            // Kolom kunci booking tetap disimpan di model, tetapi tidak ditampilkan.
            if (table.getColumnModel().getColumnCount() > 10) {
                table.removeColumn(table.getColumnModel().getColumn(10));
            }
        } catch(Exception e) { err(e); }
    }

    private void err(Exception e) {
        JOptionPane.showMessageDialog(this,e.getMessage(),"Kesalahan",JOptionPane.ERROR_MESSAGE);
    }
}
