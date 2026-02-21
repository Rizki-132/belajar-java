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
class KasetGame extends JoysPlaystation {
    private String genre;
    public String getGenre() { return genre; }
    public void setGenre(String g) { genre = g; }

    public KasetGame() { super(); genre = "-"; }
    public KasetGame(String k, String n, String m, String kn, double h, String g) {
        super(k, n, m, kn, h); genre = g;
    }

    @Override
    public void cetakdata() {
        super.cetakdata();
        System.out.printf(" %-10s %-10s %-10s\n", "-", getGenre(), "-");
    }
}
