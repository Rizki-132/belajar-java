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
public class MahasiswaS3 extends Mahasiswa {
    private int jkonferensi, jjurnal;
    public int getJkonferensi(){return(jkonferensi);}
    public void setJkonferensi(int jk){jkonferensi=jk;}
    public int getJjurnal(){return(jjurnal);}
    public void setJjurnal(int jj){jjurnal=jj;}
    public MahasiswaS3(){
      super(); jkonferensi=0; jjurnal=0;
    }
    public MahasiswaS3(String no, String nm, String al, String tp, int th, int jk, int jj){
        super(no,nm,al,tp,th); jkonferensi=jk; jjurnal=jj;
    }
    
    public void cetakdata(){
         System.out.printf("%10s %20s %20s %15s %15d %5d %4d %3s %3d %3d\n",
       getNpm(), getNama(),getAlamat(),getTelepon(),getTahunlahir(),hitungumur(), getJml(), "-", getJkonferensi(), getJjurnal());
    }
    
}
