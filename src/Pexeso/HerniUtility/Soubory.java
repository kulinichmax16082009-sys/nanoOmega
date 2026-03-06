package Pexeso.HerniUtility;
import Pexeso.HerniPostavy.AI;
import Pexeso.HerniPostavy.Hrac;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

public class Soubory {

    FileWriter fw;
    {
        try {
            fw = new FileWriter("vysledky.txt", true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tato metoda zapise uplne <b>vsechny hodnoty hry</b> a postav, kteri ji zucastnili do souboru vysledky.txt
     * @param hraci informace o hraci, kteri se zucastnili hry
     * @param vyberSoupere umoznuje zjistit, jestli hrac hral s AI nebo s ostatnimi hraci
     * @param ai informace o hodnotach AI
     * @param herniDeska umoznuje vypsat herni desku vyplnenou
     * @param hra umoznuje zjistit viteze
     */
    public void ulozDoSouboru(Hrac[] hraci, Hra hra, HerniDeska herniDeska, AI ai, int vyberSoupere) {
        try {
            zapisInformaceOHreDoSouboru(hraci);
            if (vyberSoupere == 2) zapisAIDoSouboru(hraci, ai);
            else zapisHraceDoSouboru(hraci, hra);
            zapisDeskuVyplnenou(herniDeska);
            fw.write("\n————————————————————————————————————————————————————————————" + "\n" + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tato metoda zapise <b>stav hry</b> a jeji zakladni hodnoty
     */
    public void zapisInformaceOHreDoSouboru(Hrac[] hraci) {
        try {
            LocalTime localTime = LocalTime.now();
            LocalDate localDate = LocalDate.now();
            fw.write("Datum: " + localDate + "\n" + "Čas konce: " + localTime + "\n" + "Stav hry: ");
            if (hraci[0].getHracPredcasneUkoncilHru()) fw.write("Nedokončená ❌");
            else fw.write("Dokončená ✔️");
            fw.write("\n————————————————————————————————————————————————————————————" + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tato metoda zapise informace o boji mezi AI a clovekem a taky jestli zvitezil clovek nebo AI
     * @param hraci hrac a jeho vlastnosti
     * @param ai AI a jeho vlastnosti
     */
    public void zapisAIDoSouboru(Hrac[] hraci, AI ai) {
        try {
            fw.write(hraci[0] + "\n" + "\n" + "VS\n" + "\n");
            fw.write(String.valueOf(ai));
            if (hraci[0].getPocetShodnychKaret() < ai.getPocetShodnychKaret()) fw.write("\n" + "\n" + "\uD83C\uDFC6 ZVÍTĚZIL (podle počtu shodných karet): " + "\n" + ai);
            else if (hraci[0].getPocetShodnychKaret() > ai.getPocetShodnychKaret()) fw.write("\n" + "\n" + "\uD83C\uDFC6 ZVÍTĚZIL (podle počtu shodných karet): " + "\n" + hraci[0]);
            else fw.write("\n" + "\n" + "REMÍZA (podle počtu shodných karet)" + "\n" + "\n");

            if (hraci[0].getSkore() < ai.getSkore()) fw.write("\n" + "\n" + "\uD83C\uDFC6 ZVÍTĚZIL (podle počtu skore): " + "\n" + ai);
            else if (hraci[0].getSkore() > ai.getSkore()) fw.write("\n" + "\n" + "\uD83C\uDFC6 ZVÍTĚZIL (podle počtu skore): " + "\n" + hraci[0]);
            else fw.write("\n" + "\n" + "REMÍZA (podle počtu skore)" + "\n" + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tato metoda zapise <b>evidenci</b> vsech hracu a taky <b>viteze</b> hry
     * @param hraci vsechny hraci, kteri hrali a jejich hodnoty
     * @param hra umoznuje zjistit, jestli hra skonccila remizou a take hodnoty viteze
     */
    public void zapisHraceDoSouboru(Hrac[] hraci, Hra hra) {
        try {
            for (int i = 0; i < hraci.length; i++) {
                fw.write(hraci[i] + "\n" + "\n");
                if (hraci.length != 1 && i < hraci.length - 1) fw.write("VS\n" + "\n");
            }
            if (!hra.jeRemizaKarty(hraci)) fw.write("\uD83C\uDFC6 ZVÍTĚZIL HRAČ (podle počtu shodných karet): " + "\n" + hra.najdiVitezeZHracuKarty(hraci));
            else if (hraci.length > 1) fw.write("⚖️ REMÍZA (podle počtu shodných karet)" + "\n");
            fw.write("\n" + "\n");
            if (!hra.jeRemizaSkore(hraci)) fw.write("\uD83C\uDFC6 ZVÍTĚZIL HRAČ (podle počtu skore): " + "\n" + hra.najdiVitezeZHracuSkore(hraci));
            else if (hraci.length > 1) fw.write("⚖️ REMÍZA (podle počtu skore)" + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tato metoda vypise desku vyplnenou znaky, aby hrac mel prehled, kde kazda dvojic byla
     * @param herniDeska umoznuje pristup k desce vyplnene a jeji prvkam
     */
    public void zapisDeskuVyplnenou(HerniDeska herniDeska) {
        try {
            fw.write("\n" + "\nVAŠE DESKA: ");
            fw.write("\n" + "\n" + "     ");
            for (int i = 0; i < herniDeska.getRozmerDeskyDruhy(); i++) {
                fw.write("| Y" + (i + 1) + "  ");
            }
            fw.write("\n---------------------------------------------------------------------------------------------------\n");
            for (int i = 0; i < herniDeska.getDeskaVyplnena().length; i++) {
                if ((i+1) < 10) fw.write("X" + (i + 1) + " | ");
                else fw.write("X" + (i + 1) + "| ");
                for (int j = 0; j < herniDeska.getDeskaVyplnena()[i].length; j++) {
                    fw.write("[ " + herniDeska.getDeskaVyplnena()[i][j] + " ] ");
                }
                fw.write("\n---------------------------------------------------------------------------------------------------\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tato metoda ukoci zapisovani do souboru vysledky.txt
     */
    public void ukonciZapisovaniDoSouboru() {
        try {
            fw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}