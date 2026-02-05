/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package method_3;

/**
 *
 * @author Idha
 */
public class Method_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Contoh 1: Menggunakan Konstruktor Lengkap
        Matakuliah mk1 = new Matakuliah("Pemrograman Berorientasi Objek", "IF101", 3, 4.0, 'A');

        // Contoh 2: Menggunakan Konstruktor Minimalis + Setter
        Matakuliah mk2 = new Matakuliah("Basis Data", "IF102", 4);
        mk2.setNilaiIndeks('B');
        mk2.setBobotNilai(3.0);

        // Contoh 3: Menggunakan Konstruktor Default + Setter
        Matakuliah mk3 = new Matakuliah();
        mk3.setNamaMK("Pancasila");
        mk3.setKodeMK("KU101");
        mk3.setSks(2);
        mk3.setNilaiIndeks('A');
        mk3.setBobotNilai(4.0);

        // Menampilkan Output
        System.out.println("========= KARTU RENCANA STUDI =========");
        mk1.cetakKRS();
        mk2.cetakKRS();
        mk3.cetakKRS();
    }
    
}
