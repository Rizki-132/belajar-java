/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package method_5;

/**
 *
 * @author Idha
 */
public class Method_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // Contoh 1: Full Parameter
        Komputer pc1 = new Komputer("ASUS ROG", "Intel i9", 32, 1000, 15.6, 'A', true);

        // Contoh 2: Full Parameter
        Komputer pc2 = new Komputer("Apple MacBook Air", "M2 Chip", 8, 256, 13.6, 'A', true);

        // Contoh 3: Konstruktor 3 Parameter + Setter
        Komputer pc3 = new Komputer("Dell Inspiron", "Intel i5", 16);
        pc3.setPenyimpanan(512);
        pc3.setUkuranLayar(14.0);
        pc3.setIsLaptop(true);
        pc3.setGradeKondisi('B');

        // Contoh 4: Konstruktor Default + Setter (Desktop)
        Komputer pc4 = new Komputer();
        pc4.setMerk("Custom PC");
        pc4.setProsesor("AMD Ryzen 7");
        pc4.setRam(16);
        pc4.setPenyimpanan(2000);
        pc4.setUkuranLayar(24.0);
        pc4.setIsLaptop(false);
        pc4.setGradeKondisi('A');

        // Contoh 5: Menggunakan Konstruktor 3 Parameter saja (Sisanya default)
        Komputer pc5 = new Komputer("Lenovo ThinkPad", "Intel i7", 16);

        // Output ke Layar
        System.out.println("========== DAFTAR KOMPUTER ==========\n");
        pc1.tampilkanSpesifikasi();
        pc2.tampilkanSpesifikasi();
        pc3.tampilkanSpesifikasi();
        pc4.tampilkanSpesifikasi();
        pc5.tampilkanSpesifikasi();
    }
    
}
