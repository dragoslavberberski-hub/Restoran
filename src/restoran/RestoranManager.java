package restoran;

import java.util.ArrayList;

public class RestoranManager {
    private String nazivRestorana;
    private ArrayList<StavkaMenija> meni;
    private ArrayList<Porudzbina> porudzbine;
    private int sledeciBrojPorudzbine;

    public RestoranManager(String nazivRestorana) {
        setNazivRestorana(nazivRestorana);
        this.meni = new ArrayList<>();
        this.porudzbine = new ArrayList<>();
        this.sledeciBrojPorudzbine = 1;
    }

    public String getNazivRestorana() {
        return nazivRestorana;
    }

    public void setNazivRestorana(String nazivRestorana) {
        if (nazivRestorana == null || nazivRestorana.trim().isEmpty()) {
            throw new IllegalArgumentException("Naziv restorana ne sme biti prazan.");
        }
        this.nazivRestorana = nazivRestorana.trim();
    }

    public void dodajStavkuUMeni(StavkaMenija stavka) {
        if (stavka == null) {
            throw new IllegalArgumentException("Stavka ne moze biti null.");
        }
        if (pronadjiStavkuPoId(stavka.getId()) != null) {
            throw new IllegalArgumentException("Stavka sa ID " + stavka.getId() + " vec postoji u meniju.");
        }
        meni.add(stavka);
    }

    public StavkaMenija pronadjiStavkuPoId(int id) {
        for (StavkaMenija s : meni) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void ispisiMeni() {
        System.out.println("\n--- MENI: " + nazivRestorana + " ---");
        if (meni.isEmpty()) {
            System.out.println("Meni je prazan.");
            return;
        }
        for (StavkaMenija s : meni) {
            System.out.println(s.toString());
        }
    }

    public Porudzbina kreirajPorudzbinu(int brojStola) {
        Porudzbina p = new Porudzbina(sledeciBrojPorudzbine++, brojStola);
        porudzbine.add(p);
        return p;
    }

    public Porudzbina pronadjiPorudzbinu(int brojPorudzbine) {
        for (Porudzbina p : porudzbine) {
            if (p.getBrojPorudzbine() == brojPorudzbine) {
                return p;
            }
        }
        return null;
    }

    public void ispisiSvePorudzbine() {
        System.out.println("\n--- SVE PORUDZBINE ---");
        if (porudzbine.isEmpty()) {
            System.out.println("Trenutno nema porudzbina.");
            return;
        }
        for (Porudzbina p : porudzbine) {
            System.out.printf("Porudzbina #%d | Sto %d | Status: %s | Stavki: %d | Ukupno: %.2f RSD%n",
                    p.getBrojPorudzbine(), p.getBrojStola(), p.getStatus(),
                    p.getStavke().size(), p.izracunajUkupno());
        }
    }

    public double ukupanPrometZavrsenih() {
        double promet = 0;
        for (Porudzbina p : porudzbine) {
            if (p.getStatus() == Porudzbina.Status.ZAVRSENA) {
                promet += p.izracunajUkupno();
            }
        }
        return promet;
    }
}
