/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package awal2;

/**
 *
 * @author Idha
 */
public class Awal2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       kendaraan car=new kendaraan();
       car.merk = "Honda HR-V";
       car.model = 1.5;
       car.warna = "Hitam";
       car.harga = 48800000;
       car.tahun = 2026;
       System.out.printf("Merk mobil              =%s\n",car.merk);
        System.out.printf("Model Mobil            =%f\n",car.model);
        System.out.printf("Warna Mobil            =%s\n",car.warna);
        System.out.printf("Harga Mobil            =Rp.%d\n",car.harga);
        System.out.printf("Tahun Pmebuatan Mobil  =%d\n",car.tahun);
       
    }
    
}
