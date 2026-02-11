/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latihan_5;

/**
 *
 * @author HP
 */
public class Latihan_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int tinggi = 5;

        for (int i = 1; i <= tinggi; i++) {
            // 1. Loop untuk mencetak spasi (agar bintang geser ke tengah)
            for (int j = 1; j <= tinggi - i; j++) {
                System.out.print(" ");
            }

            // 2. Loop untuk mencetak bintang
            // Rumus: (2 * i) - 1 agar jumlah bintang ganjil (1, 3, 5, 7, 9)
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            // 3. Pindah ke baris baru
            System.out.println();
        }
    }
    
}
