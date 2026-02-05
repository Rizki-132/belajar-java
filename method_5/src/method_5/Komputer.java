/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package method_5;

/**
 *
 * @author Idha
 */
public class Komputer {
    // 7 Atribut dengan variasi tipe data
    private String merk;          // String
    private String prosesor;      // String
    private int ram;              // int (dalam GB)
    private int penyimpanan;      // int (dalam GB)
    private double ukuranLayar;   // double (inci)
    private char gradeKondisi;    // char (A, B, C)
    private boolean isLaptop;     // boolean (Laptop atau Desktop)

    // --- OVERLOAD KONSTRUKTOR ---

    // Konstruktor 1: Default
    public Komputer() {
        this.merk = "Unknown";
        this.prosesor = "Unknown";
        this.ram = 0;
        this.penyimpanan = 0;
        this.ukuranLayar = 0.0;
        this.gradeKondisi = '-';
        this.isLaptop = true;
    }

    // Konstruktor 2: Menengah (Merk, Prosesor, RAM)
    public Komputer(String merk, String prosesor, int ram) {
        this.merk = merk;
        this.prosesor = prosesor;
        this.ram = ram;
        this.penyimpanan = 256; // Default
        this.ukuranLayar = 14.0; // Default
        this.gradeKondisi = 'A';
        this.isLaptop = true;
    }

    // Konstruktor 3: Lengkap (7 Parameter)
    public Komputer(String merk, String prosesor, int ram, int penyimpanan, double ukuranLayar, char gradeKondisi, boolean isLaptop) {
        this.merk = merk;
        this.prosesor = prosesor;
        this.ram = ram;
        this.penyimpanan = penyimpanan;
        this.ukuranLayar = ukuranLayar;
        this.gradeKondisi = gradeKondisi;
        this.isLaptop = isLaptop;
    }

    // --- ACCESSOR (Getter) & MUTATOR (Setter) ---

    public String getMerk() { return merk; }
    public void setMerk(String merk) { this.merk = merk; }

    public String getProsesor() { return prosesor; }
    public void setProsesor(String prosesor) { this.prosesor = prosesor; }

    public int getRam() { return ram; }
    public void setRam(int ram) { this.ram = ram; }

    public int getPenyimpanan() { return penyimpanan; }
    public void setPenyimpanan(int penyimpanan) { this.penyimpanan = penyimpanan; }

    public double getUkuranLayar() { return ukuranLayar; }
    public void setUkuranLayar(double ukuranLayar) { this.ukuranLayar = ukuranLayar; }

    public char getGradeKondisi() { return gradeKondisi; }
    public void setGradeKondisi(char gradeKondisi) { this.gradeKondisi = gradeKondisi; }

    public boolean isIsLaptop() { return isLaptop; }
    public void setIsLaptop(boolean isLaptop) { this.isLaptop = isLaptop; }

    // Method Tampil Data
    public void tampilkanSpesifikasi() {
        System.out.println("Komputer: " + merk + " (" + (isLaptop ? "Laptop" : "Desktop") + ")");
        System.out.println("CPU     : " + prosesor);
        System.out.println("RAM/SSD : " + ram + "GB / " + penyimpanan + "GB");
        System.out.println("Layar   : " + ukuranLayar + " inch");
        System.out.println("Kondisi : Grade " + gradeKondisi);
        System.out.println("-------------------------------------------");
    }
}
