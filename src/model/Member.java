package model;

import java.time.LocalDate;

// Abstraction (Abstraksi): kelas abstrak menjadi cetak biru umum bagi jenis-jenis Member.
public abstract class Member {
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private int memberId;
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private String kodeMember, namaMember, jenisKelamin, nomorHp, alamat, tipeMember, namaPaket, statusMembership;
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private LocalDate tanggalMulai, tanggalBerakhir;

    public Member(int id, String kode, String nama, String gender, String hp, String alamat, String tipe, String paket,
            LocalDate mulai, LocalDate akhir, String status) {
        this.memberId = id;
        this.kodeMember = kode;
        this.namaMember = nama;
        this.jenisKelamin = gender;
        this.nomorHp = hp;
        this.alamat = alamat;
        this.tipeMember = tipe;
        this.namaPaket = paket;
        this.tanggalMulai = mulai;
        this.tanggalBerakhir = akhir;
        this.statusMembership = status;
    }

    // Abstraction (Abstraksi): method abstrak mewajibkan kelas turunan menyediakan
    // fasilitasnya sendiri.
    public abstract String getFasilitasMembership();

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public int getMemberId() {
        return memberId;
    }

    public String getKodeMember() {
        return kodeMember;
    }

    public String getNamaMember() {
        return namaMember;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public String getNomorHp() {
        return nomorHp;
    }

    public String getAlamat() {
        return alamat;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public String getTipeMember() {
        return tipeMember;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    public LocalDate getTanggalMulai() {
        return tanggalMulai;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public LocalDate getTanggalBerakhir() {
        return tanggalBerakhir;
    }

    public String getStatusMembership() {
        return statusMembership;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public void setNamaMember(String v) {
        namaMember = v;
    }

    public void setJenisKelamin(String v) {
        jenisKelamin = v;
    }

    public void setNomorHp(String v) {
        nomorHp = v;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public void setAlamat(String v) {
        alamat = v;
    }

    public void setTipeMember(String v) {
        tipeMember = v;
    }

    public void setStatusMembership(String v) {
        statusMembership = v;
    }
}
