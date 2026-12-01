package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private int bookingId, memberId, trainerId, durasiMenit;
    private LocalDate tanggalBooking;
    private LocalTime jamMulai;
    private double totalBiaya;
    private String statusBooking;

    public Booking(int id, int member, int trainer, LocalDate tanggal, LocalTime jam, int durasi, double biaya,
            String status) {
        bookingId = id;
        memberId = member;
        trainerId = trainer;
        tanggalBooking = tanggal;
        jamMulai = jam;
        durasiMenit = durasi;
        totalBiaya = biaya;
        statusBooking = status;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public int getBookingId() {
        return bookingId;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public LocalDate getTanggalBooking() {
        return tanggalBooking;
    }

    public LocalTime getJamMulai() {
        return jamMulai;
    }

    public int getDurasiMenit() {
        return durasiMenit;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public String getStatusBooking() {
        return statusBooking;
    }
}
