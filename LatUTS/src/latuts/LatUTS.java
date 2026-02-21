/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package latuts;
import java.util.Scanner;
/**
 *
 * @author Idha
 */
public class LatUTS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        Makanan mk1=new Makanan("Karage","Makanan",32727,"-");
        Minuman mn1=new Minuman("Cendol","Minuman",22723,"10 oz");
        Sup sp1=new Sup("Miso sup","Sup",10000,false);
        Yoshinoya ys1=new Yoshinoya("Koin","Mainan",40000);
        Yoshinoya dt=new Yoshinoya();
        char pilihjenis;
        String menu,jenis,topping,ukuran;
        int harga; boolean bumbu;
        System.out.printf("menu : ");menu=scn.next();
        System.out.printf("harga : ");harga=scn.nextInt();
        System.out.printf("pilih jenis (k-makanan,n-minuman,s-sup,i-mainan)");
        pilihjenis=scn.next().charAt(0);
        switch(pilihjenis){
            case 'k': case'K': jenis="Makanan";
            System.out.printf("topping : ");topping=scn.next();
            dt=new Makanan(menu,jenis,harga,topping);break;
            case 'n': case 'N': jenis="Minuman";
            System.out.printf("ukuran : ");ukuran=scn.next();
            dt=new Minuman(menu,jenis,harga,ukuran);break;
            case 's': case 'S': jenis="Sup";
            System.out.printf("bumbu : ");bumbu=scn.nextBoolean();
            dt=new Sup(menu,jenis,harga,bumbu);break;
            default: jenis="Mainan";
            dt=new Yoshinoya(menu,jenis,harga);break;
        }
         System.out.printf("%20s %10s %5s %7s %6s %5s\n", "Menu","jenis","Harga","Topping","Ukuran","Bumnu");
         mk1.cetakdata(); 
         mn1.cetakdata();
         sp1.cetakdata();
         ys1.cetakdata();
         dt.cetakdata();
    }
    
}
