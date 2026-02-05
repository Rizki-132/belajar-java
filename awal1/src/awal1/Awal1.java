/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package awal1;

/**
 *
 * @author Idha
 */
public class Awal1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        mahasiswa m1=new mahasiswa();
        m1.npm="2025210030";
        m1.nama="Rizki idham sofyan";
        m1.alamat="Hanjuan39, Desa Kodasari";
        m1.telepon="083817979204";
        m1.tahunlahir=1999;
        System.out.printf("Npm          =%s\n",m1.npm);
        System.out.printf("Nama         =%s\n",m1.nama);
        System.out.printf("alamat       =%s\n",m1.alamat);
        System.out.printf("telepon      =%s\n",m1.telepon);
        System.out.printf("Tahun Lahir  =%d\n",m1.tahunlahir);
    }
    
}
