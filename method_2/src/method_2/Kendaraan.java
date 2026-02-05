/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package method_2;

/**
 *
 * @author Idha
 */
public class Kendaraan {
    private String merk;
    private String model;
    private int tahunProduksi;
    private double kapasitasMesin;
    private double harga;

    // --- KONSTRUKTOR 1 (Tanpa Parameter) ---
    public Kendaraan() {
    }

    // --- KONSTRUKTOR 2 (3 Parameter) ---
    // ERROR KAMU TADI KARENA BAGIAN INI TIDAK TERDETEKSI / TIDAK ADA
    public Kendaraan(String merk, String model, int tahunProduksi) {
        this.merk = merk;
        this.model = model;
        this.tahunProduksi = tahunProduksi;
    }

    // --- KONSTRUKTOR 3 (5 Parameter) ---
    public Kendaraan(String merk, String model, int tahunProduksi, double kapasitasMesin, double harga) {
        this.merk = merk;
        this.model = model;
        this.tahunProduksi = tahunProduksi;
        this.kapasitasMesin = kapasitasMesin;
        this.harga = harga;
    }

    // --- ACCESSOR & MUTATOR ---
    public String getMerk() { return merk; }
    public void setMerk(String merk) { this.merk = merk; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getTahunProduksi() { return tahunProduksi; }
    public void setTahunProduksi(int tahunProduksi) { this.tahunProduksi = tahunProduksi; }

    public double getKapasitasMesin() { return kapasitasMesin; }
    public void setKapasitasMesin(double kapasitasMesin) { this.kapasitasMesin = kapasitasMesin; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public void tampilkanInfo() {
        System.out.println("Mobil: " + merk + " " + model);
        System.out.println("Tahun: " + tahunProduksi + " | Mesin: " + kapasitasMesin + "L");
        System.out.println("Harga: Rp" + harga);
        System.out.println("------------------------------");
    }
}
