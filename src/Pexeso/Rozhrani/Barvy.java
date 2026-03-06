package Pexeso.Rozhrani;

public class Barvy {
    public static String RESET = "\u001B[0m";
    public static String RED = "\u001B[31m";
    public static String GREEN = "\u001B[32m";
    public static String YELLOW = "\033[0;33m";
    public static String BLUE = "\033[0;34m";
    public static String PURPLE = "\033[0;35m";
    public static String WHITE = "\u001B[37m";
    public static String BLUE_BOLD = "\033[1;34m";
    public static String CYAN = "\u001B[36m";
    private final String[] barvyObtiznosti = {GREEN, YELLOW, RED, BLUE, PURPLE};
    private final String[] barvyHracu = {BLUE, RED, YELLOW, PURPLE, GREEN};

    public String[] getBarvyObtiznosti() {
        return barvyObtiznosti;
    }

    public String[] getBarvyHracu() {
        return barvyHracu;
    }
}