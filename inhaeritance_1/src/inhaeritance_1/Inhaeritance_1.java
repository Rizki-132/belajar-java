/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inhaeritance_1;

import inhaeritance_1.sub.MahasiswaS1;
import inhaeritance_1.sub.MahasiswaS3;
import inhaeritance_1.master.Mahasiswa;

/**
 *
 * @author Idha
 */
public class Inhaeritance_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       System.out.printf("%10s %20s %20s %15s %5s %5s %3s %3s %3s\n",
       "Npm","Nama","Alamat","Telepon","Tahun","Umur","sertifikat","kon","jur");
        Mahasiswa m1=new Mahasiswa();
        m1.setNpm("2025210030");
        m1.setNama("Rizki");
        m1.setAlamat("Hanjuan39, Desa Kodasari");
        m1.setTelepon("083817979204");
        m1.setTahunlahir(1999);
        m1.cetakdata();
        Mahasiswa m2=new Mahasiswa("2025210030", "Antonio","jl. Astana Anyar 11", "-", 1994);
        MahasiswaS1 m3=new MahasiswaS1("2025210030","Andin","jl. Astana Anyar 11", "-" ,1994, 7);
        MahasiswaS3 m4=new MahasiswaS3("2025210030","Atin","jl. Astana Anyar 11","-",1995,5,8);
        m2.cetakdata();
        m3.cetakdata();
        m4.cetakdata();
        System.out.println("Jumlah data"+m1.getJml()+" "+m2.getJml());
        System.out.println("tes Hitung umur " + Mahasiswa.hitungumur(1995));
        System.out.println("rata - rata"+m1.hitungrata());
      
    }
    
}
