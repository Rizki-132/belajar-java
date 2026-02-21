/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uts;

/**
 *
 * @author Idha
 */
public class JoysPlaystation {
    private String kode, nama, merk, kondisi;
    private double harga;

    // Getter dan Setter
    public String getKode() { return kode; }
    public void setKode(String k) { kode = k; }
    public String getNama() { return nama; }
    public void setNama(String n) { nama = n; }
    public String getMerk() { return merk; }
    public void setMerk(String m) { merk = m; }
    public String getKondisi() { return kondisi; }
    public void setKondisi(String kn) { kondisi = kn; }
    public double getHarga() { return harga; }
    public void setHarga(double h) { harga = h; }
    
    // Constructor
    public JoysPlaystation() { 
        kode = "-"; nama = "-"; merk = "-"; kondisi = "-"; harga = 0; 
    }
    public JoysPlaystation(String k, String n, String m, String kn, double h) {
        kode = k; nama = n; merk = m; kondisi = kn; harga = h;
    }

    public void cetakdata() {
        System.out.printf("%-7s %-15s %-10s %-8s %12.0f", 
            getKode(), getNama(), getMerk(), getKondisi(), getHarga());
    }
}
