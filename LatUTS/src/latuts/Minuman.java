/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latuts;

/**
 *
 * @author Idha
 */
public class Minuman extends Yoshinoya {
    private String ukuran;
    public String getUkuran(){return(ukuran);}
    public void setUkuran(String u){ukuran=u;}
    public Minuman(){
        super(); ukuran="-";
    }
    public Minuman(String m, String j, int h, String u){
        super(m,j,h); ukuran=u;
    }
    @Override
    public void cetakdata(){
        System.out.printf("%20s %10s %5d %7s %6s\n", getMenu(),getJenis(),getHarga(),"-",getUkuran());
    }
}
