package restoran;

public abstract class StavkaMenija implements Naplativo {
    private int id;
    private String naziv;
    private double osnovnaCena;
    private boolean dostupno;

    public StavkaMenija(int id, String naziv, double osnovnaCena, boolean dostupno) {
        setId(id);
        setNaziv(naziv);
        setOsnovnaCena(osnovnaCena);
        setDostupno(dostupno);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID stavke mora biti veci od 0.");
        }
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException("Naziv stavke ne sme biti prazan.");
        }
        this.naziv = naziv.trim();
    }

    public double getOsnovnaCena() {
        return osnovnaCena;
    }

    public void setOsnovnaCena(double osnovnaCena) {
        if (osnovnaCena <= 0) {
            throw new IllegalArgumentException("Osnovna cena mora biti veca od 0.");
        }
        this.osnovnaCena = osnovnaCena;
    }

    public boolean isDostupno() {
        return dostupno;
    }

    public void setDostupno(boolean dostupno) {
        this.dostupno = dostupno;
    }

    @Override
    public String toString() {
        String status = dostupno ? "Dostupno" : "Nije dostupno";
        return String.format("[%d] %s | Cena: %.2f RSD | %s", id, naziv, izracunajCenu(), status);
    }
}
