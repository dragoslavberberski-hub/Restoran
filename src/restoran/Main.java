package restoran;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RestoranManager restoran = new RestoranManager("Kod Dragoslava");
        inicijalizujMeni(restoran);

        boolean radi = true;
        while (radi) {
            ispisiGlavniMeni(restoran.getNazivRestorana());
            int izbor = ucitajCeoBroj(scanner, "Izaberite opciju: ");

            try {
                switch (izbor) {
                    case 1:
                        restoran.ispisiMeni();
                        break;
                    case 2:
                        dodajNovoJelo(scanner, restoran);
                        break;
                    case 3:
                        dodajNovoPice(scanner, restoran);
                        break;
                    case 4:
                        kreirajNovuPorudzbinu(scanner, restoran);
                        break;
                    case 5:
                        dodajStavkuUPorudzbinu(scanner, restoran);
                        break;
                    case 6:
                        promeniStatusPorudzbine(scanner, restoran);
                        break;
                    case 7:
                        prikaziRacun(scanner, restoran);
                        break;
                    case 8:
                        restoran.ispisiSvePorudzbine();
                        System.out.printf("Ukupan promet (ZAVRSENA): %.2f RSD%n", restoran.ukupanPrometZavrsenih());
                        break;
                    case 0:
                        radi = false;
                        System.out.println("Izlaz iz aplikacije.");
                        break;
                    default:
                        System.out.println("Nepoznata opcija.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Greska: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void inicijalizujMeni(RestoranManager restoran) {
        restoran.dodajStavkuUMeni(new Jelo(1, "Karadjordjeva snicla", 980.0, true, 450, false));
        restoran.dodajStavkuUMeni(new Jelo(2, "Grilovano povrce", 620.0, true, 320, true));
        restoran.dodajStavkuUMeni(new Pice(3, "Limunada", 240.0, true, 0.33, false));
        restoran.dodajStavkuUMeni(new Pice(4, "Domace crno vino", 390.0, true, 0.20, true));
        restoran.dodajStavkuUMeni(new Jelo(5, "Palacinke sa kremom", 350.0, true, 250, true));
    }

    private static void ispisiGlavniMeni(String naziv) {
        System.out.println("\n=== " + naziv + " ===");
        System.out.println("1. Prikazi meni");
        System.out.println("2. Dodaj novo jelo");
        System.out.println("3. Dodaj novo pice");
        System.out.println("4. Kreiraj porudzbinu za sto");
        System.out.println("5. Dodaj stavku u porudzbinu");
        System.out.println("6. Promeni status porudzbine");
        System.out.println("7. Ispisi racun za porudzbinu");
        System.out.println("8. Pregled porudzbina i dnevnog prometa");
        System.out.println("0. Kraj");
    }

    private static void dodajNovoJelo(Scanner scanner, RestoranManager restoran) {
        int id = ucitajCeoBroj(scanner, "ID jela: ");
        System.out.print("Naziv jela: ");
        String naziv = scanner.nextLine();
        double cena = ucitajDouble(scanner, "Osnovna cena (RSD): ");
        int gramaza = ucitajCeoBroj(scanner, "Tezina u gramima: ");
        System.out.print("Vegetarijansko (d/n): ");
        boolean veg = scanner.nextLine().trim().equalsIgnoreCase("d");
        restoran.dodajStavkuUMeni(new Jelo(id, naziv, cena, true, gramaza, veg));
        System.out.println("Jelo je dodato u meni.");
    }

    private static void dodajNovoPice(Scanner scanner, RestoranManager restoran) {
        int id = ucitajCeoBroj(scanner, "ID pica: ");
        System.out.print("Naziv pica: ");
        String naziv = scanner.nextLine();
        double cena = ucitajDouble(scanner, "Osnovna cena (RSD): ");
        double zapremina = ucitajDouble(scanner, "Zapremina u litrima (npr. 0.5): ");
        System.out.print("Alkoholno (d/n): ");
        boolean alk = scanner.nextLine().trim().equalsIgnoreCase("d");
        restoran.dodajStavkuUMeni(new Pice(id, naziv, cena, true, zapremina, alk));
        System.out.println("Pice je dodato u meni.");
    }

    private static void kreirajNovuPorudzbinu(Scanner scanner, RestoranManager restoran) {
        int sto = ucitajCeoBroj(scanner, "Broj stola (1-100): ");
        Porudzbina p = restoran.kreirajPorudzbinu(sto);
        System.out.println("Kreirana porudzbina #" + p.getBrojPorudzbine() + " za sto " + sto + ".");
    }

    private static void dodajStavkuUPorudzbinu(Scanner scanner, RestoranManager restoran) {
        int brPor = ucitajCeoBroj(scanner, "Broj porudzbine: ");
        Porudzbina p = restoran.pronadjiPorudzbinu(brPor);
        if (p == null) {
            System.out.println("Porudzbina nije pronadjena.");
            return;
        }
        restoran.ispisiMeni();
        int idStavke = ucitajCeoBroj(scanner, "Unesite ID stavke iz menija: ");
        StavkaMenija s = restoran.pronadjiStavkuPoId(idStavke);
        if (s == null) {
            System.out.println("Stavka sa tim ID-jem ne postoji.");
            return;
        }
        p.dodajStavku(s);
        System.out.println("Dodato: " + s.getNaziv());
    }

    private static void promeniStatusPorudzbine(Scanner scanner, RestoranManager restoran) {
        int brPor = ucitajCeoBroj(scanner, "Broj porudzbine: ");
        Porudzbina p = restoran.pronadjiPorudzbinu(brPor);
        if (p == null) {
            System.out.println("Porudzbina nije pronadjena.");
            return;
        }
        System.out.println("1-KREIRANA, 2-U_PRIPREMI, 3-ZAVRSENA, 4-OTKAZANA");
        int op = ucitajCeoBroj(scanner, "Izaberite novi status: ");
        switch (op) {
            case 1: p.setStatus(Porudzbina.Status.KREIRANA); break;
            case 2: p.setStatus(Porudzbina.Status.U_PRIPREMI); break;
            case 3: p.setStatus(Porudzbina.Status.ZAVRSENA); break;
            case 4: p.setStatus(Porudzbina.Status.OTKAZANA); break;
            default: System.out.println("Pogresan izbor statusa."); return;
        }
        System.out.println("Status je promenjen u: " + p.getStatus());
    }

    private static void prikaziRacun(Scanner scanner, RestoranManager restoran) {
        int brPor = ucitajCeoBroj(scanner, "Broj porudzbine: ");
        Porudzbina p = restoran.pronadjiPorudzbinu(brPor);
        if (p == null) {
            System.out.println("Porudzbina nije pronadjena.");
            return;
        }
        p.ispisiRacun();
    }

    private static int ucitajCeoBroj(Scanner scanner, String poruka) {
        while (true) {
            System.out.print(poruka);
            String linija = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linija);
            } catch (NumberFormatException e) {
                System.out.println("Unesite ispravan ceo broj.");
            }
        }
    }

    private static double ucitajDouble(Scanner scanner, String poruka) {
        while (true) {
            System.out.print(poruka);
            String linija = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linija);
            } catch (NumberFormatException e) {
                System.out.println("Unesite ispravan broj.");
            }
        }
    }
}
