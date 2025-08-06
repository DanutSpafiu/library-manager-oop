import java.util.ArrayList;
class Masina {
    private String mark;
    private String model;
    private int year;
    private int kilometers;
    private boolean diesel;

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getKilometers() {
        return kilometers;
    }

    public void setKilometers(int kilometers) {
        this.kilometers = kilometers;
    }

    public boolean isDiesel() {
        return diesel;
    }

    public void setDiesel(boolean diesel) {
        this.diesel = diesel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    //constructor
    public Masina (String mark, String model, int year, int kilometers, boolean diesel) {
        this.mark = mark;
        this.model = model;
        this.year = year;
        this.kilometers = kilometers;
        this.diesel = diesel;
    }
}

class ParcAuto {
    ArrayList<Masina> listaMasini = new ArrayList<>();
    public ParcAuto() {
        listaMasini.add(new Masina("Volkswagen", "Bora", 2001, 230000, true));
        listaMasini.add(new Masina("Dacia", "Logan", 2010, 150000, false));
        listaMasini.add(new Masina("BMW", "X5", 2015, 170000, true));
    }

    public void afiseazaToateMasinile() {
        for(Masina masina: listaMasini) {
            System.out.println(masina.getMark() + " " + masina.getModel() + ", " + masina.getYear());
        }
    }
    public void afiseazaMasiniDupa2005() {
        for(Masina masina: listaMasini) {
            if(masina.getYear() >= 2005) {
                System.out.println(masina.getMark() + " " + masina.getModel());
            }
        }
    }
    public void afiseazaMediaKilometri() {
        int avg = 0;
        int nr = 0;
        for(Masina masina: listaMasini) {
            avg +=  masina.getKilometers();
            nr++;
        }
        System.out.println("Average kilometri: " + avg/nr);

    }
}

class Demo {
    public static void main(String[] args) {
        Masina m1 = new Masina("VW", "Bora", 2001, 270000, false);
        ParcAuto p1 = new ParcAuto();
        p1.afiseazaToateMasinile();

        System.out.println("Masini dupa 2005: ");
        p1.afiseazaMasiniDupa2005();
        p1.afiseazaMediaKilometri();

    }
}
