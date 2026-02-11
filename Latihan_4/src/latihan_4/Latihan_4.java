/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latihan_4;

/**
 *
 * @author HP
 */
public class Latihan_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int hargaPerLembar = 1000;
        int totalLembar = 100;
        int jumlahKolom = 4;

        // Menampilkan Header Tabel
        System.out.println("Daftar Harga Fotokopi (1 - 100 Lembar)");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-8s %-12s %-8s %-12s %-8s %-12s %-8s %-12s\n", 
            "Lembar", "Harga", "Lembar", "Harga", "Lembar", "Harga", "Lembar", "Harga");
        System.out.println("--------------------------------------------------------------------------------");

        // Perulangan untuk baris (lompat 4 setiap baris)
        for (int i = 1; i <= totalLembar; i += jumlahKolom) {
            
            // Perulangan untuk mengisi 4 kolom dalam satu baris
            for (int j = 0; j < jumlahKolom; j++) {
                int lembar = i + j;
                
                // Pastikan tidak mencetak lebih dari 100
                if (lembar <= totalLembar) {
                    int harga = lembar * hargaPerLembar;
                    System.out.printf("%-8d %-12d ", lembar, harga);
                }
            }
            // Pindah ke baris baru setelah 4 kolom terisi
            System.out.println();
        }
        System.out.println("--------------------------------------------------------------------------------"); // TODO code application logic here
    }
    
}
