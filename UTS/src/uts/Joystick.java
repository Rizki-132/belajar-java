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
class Joystick extends JoysPlaystation {
    private String koneksi;
    public String getKoneksi() { return koneksi; }
    public void setKoneksi(String kns) { koneksi = kns; }

    public Joystick() { super(); koneksi = "-"; }
    public Joystick(String k, String n, String m, String kn, double h, String kns) {
        super(k, n, m, kn, h); koneksi = kns;
    }

    @Override
    public void cetakdata() {
        super.cetakdata();
        System.out.printf(" %-10s %-10s %-10s\n", "-", "-", getKoneksi());
    }
}
