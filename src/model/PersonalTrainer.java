package model;

public class PersonalTrainer {
    // Encapsulation (Enkapsulasi): atribut dibatasi akses langsungnya dari luar
    // kelas.
    private int trainerId;
    private String namaTrainer, spesialisasi, nomorHp, status;
    private double tarifSesi;

    public PersonalTrainer(int id, String nama, String spesialisasi, String hp, double tarif, String status) {
        this.trainerId = id;
        this.namaTrainer = nama;
        this.spesialisasi = spesialisasi;
        this.nomorHp = hp;
        this.tarifSesi = tarif;
        this.status = status;
    }

    // Encapsulation (Enkapsulasi): akses/perubahan atribut dilakukan melalui
    // method.
    public int getTrainerId() {
        return trainerId;
    }

    public String getNamaTrainer() {
        return namaTrainer;
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public String getNomorHp() {
        return nomorHp;
    }

    public double getTarifSesi() {
        return tarifSesi;
    }

    public String getStatus() {
        return status;
    }

    public String toString() {
        return namaTrainer + " (" + spesialisasi + ")";
    }
}
