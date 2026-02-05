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
public class Method_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Contoh 1: Menggunakan Konstruktor Full Parameter
        Kendaraan mobil1 = new Kendaraan("Toyota", "GR Supra", 2023, 3.0, 2100000000.0);

        // Contoh 2: Menggunakan Konstruktor 3 Parameter & Mutator (Setter)
        Kendaraan mobil2 = new Kendaraan("Honda", "Civic Type R", 2024);
        mobil2.setHarga(1400000000.0);
        mobil2.setKapasitasMesin(2.0);

        // Contoh 3: Menggunakan Konstruktor Default & Mutator (Setter)
        Kendaraan mobil3 = new Kendaraan();
        mobil3.setMerk("Tesla");
        mobil3.setModel("Model S");
        mobil3.setTahunProduksi(2022);
        mobil3.setKapasitasMesin(0.0); // Elektrik
        mobil3.setHarga(2500000000.0);

        // Menampilkan ke layar
        System.out.println("=== DAFTAR KENDARAAN ===\n");
        mobil1.tampilkanInfo();
        mobil2.tampilkanInfo();
        mobil3.tampilkanInfo();
    }
    
}
