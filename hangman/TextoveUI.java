package sk.spse.hangman;

import java.util.Scanner;

public class TextoveUI {
    private Scanner scanner;

    public TextoveUI() {
        this.scanner = new Scanner(System.in);
    }

    public char ziskajTip() {
        System.out.print("Hádaj písmeno: ");
        String vstup = scanner.nextLine();
        return vstup.charAt(0);
    }

    public String ziskajHadaneSlovo() {
        System.out.print("Zadaj slovo, ktoré sa má hádať: ");
        String slovo = scanner.nextLine();

        for (int i = 0; i < 50; i++) {
            System.out.println();
        }

        return slovo;
    }
    public void vypisIntro() {
        System.out.println("       Vitaj v hre O B E S E N E C!");
    }

    public void vypisStavHry(Stav stav) {
        System.out.println("Slovo: " + stav.getUhadnuteZnaky());
        System.out.println("Ostáva pokusov: " + stav.getOstavaPokusov());
        System.out.println();
    }

    public void vypisVysledokHry(Stav stav) {
        if (stav.isVyhra()) {
            System.out.println("Vyhral si!");
        } else {
            System.out.println("Prehral si, hľadané slovo bolo: " + stav.getHadaneSlovo());
        }
    }

    public void vypisVysledokHadania(char tip, boolean spravnyTip) {
        if (spravnyTip) {
            System.out.println("Uhadol si ďalší znak!");
        } else {
            System.out.printf("Znak '%c' sa v hľadanom slove nenachádza.%n", tip);
        }
        System.out.println();
    }
}