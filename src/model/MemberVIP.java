package model;

import java.time.LocalDate;

// Inheritance (Pewarisan): kelas ini mewarisi atribut dan perilaku umum dari Member.
public class MemberVIP extends Member {
    public MemberVIP(int id, String kode, String nama, String gender, String hp, String alamat, String paket,
            LocalDate mulai, LocalDate akhir, String status) {
        super(id, kode, nama, gender, hp, alamat, "VIP", paket, mulai, akhir, status);
    }

    // Polymorphism (Polimorfisme): implementasi method yang sama disesuaikan dengan
    // jenis member.
    @Override
    public String getFasilitasMembership() {
        return "Akses gym dan fasilitas VIP serta prioritas layanan.";
    }
}
