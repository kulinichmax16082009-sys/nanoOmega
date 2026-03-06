package Pexeso.HerniUtility;
import Pexeso.Rozhrani.Barvy;
import Pexeso.Rozhrani.URScanner;
import Pexeso.Rozhrani.URText;
import java.util.ArrayList;
import java.util.Collections;

public class HerniDeska {
    private final char[][] deskaVyplnena;
    private final char[][] deskaProHrace;
    private final ArrayList<Character> karticky;
    private final int rozmerDeskyPrvni;
    private final int rozmerDeskyDruhy;

    public HerniDeska(int rozmerDeskyPrvni, int rozmerDeskyDruhy) {
        this.rozmerDeskyPrvni = rozmerDeskyPrvni;
        this.rozmerDeskyDruhy = rozmerDeskyDruhy;
        this.deskaVyplnena = new char[rozmerDeskyPrvni][rozmerDeskyDruhy];
        this.deskaProHrace = new char[rozmerDeskyPrvni][rozmerDeskyDruhy];
        this.karticky = new ArrayList<>();
    }

    /**
     * Tato metoda vytvori desku predem vyplnenou znakama na random pozici, ze ktere se budou cerpat do desky pro hrace
     */
    public void vytvorVyplnenouDesku() {
        for(int i = 0; i < (rozmerDeskyPrvni * rozmerDeskyDruhy) / 2; i++) {
            String obrazky = "ABCDあ랜♣♠♥♦♫♪$€£♜♞♛♚☂☁√❁♡✩♨☾⛏⚱☀✈☯✉☠⛴⚒⚡❄➴?☢⚠☄♆☘❤EFGHIJKLMNOPQRSTUVWXYZΔπΣβΦᗯŁ⌬⟁ᛟ⚑⨍℧⨗";
            karticky.add(obrazky.charAt(i));
            karticky.add(obrazky.charAt(i));
        }
        Collections.shuffle(karticky);
        int index = 0;
        for (int i = 0; i < deskaVyplnena.length; i++) {
            for (int j = 0; j < deskaVyplnena[i].length; j++) {
                deskaVyplnena[i][j] = karticky.get(index++);
            }
        }
    }

    /**
     * Tato metoda vytvori desku pro hrace, ktera bude vyplenena prvkem '⬛'
     */
    public void vytvorDeskuProHrace() {
        for (int i = 0; i < deskaProHrace.length; i++) {
            for (int j = 0; j < deskaProHrace[i].length; j++) {
                deskaProHrace[i][j] = '⬛';
            }
        }
    }

    /**
     * Tato metoda zjisti, zda-li alespon jeden prvek se rovna '⬛'
     * @return true - jeste ne vsechny prvky se rovnaji ' ', false - uz vsechny prvky se rovnaji ' '
     */
    public boolean nebylyObjevenyVsechnyDvojice() {
        for (char[] karticky : deskaProHrace) {
            for (char znaky : karticky) {
                if (znaky == '⬛') return true;
            }
        }
        return false;
    }

    /**
     * Tato metoda overi, jestli souradnice obou karticek byly zadany spravne
     * @param x souradnice x
     * @param y souradnice y
     * @return true - souradnice jsou spravne, false - souradnice nejsou spravne
     */
    public boolean jePoziceRealna(int x, int y) {
        return x >= 0 && x < rozmerDeskyDruhy && y >= 0 && y < rozmerDeskyPrvni && deskaProHrace[y][x] != ' ';
    }

    /**
     * Tato metoda odkryje (vymeni prvky pole za ' ') nebo skryje (vymeni prvky pole za '⬛'), zalezi na tom, jestli se prvky rovnaji
     * @param urText umoznuje vypisovani, jestli nekdo nasel dvojici karet, nebo ne
     * @param x souradnice x
     * @param y souradnice y
     * @param textNasel text, ktery se vypise, pokud nekdo nasel dvojici karet
     * @param textNeNasel text, ltery se vypise, pokud nekdo nenasel dvojici karet
     * @param urScanner umoznuje vypsat velkou mezeru, aby hrac nemohl podvadet
     * @return true -  reprezentuhe shodnost karet, false - naopak
     */
    public boolean jsouKartyShodne(URText urText, int[] x, int[] y, String textNasel, String textNeNasel, URScanner urScanner) {
        if (deskaProHrace[y[0]][x[0]] == deskaProHrace[y[1]][x[1]]) {
            urText.vypisText(Barvy.GREEN + textNasel + Barvy.RESET);
            deskaProHrace[y[0]][x[0]] = deskaProHrace[y[1]][x[1]] = ' ';
            urText.vypisDeskuProHrace(this);
            return true;
        } else {
            System.out.println(Barvy.RED + textNeNasel + Barvy.RESET);
            urScanner.udelejMezeru(urText);
            deskaProHrace[y[0]][x[0]] = deskaProHrace[y[1]][x[1]] = '⬛';
            urText.vypisDeskuProHrace(this);
            return false;
        }
    }

    /**
     * Tato metoda odkryje jenom vybrane karty (Pouziti pro AI)
     * @param urText umoznuje vypisovani aktualni desky
     * @param x souradnice x
     * @param y souradnice y
     */
    public void odkryjVybraneKarty(URText urText, int[] x, int[] y) {
        deskaProHrace[y[0]][x[0]] = deskaVyplnena[y[0]][x[0]];
        urText.vypisDeskuProHrace(this);
        urText.cekej();
        deskaProHrace[y[1]][x[1]] = deskaVyplnena[y[1]][x[1]];
        urText.vypisDeskuProHrace(this);
    }

    public char[][] getDeskaVyplnena() {
        return deskaVyplnena;
    }

    public char[][] getDeskaProHrace() {
        return deskaProHrace;
    }

    public int getRozmerDeskyDruhy() {
        return rozmerDeskyDruhy;
    }

    public int getRozmerDeskyPrvni() {
        return rozmerDeskyPrvni;
    }
}