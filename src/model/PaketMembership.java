package model;

public class PaketMembership {
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private int packageId, durasiHari;
    private String namaPaket, deskripsi;
    private double harga;
    private boolean aktif;

    public PaketMembership(int id, String nama, int durasi, double harga, String deskripsi, boolean aktif) {
        this.packageId = id;
        this.namaPaket = nama;
        this.durasiHari = durasi;
        this.harga = harga;
        this.deskripsi = deskripsi;
        this.aktif = aktif;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public int getPackageId() {
        return packageId;
    }

    public int getDurasiHari() {
        return durasiHari;
    }

    public String getNamaPaket() {
        return namaPaket;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public double getHarga() {
        return harga;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public boolean isAktif() {
        return aktif;
    }

    public String toString() {
        return namaPaket + " - Rp" + String.format("%,.0f", harga);
    }
}
