package model;

import java.time.LocalDate;

public class Pembayaran {
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private int paymentId, memberId;
    private Integer bookingId;
    private String kodeTransaksi, jenisPembayaran, metodePembayaran, statusPembayaran;
    private double jumlahBayar;
    private LocalDate tanggalBayar;

    public Pembayaran(int id, String kode, int member, Integer booking, String jenis, double jumlah, String metode,
            LocalDate tanggal, String status) {
        paymentId = id;
        kodeTransaksi = kode;
        memberId = member;
        bookingId = booking;
        jenisPembayaran = jenis;
        jumlahBayar = jumlah;
        metodePembayaran = metode;
        tanggalBayar = tanggal;
        statusPembayaran = status;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public int getPaymentId() {
        return paymentId;
    }

    public String getKodeTransaksi() {
        return kodeTransaksi;
    }

    public int getMemberId() {
        return memberId;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public String getJenisPembayaran() {
        return jenisPembayaran;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }

    public LocalDate getTanggalBayar() {
        return tanggalBayar;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }
}
