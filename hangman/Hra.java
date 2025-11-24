package sk.spse.hangman;

public class Hra {
    public static void novaTextovaHra() {
        TextoveUI ui = new TextoveUI();
        ui.vypisIntro();

        String hadaneSlovo = ui.ziskajHadaneSlovo();

        Stav stav = new Stav(hadaneSlovo, 5);

        while(!stav.isGameOver()) {
            ui.vypisStavHry(stav);
            char tip = ui.ziskajTip();
            boolean spravnyTip = stav.hadaj(tip);
            ui.vypisVysledokHadania(tip, spravnyTip);
        }

        ui.vypisVysledokHry(stav);
    }

    public static void main(String[] args) {
        novaTextovaHra();
    }
}