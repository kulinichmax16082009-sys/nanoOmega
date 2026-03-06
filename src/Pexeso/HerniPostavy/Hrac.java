package Pexeso.HerniPostavy;
import Pexeso.HerniUtility.HerniDeska;
import Pexeso.Rozhrani.Barvy;
import Pexeso.Rozhrani.URScanner;
import Pexeso.Rozhrani.URText;

public class Hrac {
    private String jmeno;
    private String obtiznostHry;
    private String herniRezim;
    private int skore;
    private int pocetPokusu;
    private int pocetShodnychKaret;
    private double casHrani;
    private int cisloVPoradi;
    private double casZacatkuTahu;
    private double casKonceTahu;
    private boolean hracPredcasneUkoncilHru;

    public Hrac() {
        this.jmeno = null;
        this.obtiznostHry = null;
        this.herniRezim = null;
        this.skore = 0;
        this.pocetPokusu = 0;
        this.pocetShodnychKaret = 0;
        this.casHrani = 0;
        this.cisloVPoradi = 0;
        this.casZacatkuTahu = 0;
        this.casKonceTahu = 0;
        this.hracPredcasneUkoncilHru = false;
    }

    /**
     * Tato metoda <b>vypocita skore</b> s zadanimi hodnotami
     * @param koeficientObtiznostiHry reprezentuje koeficient obtiznosti, ve ktere hral hrac, aby skore zalezel na vice promennych
     */
    public void vypocitejSkore(float koeficientObtiznostiHry) {
        if (casHrani == 0) skore += 0;
        else if (casHrani <= 1) skore += Math.round((500 * koeficientObtiznostiHry) / (pocetPokusu - pocetShodnychKaret + 1));
        else skore += (int) Math.round((500 * koeficientObtiznostiHry) / (pocetPokusu - pocetShodnychKaret + casHrani));
    }

    /**
     * Tato metoda vypocita, kolik <b>casu stravil hrac behem 1 tahu</b>
     */
    public void vypocitejCasHrani() {
        casHrani = (double) Math.round((((casKonceTahu - casZacatkuTahu) / 1000) / 60) * 100) / 100;
    }

    /**
     * Tato metoda meri cas na <b>zacatku hry</b>
     */
    public void namerCasZacatkuTahu() {
        casZacatkuTahu += System.currentTimeMillis();
    }

    /**
     * Tato metoda meri cas na <b>konci hry</b>
     */
    public void namerCasKonceTahu() {
        casKonceTahu += System.currentTimeMillis();
    }

    /**
     * Tato metoda <b>po kazdem 15. tahu se zepta</b> hrace, jestli porad chce pokracovat ve hrani
     * @param herniDeska umoznuje overit, jestli uz hrac nevyhral
     * @param urText vypis
     * @param urScanner nacita volbu hrace, jestli chce pokracovat nebo ne
     */
    public void hracChceUkoncitHruDriv(HerniDeska herniDeska, URText urText, URScanner urScanner) {
        if (pocetPokusu%15 == 0 && herniDeska.nebylyObjevenyVsechnyDvojice()) {
            if (!urScanner.vyberAnoNe(urText, "Chcete pokračovat ve hraní? \n" + Barvy.GREEN + "Ano" + Barvy.RESET + " nebo " + Barvy.RED + "Ne" + Barvy.RESET)) {
                hracPredcasneUkoncilHru = true;
            }
        }
    }

    /**
     * Tato metoda <b>pricte +1 pokus</b> do celkoveho poctu pokusu
     */
    public void pridejPokus() {
        pocetPokusu++;
    }

    /**
     * Tato metoda <b>pricte +1 spravnou dvojici</b> do celkoveko poctu spravnych dvojic
     */
    public void pridejSpravnouDvojici() {
        pocetShodnychKaret++;
    }

    /**
     * Tato metoda <b>vynuluje vsechny hodnoty</b> cas zacatku tahu, cas konce tahu, cas hrani, pocet pokusu a pocet shodnych karet
     */
    public void resetHodnoty() {
        casHrani = 0;
        casZacatkuTahu = 0;
        casKonceTahu = 0;
        pocetPokusu = 0;
        pocetShodnychKaret = 0;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public void setObtiznostHry(String obtiznostHry) {
        this.obtiznostHry = obtiznostHry;
    }

    public void setHerniRezim(String herniRezim) {
        this.herniRezim = herniRezim;
    }

    public int getPocetShodnychKaret() {
        return pocetShodnychKaret;
    }

    public void setCisloVPoradi(int cisloVPoradi) {
        this.cisloVPoradi = cisloVPoradi;
    }

    public boolean getHracPredcasneUkoncilHru() {
        return hracPredcasneUkoncilHru;
    }

    public String getJmeno() {
        return jmeno;
    }

    public int getSkore() {
        return skore;
    }

    @Override
    public String toString() {
        return " --- Herní režim: " + herniRezim + " --- " +
                "\nČíslo v pořadi: " + cisloVPoradi +
                "\nJméno: " + jmeno +
                "\nSkore: " + skore +
                "\nČas hraní: " + casHrani +" min"+
                "\nObtížnost: " + obtiznostHry +
                "\nPočet pokusů: " + pocetPokusu +
                "\nPočet spravných dvojic: " + pocetShodnychKaret;
    }
}