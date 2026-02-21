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
public class Yoshinoya {
    private String menu, jenis;
    private int harga;
    
    public String getMenu(){return(menu);}
    public void setMenu(String m){menu=m;}
    public String getJenis(){return(jenis);}
    public void setJenis(String j){jenis=j;}
    public int getHarga(){return(harga);}
    public void setHarga(int h){harga=h;}
    public Yoshinoya(){menu="-"; jenis="-"; harga=0;}
    public Yoshinoya(String m, String j, int h){menu=m; jenis=j; harga=h;}
    public void cetakdata(){
    System.out.printf("%20s %10s %5d\n", getMenu(),getJenis(),getHarga());}
}
