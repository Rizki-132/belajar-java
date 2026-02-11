/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latihan_6;

/**
 *
 * @author HP
 */
public class Latihan_6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int angka = 1; // Angka awal
        int baris = 4; // Jumlah baris ke bawah
        int kolom = 4; // Jumlah kolom ke samping

        for (int i = 1; i <= baris; i++) {
            for (int j = 1; j <= kolom; j++) {
                // %-5d artinya mencetak angka dengan jarak 5 karakter agar rapi
                System.out.printf("%-5d", angka);
                angka++; // Tambah angka setelah dicetak
            }
            // Pindah baris setelah mencetak 4 kolom
            System.out.println();
        }
    }
    
}
