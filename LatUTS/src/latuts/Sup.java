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
public class Sup extends Yoshinoya{
    private boolean bumbu;
    public boolean isBumbu(){return(bumbu);}
    public void setBumbu(boolean b){bumbu=b;}
    public Sup(){super(); bumbu=false; }
    public Sup(String m, String j, int h, boolean b){
        super(m,j,h); bumbu=b;
    }
    @Override
    public void cetakdata(){
        System.out.printf("%20s %10s %5d %7s %6s %5b\n",getMenu(),getJenis(),getHarga(),"-","-",isBumbu());
    }
}
