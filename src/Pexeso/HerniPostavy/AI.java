package Pexeso.HerniPostavy;
import Pexeso.HerniUtility.HerniDeska;
import Pexeso.Rozhrani.URScanner;
import Pexeso.Rozhrani.URText;
import java.util.ArrayList;
import java.util.Random;

public class AI extends Hrac {
    private final Random rnd = new Random();
    private final ArrayList<Integer> vsechnyX = new ArrayList<>();
    private final ArrayList<Integer> vsechnyY = new ArrayList<>();
    private final ArrayList<Character> znaky = new ArrayList<>();

    @Override
    public String toString() {
        return super.toString();
    }

    public AI() {
    }

    /**
     * Tato metoda <b>reprezentuje tah AI</b> a vybira dvojice karet, bud randomem, nebo vyuzitim vlastni pameti
     * @param herniDeska umoznuje pristup k aktualnim hodnotam desky
     * @param urText umoznuje vypisovani do konzole textu
     * @param urScanner umoznuje vycistit pamet konzole po tahu AI. Je to jen pro pripad, kdyz hrac bude zadavat hodnoty pri tahu AI
     * @return true, false - zalezi, zda-li AI typl shodne karty, nebo ne (metoda pochazi ze tridy HerniDeska)
     */
    public boolean AIHledaDvojice(HerniDeska herniDeska, URText urText, URScanner urScanner) {
        int[] y = new int[2], x = new int[2];
        urText.cekej();
        for (int i = 0; i < znaky.size(); i++) {
            for (int j = i + 1; j < znaky.size(); j++) {
                if (znaky.get(i).equals(znaky.get(j)) && herniDeska.jePoziceRealna(vsechnyX.get(i), vsechnyY.get(i)) && herniDeska.jePoziceRealna(vsechnyX.get(j), vsechnyY.get(j))) {
                    x[0] = vsechnyX.get(i);
                    y[0] = vsechnyY.get(i);
                    x[1] = vsechnyX.get(j);
                    y[1] = vsechnyY.get(j);
                    herniDeska.odkryjVybraneKarty(urText, x, y);
                    return herniDeska.jsouKartyShodne(urText, x, y, "AI našel dvojicí karet", "AI nenašel dvojicí karet", urScanner);
                }
            }
        }

        do {
            y[0] = rnd.nextInt(herniDeska.getRozmerDeskyPrvni());
            x[0] = rnd.nextInt(herniDeska.getRozmerDeskyDruhy());
        } while (!herniDeska.jePoziceRealna(x[0], y[0]));
        do {
            y[1] = rnd.nextInt(herniDeska.getRozmerDeskyPrvni());
            x[1] = rnd.nextInt(herniDeska.getRozmerDeskyDruhy());
        } while (!herniDeska.jePoziceRealna(x[1], y[1]) || (x[0] == x[1] && y[0] == y[1]));
        herniDeska.odkryjVybraneKarty(urText, x, y);

        zapamatujKarticku(x[0], y[0], herniDeska);
        zapamatujKarticku(x[1], y[1], herniDeska);
        urScanner.vycistPametKonzole();
        return herniDeska.jsouKartyShodne(urText, x, y, "AI našel dvojicí karet", "AI nenašel dvojicí karet", urScanner);
    }

    /**
     * Tato metoda prida do ArrayListu pameti AI souradnice karticek, ktere se jeste nepouzivaly
     * @param x souradnice x
     * @param y souradnice y
     * @param herniDeska umoznuje oristup k aktualni desce vyplnene znakami
     */
    public void zapamatujKarticku(int x, int y, HerniDeska herniDeska) {
        for (int i = 0; i < znaky.size(); i++) {
            if (vsechnyX.get(i) == x && vsechnyY.get(i) == y) {
                return;
            }
        }
        vsechnyX.add(x);
        vsechnyY.add(y);
        znaky.add(herniDeska.getDeskaVyplnena()[y][x]);
    }

    /**
     * Tato metoda vycisti ArrayListy pameti AI o souradnicich a znakach
     */
    public void vycistPametAI() {
        vsechnyX.clear();
        vsechnyY.clear();
        znaky.clear();
    }
}