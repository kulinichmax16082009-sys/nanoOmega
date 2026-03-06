package Pexeso.HerniUtility;
import Pexeso.HerniPostavy.AI;
import Pexeso.HerniPostavy.Hrac;
import Pexeso.Rozhrani.Barvy;
import Pexeso.Rozhrani.URScanner;
import Pexeso.Rozhrani.URText;

public class Hra {

    /**
     * Tato metoda reprezentuje <b>hru Pexeso</b> a je nejhlavnejsi
     */
    public void hrat() {

        //Zakladni hodnoty
        URScanner urScanner = new URScanner();
        URText urText = new URText();
        Soubory soubory = new Soubory();
        String[] herniSouperi = {"HUMAN", "AI"};
        String[] herniRezimy = {"SOLO", "DUO", "TRIO", "QUARTET", "QUINTET"};
        String[] obtiznostiHry = {"EASY", "NORMAL", "HARD", "IMPOSSIBLE", "OWN SIZE"};
        int[] rozmery;
        int vyberRezimu;

        urText.vypisText(Barvy.CYAN + "\uD83E\uDDE0-------------PEXESO-------------\uD83E\uDDE9" + Barvy.RESET);

        //Vyber soupere
        urText.zobrazMenuSouperu(herniSouperi);
        int vyberSoupere = urScanner.vyberHernihoSoupere(herniSouperi, urText);

        //Podle vyberu soupere se vybere herni rezim
        if (vyberSoupere == 1) {
            urText.zobrazMenuRezimu(herniRezimy);
            vyberRezimu = urScanner.vyberHerniRezim(herniRezimy, urText);
        } else vyberRezimu = 1;

        //Instance dvou trid pro dalsi pouziti
        Hrac[] hraci = new Hrac[vyberRezimu];
        AI ai = new AI();

        for (int i = 0; i < vyberRezimu; i++) {
            hraci[i] = new Hrac();
            hraci[i].setHerniRezim(herniRezimy[vyberRezimu - 1]);
            hraci[i].setCisloVPoradi(i + 1);
        }
        ai.setJmeno("AI");
        ai.setHerniRezim(herniRezimy[vyberRezimu - 1]);
        ai.setCisloVPoradi(2);

        //Zadavani jmen hracu
        urScanner.zadejJmenaHracu(hraci, urText);

        do {

            //Vyber obtiznosti hry
            urText.zobrazMenuObtiznosti(obtiznostiHry);
            int vyberObtiznosti = urScanner.vyberHerniObtiznost(obtiznostiHry, urText);

            //Podle vyberu obtiznosti se vyberou rozmery
            if (vyberObtiznosti == 5) rozmery = urScanner.zadejVlastniRozmeryDesky(urText);
            else rozmery = new int[]{vyberObtiznosti * 2 + 2, vyberObtiznosti * 2 + 2};

            //spocitani koeficientu obtiznosti
            float koeficientObtiznostiHry = (float) (rozmery[0] + rozmery[1]) / 2;

            //Hra
            HerniDeska herniDeska = new HerniDeska(rozmery[0], rozmery[1]);
            herniDeska.vytvorVyplnenouDesku();
            herniDeska.vytvorDeskuProHrace();
            urText.vypisDeskuProHrace(herniDeska);

            herniSmycka(vyberSoupere, herniDeska,hraci, ai, urText, urScanner);

            //Zapisovani do hrace vsech ziskanych hodnot za dobu hry
            for (int i = 0; i < vyberRezimu; i++) {
                hraci[i].setObtiznostHry(obtiznostiHry[vyberObtiznosti - 1]);
                hraci[i].vypocitejCasHrani();
                hraci[i].vypocitejSkore(koeficientObtiznostiHry);
            }

            //Pokud hrac zadal vyber soupere 2 nacte vsechny ziskane hodnoty do AI
            if (vyberSoupere == 2) {
                ai.setObtiznostHry(obtiznostiHry[vyberObtiznosti - 1]);
                ai.vypocitejCasHrani();
                ai.vypocitejSkore(koeficientObtiznostiHry);
            }

            //Konec hry
            urText.vypisText(Barvy.GREEN + "GRATULUJEME, SKONČILI JSTE HRU ＼(^o^)／"+ Barvy.RESET);
            if (urScanner.vyberAnoNe(urText, "Chcete uložit výsledky vaše hry do souboru vysledky.txt? \n" + Barvy.GREEN + "Ano" + Barvy.RESET + " nebo " + Barvy.RED + "Ne" + Barvy.RESET)) {
                soubory.ulozDoSouboru(hraci, this, herniDeska, ai, vyberSoupere);
                urText.vypisText("Vaše výsledky této hry budou uloženy do souboru vysledky.txt \uD83D\uDCBE");
            }
            if (hraci[0].getHracPredcasneUkoncilHru()) break;
            ai.vycistPametAI();
            ai.resetHodnoty();
            for (Hrac hrac : hraci) hrac.resetHodnoty();
        } while (urScanner.vyberAnoNe(urText, "Chcete pokračovat ve hraní? \n" + Barvy.GREEN + "Ano" + Barvy.RESET + " nebo " + Barvy.RED + "Ne" + Barvy.RESET));
        soubory.ukonciZapisovaniDoSouboru();
    }

    /**
     * Tato metoda zjisti, zda-li hra skoncila remizou, tedy jestli vsechny <b>pocty shodnych karet se rovnaji</b>
     * @param hraci pristup ke vsem poctam shodnych karet vsech hracu
     * @return true - hra skoncila remizou, false - zvitezil nejaky hrac
     */
    public boolean jeRemizaKarty(Hrac[] hraci) {
        int prvniDvojice = hraci[0].getPocetShodnychKaret();
        for (Hrac hrac : hraci) {
            if (hrac.getPocetShodnychKaret() != prvniDvojice) return false;
        }
        return true;
    }

    /**
     * Tato metoda zjisti, zda-li hra skoncila remizou, tedy jestli vsechny <b>skore se rovnaji</b>
     * @param hraci pristup ke vsem poctam shodnych karet vsech hracu
     * @return true - hra skoncila remizou, false - zvitezil nejaky hrac
     */
    public boolean jeRemizaSkore(Hrac[] hraci) {
        int prvniSkore = hraci[0].getSkore();
        for (Hrac hrac : hraci) {
            if (hrac.getSkore() != prvniSkore) return false;
        }
        return true;
    }

    /**
     * Tato metoda najde mezi hrace viteze podle <b>poctu shodnych karet</b>
     * @param hraci vsechny hraci, kteri hrali
     * @return hrac s nejvetsim poctem shodnych karet, tedy vitez
     */
    public Hrac najdiVitezeZHracuKarty(Hrac[] hraci) {
        Hrac vitez = hraci[0];
        for (Hrac hrac : hraci) {
            if (vitez.getPocetShodnychKaret() < hrac.getPocetShodnychKaret())  vitez = hrac;
        }
        return vitez;
    }

    /**
     * Tato metoda najde mezi hrace viteze podle <b>poctu skore</b>
     * @param hraci vsechny hraci, kteri hrali
     * @return hrac s nejvetsim poctem shodnych karet, tedy vitez
     */
    public Hrac najdiVitezeZHracuSkore(Hrac[] hraci) {
        Hrac vitez = hraci[0];
        for (Hrac hrac : hraci) {
            if (vitez.getSkore() < hrac.getSkore())  vitez = hrac;
        }
        return vitez;
    }

    /**
     * Tato metoda je hlavni herni smycka, kde se vybiraji souradnice
     * @param vyberSoupere zalezi na nem, jestli hrac hraje s AI
     * @param herniDeska pristup k hodnotam desky
     * @param hraci umoznuje menit hodnoty hrace v dobe hry
     * @param ai umoznuje menit hodnoty AI v dobe hry
     * @param urText oslovuje hrace, ktery je na rade
     * @param urScanner umoznuje nacitat a zpracovavat hodnoty od hrace
     */
    public void herniSmycka(int vyberSoupere, HerniDeska herniDeska, Hrac[] hraci, AI ai, URText urText, URScanner urScanner) {
        boolean jsouKartyShodne;
        do {
            for (int i = 0; i < hraci.length && herniDeska.nebylyObjevenyVsechnyDvojice(); i++) {
                hraci[i].namerCasZacatkuTahu();
                do {
                    urText.oznamujiciTextProHrace(i, hraci[i].getJmeno());
                    jsouKartyShodne = urScanner.hracHledaDvojice(herniDeska, ai, urText);
                    if (jsouKartyShodne) hraci[i].pridejSpravnouDvojici();
                    hraci[i].pridejPokus();
                } while (jsouKartyShodne && herniDeska.nebylyObjevenyVsechnyDvojice());
                hraci[i].namerCasKonceTahu();
            }
            if (vyberSoupere == 2 && herniDeska.nebylyObjevenyVsechnyDvojice()) {
                ai.namerCasZacatkuTahu();
                do {
                    urText.oznamujiciTextProHrace(2, ai.getJmeno());
                    jsouKartyShodne = ai.AIHledaDvojice(herniDeska, urText, urScanner);
                    if (jsouKartyShodne) ai.pridejSpravnouDvojici();
                    ai.pridejPokus();
                } while (jsouKartyShodne && herniDeska.nebylyObjevenyVsechnyDvojice());
                ai.namerCasKonceTahu();
            }
            hraci[0].hracChceUkoncitHruDriv(herniDeska, urText, urScanner);
        } while (herniDeska.nebylyObjevenyVsechnyDvojice() && !hraci[0].getHracPredcasneUkoncilHru());
    }
}