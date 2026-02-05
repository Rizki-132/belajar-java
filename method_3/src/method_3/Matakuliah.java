/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package method_3;

/**
 *
 * @author Idha
 */
public class Matakuliah {
    // Atribut dengan variasi tipe data
    private String namaMK;
    private String kodeMK;
    private int sks;
    private double bobotNilai;
    private char nilaiIndeks; // Tipe data char (A, B, C, dsb)

    // --- OVERLOAD KONSTRUKTOR ---

    // Konstruktor 1: Default
    public Matakuliah() {
        this.namaMK = "Belum Diatur";
        this.kodeMK = "XXX000";
        this.sks = 0;
        this.bobotNilai = 0.0;
        this.nilaiIndeks = '-';
    }

    // Konstruktor 2: Minimalis (Nama, Kode, SKS)
    public Matakuliah(String namaMK, String kodeMK, int sks) {
        this.namaMK = namaMK;
        this.kodeMK = kodeMK;
        this.sks = sks;
        this.bobotNilai = 0.0;
        this.nilaiIndeks = 'T'; // 'T' untuk Terdaftar
    }

    // Konstruktor 3: Lengkap (Full Parameter)
    public Matakuliah(String namaMK, String kodeMK, int sks, double bobotNilai, char nilaiIndeks) {
        this.namaMK = namaMK;
        this.kodeMK = kodeMK;
        this.sks = sks;
        this.bobotNilai = bobotNilai;
        this.nilaiIndeks = nilaiIndeks;
    }

    // --- ACCESSOR (Getter) & MUTATOR (Setter) ---

    public String getNamaMK() { return namaMK; }
    public void setNamaMK(String namaMK) { this.namaMK = namaMK; }

    public String getKodeMK() { return kodeMK; }
    public void setKodeMK(String kodeMK) { this.kodeMK = kodeMK; }

    public int getSks() { return sks; }
    public void setSks(int sks) { this.sks = sks; }

    public double getBobotNilai() { return bobotNilai; }
    public void setBobotNilai(double bobotNilai) { this.bobotNilai = bobotNilai; }

    public char getNilaiIndeks() { return nilaiIndeks; }
    public void setNilaiIndeks(char nilaiIndeks) { this.nilaiIndeks = nilaiIndeks; }

    // Method untuk cetak data
    public void cetakKRS() {
        System.out.println("Kode: " + kodeMK + " | Mata Kuliah: " + namaMK);
        System.out.println("SKS : " + sks + " | Nilai: " + nilaiIndeks + " (" + bobotNilai + ")");
        System.out.println("-------------------------------------------");
    }
}
