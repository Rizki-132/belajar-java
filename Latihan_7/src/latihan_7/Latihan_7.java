/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latihan_7;

/**
 *
 * @author HP
 */
public class Latihan_7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int batas = 100;

        System.out.println("Bilangan Prima dari 1 sampai " + batas + " adalah:");

        for (int i = 2; i <= batas; i++) {
            boolean isPrima = true;

            // Cek apakah i bisa dibagi oleh angka lain selain 1 dan dirinya sendiri
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrima = false; // Jika bisa dibagi, maka bukan prima
                    break;
                }
            }

            // Jika isPrima tetap true, maka cetak angkanya
            if (isPrima) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); // Baris baru di akhir
    }
    
}
