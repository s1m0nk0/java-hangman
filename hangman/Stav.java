package sk.spse.hangman;

import java.util.Arrays;

public class Stav {
    private boolean vyhra;
    private int ostavaPokusov;
    private String hadaneSlovo;
    private char[] uhadnuteZnaky;

    public Stav(String hadaneSlovo, int pokusy) {
        this.ostavaPokusov = pokusy;
        this.hadaneSlovo = hadaneSlovo;
        this.uhadnuteZnaky = new char[hadaneSlovo.length()];
        Arrays.fill(uhadnuteZnaky, '_');
        this.vyhra = false;
    }

    public boolean isVyhra() {
        return vyhra;
    }

    public boolean isGameOver() {
        if (ostavaPokusov == 0) {
            return true;
        } else {
            return false;
        }
    }
    public int getOstavaPokusov() {
        return ostavaPokusov;
    }

    public String getHadaneSlovo() {
        return hadaneSlovo;
    }

    public String getUhadnuteZnaky() {
        return String.valueOf(uhadnuteZnaky);
    }

    public boolean hadaj(char tip) {
        boolean spravnyTip = false;
        for (int i = 0; i < hadaneSlovo.length(); i++) {
            if (Character.toLowerCase(hadaneSlovo.charAt(i)) == Character.toLowerCase(tip)) {
                uhadnuteZnaky[i] = hadaneSlovo.charAt(i);
                spravnyTip = true;
            }
        }
        if (!spravnyTip) {
            ostavaPokusov--;
        }
        if (getHadaneSlovo().equals(getUhadnuteZnaky())) {
            vyhra = true;
        }
        return spravnyTip;
    }



}
