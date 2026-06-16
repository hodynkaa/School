package Persons;

import GUI.Szkola;
import java.util.Random;

public class WychowanieFizyczne extends Lekcja {

    private static final char[] ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    public WychowanieFizyczne() {
        super("Wychowanie Fizyczne", 10);
    }
    public static WychowanieFizyczne createWychowanieFizyczne() {
        return new WychowanieFizyczne();
    }

    private char wylosujLitere() {
        return ALPHABET[new Random().nextInt(ALPHABET.length)];
    }
    private boolean czyTylkoWylosowanaLitera(String input, char wymaganaLitera) {
        if (input.isEmpty()) {
            return false;
        }
        char lowerWymagana = Character.toLowerCase(wymaganaLitera);

        for (char znak : input.toCharArray()) {
            if (Character.toLowerCase(znak) != lowerWymagana) {
                return false;
            }
        }
        return true;
    }
    @Override
    protected boolean zaliczZadanie(int numerZadania, int modyfikator) {
        System.out.println("\n--- Zadanie WF: " + nazwyZadan[numerZadania - 1] + " (Test Szybkości) ---");

        char wylosowanaLitera = wylosujLitere();

        int bazoweWymaganie = numerZadania * 3;
        int wymaganeNacisniecia = randomizer.nextInt(1,20) - modyfikator * 2 + bazoweWymaganie;

        wymaganeNacisniecia = Math.max(3, wymaganeNacisniecia);

        System.out.println("Zadanie: Naciśnij klawisz **" + wylosowanaLitera + "** dokładnie " +
                wymaganeNacisniecia + " razy i wciśnij ENTER.");
        System.out.print("Wprowadź: ");

        String inputLine = scanner.nextLine().trim();
        int faktycznaLiczbaNacisniec = inputLine.length();

        int roznica = faktycznaLiczbaNacisniec - wymaganeNacisniecia;

        boolean czyUzytoPoprawnejLitery = czyTylkoWylosowanaLitera(inputLine, wylosowanaLitera);

        if (!czyUzytoPoprawnejLitery) {
            System.out.println(("BŁĄD! Musisz użyć TYLKO litery " + wylosowanaLitera + " w całej linii. Zadanie niezaliczoned.\n"));
            return false;
        }


        boolean czyPoprawnie = faktycznaLiczbaNacisniec == wymaganeNacisniecia;

        if (czyPoprawnie) {
            System.out.println("Zadanie wykonane! Wprowadzono " + faktycznaLiczbaNacisniec + " znaków (Różnica: "
                            + roznica + " )\n");
        } else if (faktycznaLiczbaNacisniec < wymaganeNacisniecia) {
            System.out.println("ZA MAŁO! Wprowadzono " + faktycznaLiczbaNacisniec + " znaków. Musiałeś wpisać "
                            + wymaganeNacisniecia + " więcej (Różnica: " + Math.abs(roznica)+ " )\n");
        } else{
            System.out.println("ZA DUŻO! Wprowadzono " + faktycznaLiczbaNacisniec + " znaków. Przekroczyłeś limit "
                            + wymaganeNacisniecia + " o " + Math.abs(roznica));
        }

        return czyPoprawnie;
    }

    @Override
    public void rozpocznijLekcje(Szkola gra) {
        prowadzLekcje(gra);
    }
}