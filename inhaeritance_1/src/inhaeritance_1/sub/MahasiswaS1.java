/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package inhaeritance_1.sub;

import inhaeritance_1.master.Mahasiswa;

/**
 *
 * @author Idha
 */
public class MahasiswaS1 extends Mahasiswa{
    private int jsertifikat;
    public int getJsertifikat(){return(jsertifikat);}
    public void setJsertifikat(int j){jsertifikat=j;}
    public MahasiswaS1(){
     super(); jsertifikat=0;
    }
    public MahasiswaS1(String no, String nm, String al, String tp, int th, int js){
        super(no,nm,al,tp,th); jsertifikat=js;
    }
    
    public void cetakdata(){
         System.out.printf("%10s %20s %20s %15s %15d %5d %4d 3%d\n",
       getNpm(), getNama(),getAlamat(),getTelepon(),getTahunlahir(),hitungumur(), getJml(), getJsertifikat());
    }
   
    
}
