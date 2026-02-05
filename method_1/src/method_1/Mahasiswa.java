/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package method_1;

/**
 *
 * @author Idha
 */
public class Mahasiswa {
    private String npm,nama,alamat,telepon;
    private int tahunlahir;
    public Mahasiswa(){
        npm ="kosong"; nama="tidak ada";
        alamat="di mana saja"; telepon="-";
        tahunlahir=1999;
    }
    public Mahasiswa(String no, String nm, String al, String tp, int th){
        npm=no;
        nama=nm;
        alamat=al;
        telepon=tp;
        tahunlahir=th;
    }
    public String getNpm(){return(npm);}
    public void setNpm(String no){ npm=no;}
    public String getNama(){return(nama);}
    public void setNama(String nm){nama=nm;}
    public String getAlamat(){return(alamat);}
    public void setAlamat(String al){alamat=al;}
    public String getTelepon(){return(telepon);}
    public void setTelepon(String tp){telepon=tp;}
    public int getTahunlahir(){return(tahunlahir);}
    public void setTahunlahir(int th){tahunlahir=th;}
    public int hitungumur(){return(2026-getTahunlahir());}
    public void cetakdata(){
    System.out.printf("%10s %20s %20s %15s %5d %4d\n",
       getNpm(), getNama(),getAlamat(),getTelepon(),getTahunlahir(),hitungumur());
    }
}
