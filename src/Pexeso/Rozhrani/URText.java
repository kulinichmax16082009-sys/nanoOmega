package Pexeso.Rozhrani;
import Pexeso.HerniUtility.HerniDeska;

public class URText {

    private final String[] smiliky = {"\uD83E\uDD29", "\uD83D\uDE01", "\uD83D\uDE0F", "\uD83D\uDE24", "❓"};
    private final Barvy barvy = new Barvy();

    /**
     * Tato metoda vypise nejaky text
     * @param text text, ktery vypise
     */
    public void vypisText(String text) {
        System.out.println(text);
    }

    /**
     * Tato metoda oznami hraci, ze vybira dvojice
     * @param cisloHrace index hrace
     * @param jmenoHrace jmeno hrace
     */
    public void oznamujiciTextProHrace(int cisloHrace, String jmenoHrace) {
        System.out.println("Současně " + barvy.getBarvyHracu()[cisloHrace] + jmenoHrace + Barvy.RESET + " vybírá dvojice");
    }

    /**
     * Tato metoda vypise vsechny mozne herni rezimy
     * @param herniRezimy pole hernich rezimu, ktere vypise
     */
    public void zobrazMenuRezimu(String[] herniRezimy) {
        System.out.println("Vyberte si herní režim: ");
        for (int i = 0; i < herniRezimy.length; i++) {
            System.out.println((i + 1) + ") "+ barvy.getBarvyHracu()[i] + herniRezimy[i] + Barvy.RESET + " (počet hračů je - " + (i + 1) + ")");
        }
        System.out.println("(Zadejte číslovkou):");
    }

    /**
     * Tato metoda vypise vsechny mozne herni soupere
     * @param herniSouperi pole souperu, ktere vypise
     */
    public void zobrazMenuSouperu(String[] herniSouperi) {
        System.out.println("Výberte si soupéře, se kterým chcete hrat\nNa vyběr máte:");
        System.out.println("I.) " + herniSouperi[0] + " - hrajete spolu s dalšimi hrači nebo solo --- \uD83D\uDC68 / \uD83D\uDC69");
        System.out.println("II.) " + herniSouperi[1] + " - hrajete proti trochu zlepšeného randomu (umí zapamatovávát) --- \uD83E\uDD16");
        System.out.println("(Zadejte číslovkou):");
    }

    /**
     * Tato metoda vypise vsechny mozne herni obtiznosti
     * @param obtiznostiHry pole obtiznosti, ktere vypise
     */
    public void zobrazMenuObtiznosti(String[] obtiznostiHry) {
        System.out.println("Zvolte si obtížnost hry : ");
        for (int i = 0; i < obtiznostiHry.length; i++) {
            if (obtiznostiHry[i].equals("OWN SIZE")) System.out.println(barvy.getBarvyObtiznosti()[i] + (i + 1) + ") " + "?×?" + " - " + obtiznostiHry[i] + Barvy.RESET + " --- " + smiliky[i]);
            else System.out.println(barvy.getBarvyObtiznosti()[i] + (i + 1) + ") " + ((i + 1) * 2 + 2) + "×" + ((i + 1) * 2 + 2) + " - " + obtiznostiHry[i] + Barvy.RESET + " --- " + smiliky[i]);
        }
        System.out.println("(Zadejte číslovkou):");
    }

    /**
     * Tato metoda vypise aktualni desku pro hrace
     * @param herniDeska aktualni herni deska, kterou ma hrac
     */
    public void vypisDeskuProHrace(HerniDeska herniDeska) {
        System.out.print("     ");
        for (int i = 0; i < herniDeska.getRozmerDeskyDruhy(); i++) {
            System.out.print("| Y" + (i + 1) + "  ");
        }
        System.out.println();
        System.out.println("---------------------------------------------------------------------------------------------------");
        for (int i = 0; i < herniDeska.getDeskaProHrace().length; i++) {
            if ((i+1) < 10) System.out.print("X" + (i + 1) + " | ");
            else System.out.print("X" + (i + 1) + "| ");
            for (int j = 0; j < herniDeska.getDeskaProHrace()[i].length; j++) {
                if (herniDeska.getDeskaProHrace()[i][j] != ' ') System.out.print("[ " + herniDeska.getDeskaProHrace()[i][j] + " ]");
                else System.out.print("[ " + herniDeska.getDeskaProHrace()[i][j] + "  ]");
            }
            System.out.println();
            System.out.println("---------------------------------------------------------------------------------------------------");
        }
    }

    /**
     * Tato metoda vypise 3 tecky s casovym intervalem 600 milisekund
     */
    public void cekej() {
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(600);
                System.out.print(". ");
            }
            System.out.println();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}