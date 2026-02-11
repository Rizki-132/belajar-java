/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latihan_3;

/**
 *
 * @author HP
 */
public class Latihan_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Data Input
        String namaBarang = "Harddisk WD 2 TB";
        long hargaSatuan = 1200000;
        int jumlahBeli = 5;
        boolean isDistributor = true; // Set true jika distributor, false jika bukan

        // 1. Logika Distributor (Harga menjadi 900.000 jika distributor)
        if (isDistributor) {
            hargaSatuan = 900000;
        }

        // 2. Hitung Total Harga Awal
        long totalHarga = hargaSatuan * jumlahBeli;

        // 3. Logika Diskon Berdasarkan Ketentuan Minimal Pembelian
        double persenDiskon = 0;
        if (totalHarga >= 10000000) {
            persenDiskon = 0.20; // 20%
        } else if (totalHarga >= 7000000) {
            persenDiskon = 0.15; // 15%
        } else if (totalHarga >= 5000000) {
            persenDiskon = 0.10; // 10%
        }

        // 4. Hitung Nilai Diskon dan Total Bayar
        double nilaiDiskon = persenDiskon * totalHarga;
        double totalBayar = totalHarga - nilaiDiskon;

        // --- TAMPILAN OUTPUT ---
        System.out.println("Barang : " + namaBarang);
        if (isDistributor) System.out.println("(Status: Distributor - Harga Khusus)");
        
        System.out.printf("Harga  : %d  x %d   = %d\n", hargaSatuan, jumlahBeli, totalHarga);
        
        // Menampilkan baris diskon jika ada diskon
        if (persenDiskon > 0) {
            System.out.printf("Diskon : %.0f%% x %d    = %.0f\n", (persenDiskon * 100), totalHarga, nilaiDiskon);
        } else {
            System.out.println("Diskon : 0%");
        }
        
        System.out.println("----------------------------------------------");
        System.out.printf("Total bayar         %.0f\n", totalBayar);
    }
    
}
