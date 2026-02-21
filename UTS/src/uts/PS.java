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
class PS extends JoysPlaystation {
    private String seri;
    public String getSeri() { return seri; }
    public void setSeri(String s) { seri = s; }

    public PS() { super(); seri = "-"; }
    public PS(String k, String n, String m, String kn, double h, String s) {
        super(k, n, m, kn, h); seri = s;
    }

    @Override
    public void cetakdata() {
        super.cetakdata();
        System.out.printf(" %-10s %-10s %-10s\n", getSeri(), "-", "-");
    }
}
