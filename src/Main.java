// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Algoritmus algoritmus = new Algoritmus();
        try {
            algoritmus.nacitajSubory("H2_a.txt", "H2_c.txt");
            System.out.println("Priamrna vsuvacia heuristika:");
            algoritmus.primarnaVsuvaciaHeuristika();
            algoritmus.vypisVysledok();
            algoritmus.ulozVysledokDoSuboru("primarnaVsuvacia_heuristika.txt");

            System.out.println();
            System.out.println("Vymenna heuristika:");
            algoritmus.vymennaHeuristika();
            algoritmus.vypisVysledok();
            algoritmus.ulozVysledokDoSuboru("vymenna_heuristike.txt");

        } catch (Exception e) {
            System.out.println("Chyba " + e.getMessage());
        }

    }
}