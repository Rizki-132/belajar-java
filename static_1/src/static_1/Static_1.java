/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package static_1;

/**
 *
 * @author Idha
 */
public class Static_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       System.out.printf("%10s %20s %20s %15s %5s %5s\n",
       "Npm","Nama","Alamat","Telepon","Tahun","Umur");
        Mahasiswa m1=new Mahasiswa();
        m1.setNpm("2025210030");
        m1.setNama("Rizki idham sofyan");
        m1.setAlamat("Hanjuan39, Desa Kodasari");
        m1.setTelepon("083817979204");
        m1.setTahunlahir(1999);
        m1.cetakdata();
        Mahasiswa m2=new Mahasiswa("2025210030", "Antonio","jl. Astana Anyar 11", "-", 1994);
        m2.cetakdata();
        System.out.println("Jumlah data"+m1.getJml()+" "+m2.getJml());
        System.out.println("tes Hitung umur " + Mahasiswa.hitungumur(1995));
        System.out.println("rata - rata"+m1.hitungrata());
    }
    
}
