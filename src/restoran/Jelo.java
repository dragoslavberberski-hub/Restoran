package restoran;

public class Jelo extends StavkaMenija {
    private int tezinaGrami;
    private boolean vegetarijansko;

    public Jelo(int id, String naziv, double osnovnaCena, boolean dostupno, int tezinaGrami, boolean vegetarijansko) {
        super(id, naziv, osnovnaCena, dostupno);
        setTezinaGrami(tezinaGrami);
        setVegetarijansko(vegetarijansko);
    }

    public int getTezinaGrami() {
        return tezinaGrami;
    }

    public void setTezinaGrami(int tezinaGrami) {
        if (tezinaGrami < 50 || tezinaGrami > 2500) {
            throw new IllegalArgumentException("Tezina jela mora biti izmedju 50g i 2500g.");
        }
        this.tezinaGrami = tezinaGrami;
    }

    public boolean isVegetarijansko() {
        return vegetarijansko;
    }

    public void setVegetarijansko(boolean vegetarijansko) {
        this.vegetarijansko = vegetarijansko;
    }

    // Ako je porcija veca od 400g, dodaje se 15% na osnovnu cenu
    @Override
    public double izracunajCenu() {
        double cena = getOsnovnaCena();
        if (tezinaGrami > 400) {
            cena *= 1.15;
        }
        return cena;
    }

    @Override
    public String opisStavke() {
        String tip = vegetarijansko ? "Vegetarijansko" : "Sa mesom";
        return String.format("Jelo: %s (%dg, %s) - %.2f RSD", getNaziv(), tezinaGrami, tip, izracunajCenu());
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | %dg | %s", tezinaGrami, vegetarijansko ? "Veg" : "Ne-veg");
    }
}
