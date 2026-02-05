/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package awal5;

/**
 *
 * @author Idha
 */
public class Awal5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Komputer k1=new Komputer();
       k1.merk="vurrion";
       k1.processor="Ryzen 5 5000 GT";
       k1.casing="vurrion Glassify";
       k1.jslotusb=4;
       k1.kecepatan=3.4;
       k1.supportUSB3=true;
       k1.tipe='l';
       String tipe;
       switch(k1.tipe){
            case 'd' : tipe="Dekstop";break;
            case 'l' : tipe="Laptop";break;
            case 't' : tipe="Tab";break;
            case 's' : tipe="Smartphone";break;
            default : tipe ="Tidak ada";
       }
           
       System.out.printf("%20s %20s %15s %3s %4s %5s %10s\n", 
               "Merk","Processor","Casing","USB", "Clock", "USB3","Tipe");
       System.out.printf("%20s %20s %15s %3d %5.1f %5b %10s\n", 
               k1.merk,k1.processor,k1.casing,k1.jslotusb,k1.kecepatan,k1.supportUSB3,tipe);
    }
    
}
