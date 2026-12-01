package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Presensi {
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private int attendanceId, memberId;
    private LocalDate tanggal;
    private LocalTime jamCheckin, jamCheckout;
    private String keterangan;

    public Presensi(int id, int member, LocalDate tanggal, LocalTime masuk, LocalTime keluar, String ket) {
        attendanceId = id;
        memberId = member;
        this.tanggal = tanggal;
        jamCheckin = masuk;
        jamCheckout = keluar;
        keterangan = ket;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public int getAttendanceId() {
        return attendanceId;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public LocalTime getJamCheckin() {
        return jamCheckin;
    }

    public LocalTime getJamCheckout() {
        return jamCheckout;
    }

    public String getKeterangan() {
        return keterangan;
    }
}
