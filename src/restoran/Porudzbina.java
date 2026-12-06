package restoran;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Porudzbina {
    public enum Status {
        KREIRANA, U_PRIPREMI, ZAVRSENA, OTKAZANA
    }

    private int brojPorudzbine;
    private int brojStola;
    private Status status;
    private ArrayList<StavkaMenija> stavke;

    public Porudzbina(int brojPorudzbine, int brojStola) {
        setBrojPorudzbine(brojPorudzbine);
        setBrojStola(brojStola);
        this.status = Status.KREIRANA;
        this.stavke = new ArrayList<>();
    }

    public int getBrojPorudzbine() {
        return brojPorudzbine;
    }

    public void setBrojPorudzbine(int brojPorudzbine) {
        if (brojPorudzbine <= 0) {
            throw new IllegalArgumentException("Broj porudzbine mora biti veci od 0.");
        }
        this.brojPorudzbine = brojPorudzbine;
    }

    public int getBrojStola() {
        return brojStola;
    }

    public void setBrojStola(int brojStola) {
        if (brojStola <= 0 || brojStola > 100) {
            throw new IllegalArgumentException("Broj stola mora biti izmedju 1 i 100.");
        }
        this.brojStola = brojStola;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("Status porudzbine ne moze biti null.");
        }
        this.status = status;
    }

    public List<StavkaMenija> getStavke() {
        return Collections.unmodifiableList(stavke);
    }

    public void dodajStavku(StavkaMenija stavka) {
        if (stavka == null) {
            throw new IllegalArgumentException("Stavka ne moze biti null.");
        }
        if (!stavka.isDostupno()) {
            throw new IllegalStateException("Stavka '" + stavka.getNaziv() + "' trenutno nije dostupna.");
        }
        stavke.add(stavka);
    }

    public boolean ukloniStavkuPoId(int idStavke) {
        for (int i = 0; i < stavke.size(); i++) {
            if (stavke.get(i).getId() == idStavke) {
                stavke.remove(i);
                return true;
            }
        }
        return false;
    }

    // Polimorfni poziv izracunajCenu() nad elementima liste roditeljskog tipa StavkaMenija
    public double izracunajUkupno() {
        double suma = 0;
        for (StavkaMenija s : stavke) {
            suma += s.izracunajCenu();
        }
        return suma;
    }

    public void ispisiRacun() {
        System.out.println("=== Porudzbina #" + brojPorudzbine + " (Sto " + brojStola + ") | Status: " + status + " ===");
        if (stavke.isEmpty()) {
            System.out.println("Nema dodatih stavki.");
        } else {
            for (StavkaMenija s : stavke) {
                System.out.println(" - " + s.opisStavke());
            }
        }
        System.out.printf("Ukupno za naplatu: %.2f RSD%n", izracunajUkupno());
    }
}
