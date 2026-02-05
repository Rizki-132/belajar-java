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
public class Method_4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Contoh 1: Menggunakan Konstruktor Lengkap
        Buku buku1 = new Buku("Laskar Pelangi", "Andrea Hirata", 529, 95000.0, true);

        // Contoh 2: Menggunakan Konstruktor Menengah + Setter
        Buku buku2 = new Buku("Harry Potter", "J.K. Rowling");
        buku2.setJumlahHalaman(300);
        buku2.setHarga(150000.0);
        buku2.setTersedia(false); // Misal sedang dipinjam

        // Contoh 3: Menggunakan Konstruktor Default + Setter
        Buku buku3 = new Buku();
        buku3.setJudul("Filosofi Teras");
        buku3.setPenulis("Henry Manampiring");
        buku3.setJumlahHalaman(320);
        buku3.setHarga(110000.0);
        buku3.setTersedia(true);

        // Menampilkan Output ke Layar
        System.out.println("========= DAFTAR PERPUSTAKAAN =========");
        buku1.tampilkanDetail();
        buku2.tampilkanDetail();
        buku3.tampilkanDetail();
    }
    
}
