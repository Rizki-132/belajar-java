/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latihan_2;

/**
 *
 * @author HP
 */
public class Latihan_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Deklarasi variabel
        String kendaraan = "Avansa";
        int tarifPinjam = 50000;
        int biayaPerHari = 200000;
        int lamaSewa = 2;
        
        // Perhitungan total bayar
        int totalBayar = tarifPinjam + (biayaPerHari * lamaSewa);

        // Menampilkan Header
        System.out.printf("%-12s %-12s %-12s %-8s %-10s\n", 
                          "Kendaraan", "TarifPinjam", "Biaya/Hari", "Lama", "Bayar");
        
        // Menampilkan Data
        System.out.printf("%-12s %-12d %-12d %-8d %-10d\n", 
                          kendaraan, tarifPinjam, biayaPerHari, lamaSewa, totalBayar);
    }
    
}
