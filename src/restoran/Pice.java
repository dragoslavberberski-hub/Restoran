package restoran;

public class Pice extends StavkaMenija {
    private double zapreminaLitara;
    private boolean alkoholno;

    public Pice(int id, String naziv, double osnovnaCena, boolean dostupno, double zapreminaLitara, boolean alkoholno) {
        super(id, naziv, osnovnaCena, dostupno);
        setZapreminaLitara(zapreminaLitara);
        setAlkoholno(alkoholno);
    }

    public double getZapreminaLitara() {
        return zapreminaLitara;
    }

    public void setZapreminaLitara(double zapreminaLitara) {
        if (zapreminaLitara <= 0.01 || zapreminaLitara > 5.0) {
            throw new IllegalArgumentException("Zapremina pica mora biti izmedju 0.02L i 5.0L.");
        }
        this.zapreminaLitara = zapreminaLitara;
    }

    public boolean isAlkoholno() {
        return alkoholno;
    }

    public void setAlkoholno(boolean alkoholno) {
        this.alkoholno = alkoholno;
    }

    // Za alkoholna pica dodaje se 10% akciznog/ugostiteljskog dodatka
    @Override
    public double izracunajCenu() {
        double cena = getOsnovnaCena();
        if (alkoholno) {
            cena *= 1.10;
        }
        return cena;
    }

    @Override
    public String opisStavke() {
        String vrsta = alkoholno ? "Alkoholno" : "Bezalkoholno";
        return String.format("Pice: %s (%.2fL, %s) - %.2f RSD", getNaziv(), zapreminaLitara, vrsta, izracunajCenu());
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | %.2fL | %s", zapreminaLitara, alkoholno ? "Alk." : "Bezalk.");
    }
}
