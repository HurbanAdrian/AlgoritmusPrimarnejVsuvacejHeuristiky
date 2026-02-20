import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Algoritmus {
    private ArrayList<Predmet> predmety = new ArrayList<>();
    private ArrayList<Predmet> vybrane = new ArrayList<>();
    private int celkovaCena;
    private int celkovaVaha;
    private int maxPredmetovBatoh;
    private int maxVahaBatoh;
    private int pocetPredmetov;
    public Algoritmus() {
        this.maxPredmetovBatoh = 325;
        this.maxVahaBatoh = 11250;
        this.pocetPredmetov = 500;
    }

    public void nacitajSubory(String suborA, String suborC) throws IOException {
        try (
                Scanner scannerA = new Scanner(new File(suborA));
                Scanner scannerC = new Scanner(new File(suborC))
        ) {
            int index = 1;
            while (scannerC.hasNextInt() && scannerA.hasNextInt()) {
                int vaha = scannerA.nextInt();
                int cena = scannerC.nextInt();

                Predmet predmet = new Predmet(index, cena, vaha);
                this.predmety.add(predmet);
                index++;
            }
        }



    }

    public void primarnaVsuvaciaHeuristika() {
        this.vybrane.clear();
        this.celkovaCena = 0;
        this.celkovaVaha = 0;

        this.predmety.sort((a, b) -> Integer.compare(b.getCena(), a.getCena()));

        int pocet = 0;
        int zvysnaKapacita = this.maxVahaBatoh;

        for (Predmet p : this.predmety) {
            if (pocet < this.maxPredmetovBatoh && zvysnaKapacita >= p.getVaha()) {
                this.vybrane.add(p);
                zvysnaKapacita -= p.getVaha();
                this.celkovaCena += p.getCena();
                this.celkovaVaha += p.getVaha();
                pocet++;
            }
        }
    }

    public void vypisVysledok() {
        System.out.println("Vybrane predmety:");
        for (Predmet p : this.vybrane) {
            System.out.println(p.getIndex() + " (" + p.getCena() + ", " + p.getVaha() + ")");
        }
        System.out.println("Celkovy pocet -> " + this.vybrane.size());
        System.out.println("Celkova vaha -> " + this.celkovaVaha);
        System.out.println("Celkova cena -> " + this.celkovaCena);
    }

    public void vymennaHeuristika() {
        ArrayList<Predmet> nevybranePredmety = new ArrayList<>(this.predmety);
        nevybranePredmety.removeAll(this.vybrane);

        boolean zmena = true;

        while (zmena) {
            zmena = false;

            for (int i = 0; i < this.vybrane.size(); i++) {
                Predmet predmetBatoh = this.vybrane.get(i);

                for (Predmet nahradnyPredmet : nevybranePredmety) {
                    if (nahradnyPredmet.getCena() > predmetBatoh.getCena() && this.celkovaVaha - predmetBatoh.getVaha() + nahradnyPredmet.getVaha() <= this.maxVahaBatoh) {
                        this.celkovaVaha = this.celkovaVaha - predmetBatoh.getVaha() + nahradnyPredmet.getVaha();
                        this.celkovaCena = this.celkovaCena - predmetBatoh.getCena() + nahradnyPredmet.getCena();

                        nevybranePredmety.remove(nahradnyPredmet);
                        nevybranePredmety.add(predmetBatoh);

                        this.vybrane.set(i, nahradnyPredmet);
                        zmena = true;
                        break;
                    }
                }
            }
            if (zmena) {        // chcem ist zase odznovu po zmene
                break;
            }
        }
    }

    public void ulozVysledokDoSuboru(String nazovSUboru) {
        try (PrintWriter writer = new PrintWriter(nazovSUboru)) {
            writer.println("Vybrané predmety (indexy   ceny   vahy):");
            for (Predmet p : this.vybrane) {
                writer.println(p.getIndex() + "   " + p.getCena() + "   " + p.getVaha());
            }
            writer.println();
            writer.println("Počet vybraných položiek: " + this.vybrane.size());
            writer.println("Celková váha: " + this.celkovaVaha);
            writer.println("Celková cena (účelová funkcia): " + this.celkovaCena);
        } catch (IOException e) {
            System.out.println("Chyba pri zápise do súboru: " + e.getMessage());
        }
    }
}
