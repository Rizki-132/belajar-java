/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package method_4;

/**
 *
 * @author Idha
 */
public class Buku {
    private String judul;
    private String penulis;
    private int jumlahHalaman;
    private double harga;
    private boolean tersedia; // Tipe data boolean

    // --- OVERLOAD KONSTRUKTOR ---

    // Konstruktor 1: Default
    public Buku() {
        this.judul = "Tanpa Judul";
        this.penulis = "Anonim";
        this.jumlahHalaman = 0;
        this.harga = 0.0;
        this.tersedia = false;
    }

    // Konstruktor 2: Menengah (Judul dan Penulis saja)
    public Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        this.jumlahHalaman = 0;
        this.harga = 0.0;
        this.tersedia = true; // Default dianggap tersedia
    }

    // Konstruktor 3: Lengkap (Full Parameter)
    public Buku(String judul, String penulis, int jumlahHalaman, double harga, boolean tersedia) {
        this.judul = judul;
        this.penulis = penulis;
        this.jumlahHalaman = jumlahHalaman;
        this.harga = harga;
        this.tersedia = tersedia;
    }

    // --- ACCESSOR (Getter) & MUTATOR (Setter) ---

    public String getJudul() { return judul; }
    public void setJudul(String judul) { this.judul = judul; }

    public String getPenulis() { return penulis; }
    public void setPenulis(String penulis) { this.penulis = penulis; }

    public int getJumlahHalaman() { return jumlahHalaman; }
    public void setJumlahHalaman(int jumlahHalaman) { this.jumlahHalaman = jumlahHalaman; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    // Khusus boolean, biasanya getter menggunakan awalan 'is'
    public boolean isTersedia() { return tersedia; }
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    // Method untuk menampilkan data buku
    public void tampilkanDetail() {
        System.out.println("Judul     : " + judul);
        System.out.println("Penulis   : " + penulis);
        System.out.println("Halaman   : " + jumlahHalaman + " hlm");
        System.out.println("Harga     : Rp" + harga);
        System.out.println("Tersedia  : " + (tersedia ? "Ya (Bisa dipinjam)" : "Tidak (Sudah dipinjam)"));
        System.out.println("-------------------------------------------");
    }
}
