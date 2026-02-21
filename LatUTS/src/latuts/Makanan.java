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
public class Makanan extends Yoshinoya{
    private String topping;
    public String getTopping(){return(topping);}
    public void SetToping(String t){topping=t;}
    public Makanan(){super(); topping="-";}
    public Makanan(String m, String j, int h, String t){
        super(m,j,h); topping=t;
    }
    @Override
    public void cetakdata(){
        System.out.printf("%20s %10s %5d %7s\n", getMenu(),getJenis(),getHarga(), getTopping());
    }
}
