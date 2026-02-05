/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package awal3;

/**
 *
 * @author Idha
 */
public class Awal3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Matakuliah mk=new Matakuliah();
        mk.kode="MK01";
        mk.nama="Pemrograman Berorientasi Objek";
        mk.sks= 3;
        mk.KKM= 80.5;
        mk.nilaiTarget = 'A';
        
        System.out.printf("Kode Matakuliah          =%s\n",mk.kode);
        System.out.printf("Nama Matakuliah          =%s\n",mk.nama);
        System.out.printf("Jumlah SKS               =%d\n",mk.sks);
        System.out.printf("KKM                      =%f\n",mk.KKM);
        System.out.printf("Target Nilai             =%c\n",mk.nilaiTarget);
    }
    
}
