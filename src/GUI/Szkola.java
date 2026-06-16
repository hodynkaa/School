package GUI;

import Persons.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Szkola {

    private static Scanner scanner = new Scanner(System.in);

    private Map<String, Lekcja> dostepneLekcje;
    private List<Lekcja> ukonczoneLekcje;

    private Uczen uczen;
    private int modyfikatorTrudnosci = 0;

    public Szkola() {
        ukonczoneLekcje = new ArrayList<>();

        dostepneLekcje = new HashMap<>();
        dostepneLekcje.put("1", Matematyka.createMatematyka());
        dostepneLekcje.put("2", JezykPolski.createJezykPolski());
        dostepneLekcje.put("3", JezykAngielski.createJezykAngielski());
        dostepneLekcje.put("4", WychowanieFizyczne.createWychowanieFizyczne());
        dostepneLekcje.put("5", Informatyka.createInformatyka());
    }

    public int getModyfikatorTrudnosci() {
        return modyfikatorTrudnosci;
    }

    public void wybierzTrudnosc() {
        System.out.println("\n--- LOSOWANIE TWOJEJ CHARAKTERYSTYKI ---");
        Charakter.WartoscCharakteru wylosowanyCharakter = Charakter.WartoscCharakteru.wylosujCharakter();

        String charakterystyka = wylosowanyCharakter.getNazwa();
        this.modyfikatorTrudnosci= wylosowanyCharakter.getModyfikator();

        System.out.println("Twoja charakterystyka to: " + charakterystyka +" (Modyfikator: "
                + this.modyfikatorTrudnosci + ")\n");
        System.out.println("=================================================================================");

    }

    public void startChallenge() {
        System.out.println("=================================================================================");
        System.out.println("     Witaj w **Szkole**!");
        System.out.println("=================================================================================\n");

        this.uczen = new Uczen(scanner);

        wybierzTrudnosc();

        while (!dostepneLekcje.isEmpty()) {

            wyswietlLobby();
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("P")) {
                wyswietlPodsumowanie();
                continue;
            } else if (input.equals("EXIT")) {
                System.out.println("Opuszczasz szkołę.");
                break;
            }

            Lekcja wybranaLekcja = dostepneLekcje.get(input);

            if (wybranaLekcja != null) {
                wybranaLekcja.rozpocznijLekcje(this);
                przetworzLekcje(wybranaLekcja, input);
            } else {
                System.out.print("Nieznana komenda lub numer lekcji. Wpisz numer (1-5), 'P' lub 'EXIT'.");
            }
        }

        if (!ukonczoneLekcje.isEmpty()) {
            obliczSrednia();
        }

        System.out.println("\nKONIEC GRY");
    }

    private void wyswietlLobby() {
        System.out.println("\n--- Wybierz, na którą lekcję chcesz iść (1-5) ---");
        for (Map.Entry<String, Lekcja> entry : dostepneLekcje.entrySet()) {
            String status;
            if (entry.getValue().getZadaniaUkonczone() > 0) {
                status = "(W TRAKCIE: " + entry.getValue().getZadaniaUkonczone() + "/5, OCENA: "
                        + entry.getValue().getOcena() + ")";
            } else {
                status = "(NOWA)";
            }
            System.out.println("[" + entry.getKey() + "] " + entry.getValue().getNazwa() + " " + status);
        }
        System.out.println("\n-------------------------------------------------");
        System.out.print("Uczeń: " + uczen.getImieUcznia() + "\n");
        System.out.print("Trudność: " + modyfikatorTrudnosci + "\n");
        System.out.print("Wybierz numer, 'P' - Postęp, lub 'EXIT': ");
    }

    private void przetworzLekcje(Lekcja lekcja, String klucz) {
        if (!lekcja.czyDostepna()) {
            ukonczoneLekcje.add(lekcja);
            dostepneLekcje.remove(klucz);
            System.out.println("Lekcja " + lekcja.getNazwa() + " ZAKOŃCZONA z wynikiem " + lekcja.getOcena());
        } else {
            System.out.println("Lekcja " + lekcja.getNazwa() + " ZAWIESZONA.");
        }
    }

    private void obliczSrednia() {
        int sumaOcen = 0;
        int liczbaOcen = ukonczoneLekcje.size()-1;
        double sumaBonusow = 0.0;
        System.out.println("\n--- Podsumowanie Ocen Końcowych ---");

        for (Lekcja przedmiot : ukonczoneLekcje) {
            System.out.println(przedmiot.getNazwa() + ": " + przedmiot.getOcena() + "/5");
            sumaOcen += przedmiot.getOcena();
            if (przedmiot.getNazwa().equals("Bonus") && przedmiot.getOcena() >= 3) {
                sumaBonusow += przedmiot.getBonus();
            }
        }

        if (liczbaOcen > 0) {
            double srednia = (double) sumaOcen / liczbaOcen;
            double sredniaKoncowa = srednia + sumaBonusow;


            System.out.println("\nŚrednia ocen końcowych: " + sredniaKoncowa + "\n");

            if (sredniaKoncowa >= 4.75) {
                System.out.println("Otrzymujesz prezent: Wzorowe świadectwo z wyróżnieniem!");
            } else if (sredniaKoncowa >= 4.0) {
                System.out.println("Otrzymujesz prezent: Bardzo dobre świadectwo.");
            } else if (sredniaKoncowa >= 3.0) {
                System.out.println("Otrzymujesz prezent: Promocja do następnej klasy.");
            } else {
                System.out.println("Czeka Cię poprawka!");
            }
        } else {
            System.out.println("Brak ukończonych lekcji do obliczenia średniej.");
        }
    }

    private void wyswietlPodsumowanie() {
        int calkowitaLiczbaLekcji = 5;
        int lekcjeUkonczone = ukonczoneLekcje.size();
        int lekcjeDoZaliczenia = dostepneLekcje.size();

        System.out.println("\n*** Aktualne Podsumowanie Wyników ***");
        System.out.println("=====================================");
        System.out.println("Całkowita liczba lekcji: " + calkowitaLiczbaLekcji);
        System.out.println("Lekcje ZAKOŃCZONE (Zaliczone na trwałe): " + lekcjeUkonczone);
        System.out.println("Lekcje DO ZALICZENIA: " + lekcjeDoZaliczenia);

        if (lekcjeUkonczone > 0) {
            int sumaOcen = 0;
            System.out.println("\n--- Szczegóły ZALICZONYCH Lekcji ---");
            for (Lekcja przedmiot : ukonczoneLekcje) {
                System.out.println(" - " + przedmiot.getNazwa() + ": Ocena " + przedmiot.getOcena() + "/5");
                sumaOcen += przedmiot.getOcena();
            }
            double srednia = (double) sumaOcen / lekcjeUkonczone;
            System.out.println("Średnia z ZALICZONYCH przedmiotów: " + srednia + "\n");
        }

        if (lekcjeDoZaliczenia > 0) {
            System.out.println("\n--- Szczegóły DOSTĘPNYCH/W TRAKCIE Lekcji ---");
            for (Map.Entry<String, Lekcja> entry : dostepneLekcje.entrySet()) {
                Lekcja przedmiot = entry.getValue();
                String status;

                if (przedmiot.getZadaniaUkonczone() > 0) {
                    status = String.format("W TRAKCIE | Postęp: %d/5 | Obecna ocena (jeśli przerwiesz): %d/5",
                            przedmiot.getZadaniaUkonczone(),
                            przedmiot.getOcena());
                } else {
                    status = "NOWA (brak postępu)";
                }
                System.out.println(" - [" + entry.getKey() + "] " + przedmiot.getNazwa() + ": " + status);
            }
        }
        System.out.println("=====================================");
    }
}