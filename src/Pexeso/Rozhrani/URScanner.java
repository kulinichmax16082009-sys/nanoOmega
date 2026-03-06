package Pexeso.Rozhrani;
import Pexeso.HerniPostavy.AI;
import Pexeso.HerniPostavy.Hrac;
import Pexeso.HerniUtility.HerniDeska;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class URScanner {
    private final Scanner sc = new Scanner(System.in);

    /**
     * Tato metoda umozni hraci <b>vybrat herni rezim</b> prostrednictvim zadani cisla
     * @param herniRezimy pristup ke vsem moznym hernim rezimum
     * @param urText vypisuje upozorneni o neplatnem vyberu rezimu
     * @return cislo, ktere reprezentuje pozici v poli hernich rezimu
     */
    public int vyberHerniRezim(String[] herniRezimy, URText urText) {
        do {
            try {
                int vyberRezimu = sc.nextInt();
                if (vyberRezimu > 0 && vyberRezimu <= herniRezimy.length) return vyberRezimu;
            } catch (InputMismatchException e) {
                sc.nextLine();
            }
            urText.vypisText(Barvy.BLUE_BOLD + "!! Neplatný výběr herního režimu, zkuste znova !!" + Barvy.RESET);
        } while (true);
    }

    /**
     * Tato metoda umozni hraci vybrat, s kym chce hrat. Bud AI nebo clovek prostrednictvim cisla
     * @param herniSouperi pole se vsemi souperi
     * @param urText v pripade spatneho vstupu vypise chybu
     * @return cislo, ktere reprezentuje pozici v poli souperu
     */
    public int vyberHernihoSoupere(String[] herniSouperi, URText urText) {
        do {
            try {
                int vyberSoupere = sc.nextInt();
                if (vyberSoupere > 0 && vyberSoupere <= herniSouperi.length) return vyberSoupere;
            } catch (InputMismatchException e) {
                sc.nextLine();
            }
            urText.vypisText(Barvy.BLUE_BOLD + "!! Neplatný výběr herního soupeře, zkuste znova !!" + Barvy.RESET);
        } while (true);
    }

    /**
     * Tato metoda poprosi hrace <b>zadat sve jmeno</b> nebo prezdivku
     * @param hraci muzeme zmenit jmena na zadana
     * @param urText oznami hraci, aby zadal jmeno
     */
    public void zadejJmenaHracu(Hrac[] hraci, URText urText) {
        sc.nextLine();
        for (int i = 0; i < hraci.length; i++) {
            if (hraci.length == 1) urText.vypisText("Zadejte vaše jméno: ");
            else urText.vypisText("Zadejte jméno hrače číslo " + (i + 1) + ": ");
            hraci[i].setJmeno(sc.nextLine());
        }
    }

    /**
     * Tato metoda pozada hrace <b>zadat obtiznost hry</b> prostrednictvim cisla
     * @param obtiznostiHry pole vsech hernich obtiznosti
     * @param urText oznami hrace o neplatnem vstupu
     * @return cislo, ktere reprezentuje pozici v poli hernich obtiznosti
     */
    public int vyberHerniObtiznost(String[] obtiznostiHry, URText urText) {
        do {
            try {
                int vyberObtiznosti = sc.nextInt();
                if (vyberObtiznosti > 0 && vyberObtiznosti <= obtiznostiHry.length) return vyberObtiznosti;
            } catch (InputMismatchException e) {
                sc.nextLine();
            }
            urText.vypisText(Barvy.BLUE_BOLD + "!! Neplatný výběr herní obtížnosti, zkuste znova !!" + Barvy.RESET);
        } while (true);
    }

    /**
     * Tato metoda umoznuje hraci zadavat sve <b>vlastni hodnoty rozmeru</b> desky
     * @param urText vypisuje text, ktery oznamuje, jaky rozmer se musi zapsat
     * @return rozmery desky, ktere byly zadany hracem
     */
    public int[] zadejVlastniRozmeryDesky(URText urText){
        int[] rozmeryDesky = new int[2];
        do {
            try {
                urText.vypisText("‼️ POZOR ‼️ Součin vašich rozmerů musí být sudý a také <=164 a > 2");
                urText.vypisText("Vyberte ŠÍŘKU vaše desky: ");
                rozmeryDesky[0] = sc.nextInt();
                urText.vypisText("Vyberte DÉLKU vaše desky: ");
                rozmeryDesky[1] = sc.nextInt();

                int soucinRozmeru = rozmeryDesky[0] * rozmeryDesky[1];
                if (soucinRozmeru%2 == 0 && soucinRozmeru > 2 && soucinRozmeru <= 164 && rozmeryDesky[0] > 0 && rozmeryDesky[1] > 0) return rozmeryDesky;
            } catch (InputMismatchException e) {
                sc.nextLine();
            }
            urText.vypisText(Barvy.BLUE_BOLD + "!! Neplatné rozměry, zkuste znova !!" + Barvy.RESET);
        } while (true);
    }

    /**
     * Tato metoda nuti hrace odpovedet <b>ano nebo ne</b> na nejakou otazku
     * @param urText vypise otazku, na kterou hrac musi odpovedet
     * @param text otazka, na ktarou lze odpovedet ano nebo ne
     * @return false - ne, true - ano
     */
    public boolean vyberAnoNe(URText urText, String text) {
        urText.vypisText(text);
        while (true) {
            String vyberPokracovat = sc.nextLine().toLowerCase();
            if (!vyberPokracovat.isEmpty()) {
                if (vyberPokracovat.equals("ne")) return false;
                if (vyberPokracovat.equals("ano")) return true;
                urText.vypisText(Barvy.BLUE_BOLD + "!! Neplatný výběr, zkuste znova !!" + Barvy.RESET);
            }
        }
    }

    /**
     * Tato metoda <b>reprezentuje tah</b> hrace, ve kterem musi vybrat souradnice karet
     * @param herniDeska pristup k aktualni desce
     * @param ai vyuziva se jenom, aby mohl zapamatovat souradnice, ktere zadaval hrac
     * @param urText zepta se hrace na souradnice
     * @return false - hrac nenasel dvojici shodnych karet, true - naopak
     */
    public boolean hracHledaDvojice(HerniDeska herniDeska, AI ai, URText urText) {
        int[] y = new int[2], x = new int[2];
        for (int i = 0; i < 2; i++) {
            do {
                try {
                    if (herniDeska.getRozmerDeskyDruhy() != 1) {
                        urText.vypisText("Zadejte sloupec kartičky číslo " + (i + 1) + " (Yn): ");
                        x[i] = sc.nextInt() - 1;
                    } else x[i] = 0;
                    if (herniDeska.getRozmerDeskyPrvni() != 1) {
                        urText.vypisText("Zadejte řadek kartičky číslo " + (i + 1) + " (Xn): ");
                        y[i] = sc.nextInt() - 1;
                    } else y[i] = 0;
                    if (herniDeska.jePoziceRealna(x[i], y[i])) {
                        if (i == 1 && x[0] == x[1] && y[0] == y[1]) {
                            urText.vypisText(Barvy.BLUE_BOLD + "!! Nelze opakovat souřadnice, zkuste znova !!" + Barvy.RESET);
                        } else {
                            herniDeska.getDeskaProHrace()[y[i]][x[i]] = herniDeska.getDeskaVyplnena()[y[i]][x[i]];
                            ai.zapamatujKarticku(x[i], y[i], herniDeska);
                            urText.vypisDeskuProHrace(herniDeska);
                            break;
                        }
                    } else {
                        urText.vypisText(Barvy.BLUE_BOLD + "!! Neplatné souřadnice, zkuste znova !!" + Barvy.RESET);
                    }
                } catch (Exception e) {
                    urText.vypisText(Barvy.BLUE_BOLD + "!! Neplatné souřadnice, zkuste znova !!" + Barvy.RESET);
                    sc.nextLine();
                }
            } while (true);
            sc.nextLine();
        }
        return herniDeska.jsouKartyShodne(new URText(), x, y, "Našli jste dvojicí karet", "Nenašli jste dvojicí karet", this);
    }

    /**
     * Tato metoda <b>ignoruje</b> text, ktery byl zadan do konzole
     */
    public void vycistPametKonzole() {
        try {
            while (System.in.available() > 0) {
                System.in.read();
            }
        } catch (IOException _) {
        }
    }

    /**
     * Tato metoda udela velkou mezeru
     * @param urText vypise mezery
     */
    public void udelejMezeru(URText urText) {
        urText.vypisText(Barvy.YELLOW + "Až si zapamatujete kartičky, napište nějaký znak, slovo nebo dejte Enter" + Barvy.RESET);
        sc.nextLine();
        for (int i = 0; i < 10000; i++) {
            urText.vypisText("");
        }
    }
}