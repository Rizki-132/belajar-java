/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uts;
import java.util.Scanner;
/**
 *
 * @author Idha
 */
public class UTS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner scn = new Scanner(System.in);
      PS p1=new PS("PS01", "PS5_Pro", "Sony", "Baru", 10000000, "CFI-2000");
      PS p2=new PS("PS02", "PS4_Slim", "Sony", "Bekas", 3500000, "CUH-2218");
      KasetGame k1=new KasetGame("G01", "Elden_Ring", "Bandai", "Baru", 800000, "RPG");
      KasetGame k2=new KasetGame("G02", "FIFA_24", "EA", "Baru", 750000, "Sport");
      KasetGame k3 = new KasetGame("G03", "Tekken_8", "Bandai", "Baru", 900000, "Fighting");
      Joystick j1=new Joystick("J01", "DualSense", "Sony", "Baru", 950000, "Wireless");
      Joystick j2=new Joystick("J02", "DS4", "Sony", "Bekas", 400000, "Wireless");
      Joystick j3=new Joystick("J03", "Logitech", "Logi", "Baru", 250000, "Wired");
      JoysPlaystation js1=new JoysPlaystation("M01", "Poster_PS", "Sony", "Baru", 50000);
      JoysPlaystation js2=new JoysPlaystation("M02", "Stand_PS", "Sony", "Baru", 150000);
      
      
      // Input Data Baru
        JoysPlaystation dt;
        String kd, nm, mk, kn, seri, gen, kon;
        double hrg; char pilih;
        
        System.out.println("=== Input Barang Baru ===");
        System.out.print("Kode: "); kd = scn.next();
        System.out.print("Nama: "); nm = scn.next();
        System.out.print("Merk: "); mk = scn.next();
        System.out.print("Kondisi: "); kn = scn.next();
        System.out.print("Harga: "); hrg = scn.nextDouble();
        System.out.print("Jenis (p/k/j/l): "); pilih = scn.next().charAt(0);
        
        switch(pilih) {
            case 'p': System.out.print("Seri: "); seri = scn.next();
                      dt = new PS(kd, nm, mk, kn, hrg, seri); break;
            case 'k': System.out.print("Genre: "); gen = scn.next();
                      dt = new KasetGame(kd, nm, mk, kn, hrg, gen); break;
            case 'j': System.out.print("Koneksi: "); kon = scn.next();
                      dt = new Joystick(kd, nm, mk, kn, hrg, kon); break;
            default:  dt = new JoysPlaystation(kd, nm, mk, kn, hrg); break;
        }
        
      System.out.println("\n---------------------------------------------------------------------------------------");
      System.out.printf("%-7s %-15s %-10s %-8s %-12s %-10s %-10s %-10s\n", 
            "Kode", "Nama", "Merk", "Kondisi", "Harga", "Seri", "Genre", "Koneksi");
      System.out.println("---------------------------------------------------------------------------------------");
      p1.cetakdata();
      p2.cetakdata();
      k1.cetakdata();
      k2.cetakdata();
      k3.cetakdata();
      j1.cetakdata();
      j2.cetakdata();
      js1.cetakdata(); System.out.println(" -           -           -");
      js2.cetakdata(); System.out.println(" -           -           -");
     
      dt.cetakdata();
      // Jika input terakhir adalah superclass murni, tambahkan penutup baris
        if (!(dt instanceof PS || dt instanceof KasetGame || dt instanceof Joystick)) {
            System.out.println(" -           -           -");
        }

        // Perhitungan Statistik Manual
        double[] semuaHarga = {p1.getHarga(), p2.getHarga(), k1.getHarga(), k2.getHarga(), 
                               k3.getHarga(), j1.getHarga(), j2.getHarga(), j3.getHarga(), 
                               js1.getHarga(), js2.getHarga(), dt.getHarga()};
        
        double max = 0, min = 999999999, total = 0;
        for(double h : semuaHarga) {
            total += h;
            if(h > max) max = h;
            if(h < min) min = h;
        }

        System.out.println("---------------------------------------------------------------------------------------");
        System.out.printf("Harga Tertinggi : Rp%,.0f\n", max);
        System.out.printf("Harga Terendah  : Rp%,.0f\n", min);
        System.out.printf("Rata-rata Harga : Rp%,.2f\n", (total / 11));
    }
}
