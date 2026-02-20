public class Predmet {
    private int vaha;
    private int cena;
    private int index;

    public Predmet(int index, int cena, int vaha) {
        this.cena = cena;
        this.index = index;
        this.vaha = vaha;
    }
    public int getVaha() {
        return this.vaha;
    }
    public void setVaha(int novaVaha) {
        this.vaha = novaVaha;
    }
    public int getCena() {
        return this.cena;
    }
    public void setCena(int novaCena) {
        this.cena = novaCena;
    }
    public int getIndex() {
        return this.index;
    }
    public void setIndex(int novyIndex) {
        this.index = novyIndex;
    }
}
