import java.util.ArrayList;

class Carte {
    private String titlu;
    private String autor;
    private int an;
    private int numarPagini;
    private boolean disponibila;

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAn() {
        return an;
    }

    public void setAn(int an) {
        this.an = an;
    }

    public int getNumarPagini() {
        return numarPagini;
    }

    public void setNumarPagini(int numarPagini) {
        this.numarPagini = numarPagini;
    }

    public boolean isDisponibila() {
        return disponibila;
    }

    public void setDisponibila(boolean disponibila) {
        this.disponibila = disponibila;
    }

    @Override
    public String toString() {
        return titlu + " de " + autor + " (" + an + "), " + numarPagini + " pagini, " +
                (disponibila ? "disponibilă" : "împrumutată");
    }
    public Carte(String titlu, String autor, int an, int numarPagini,  boolean disponibila) {
        this.titlu = titlu;
        this.autor = autor;
        this.an = an;
        this.numarPagini = numarPagini;
        this.disponibila = disponibila;
    }
}

class Biblioteca {
    ArrayList<Carte> carti = new ArrayList<>();

    public void adaugaCarte(Carte carte) {
        carti.add(carte);
    }
    public void afiseazaCartiDupa1900() {
        for (Carte carte : carti) {
            if (carte.getAn() >= 1900) {
                System.out.println(carte);
            }
        }
    }
    public void afiseazaCarti() {
        for(Carte carte : carti) {
            System.out.println(carte);
        }
    }

}

class Demo {
    public static void main(String[] args) {
    Biblioteca bi = new Biblioteca();

    Carte c1 = new Carte("Moara cu Noroc", "Ioan Slavici", 1881, 107, true);
    Carte c2 = new Carte("Ion", "Liviu Rebreanu", 1920, 500, false);
    Carte c3 = new Carte("Amintiri din copilărie", "Ion Creangă", 1880, 180, true);

    bi.adaugaCarte(c1);
    bi.adaugaCarte(c2);
    bi.adaugaCarte(c3);

    bi.afiseazaCarti();
    bi.afiseazaCartiDupa1900();
    }
}
