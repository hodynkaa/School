package Persons;

import GUI.Szkola;
import java.util.InputMismatchException;

public class Matematyka extends Lekcja {

    private static final int BAZOWY_ZAKRES = 10;
    private int aktualnyModM;

    public Matematyka() {
        super("Matematyka", 20);
    }
    public static Matematyka createMatematyka() {
        return new Matematyka();
    }

    @Override
    protected boolean zaliczZadanie(int numerZadania, int modyfikator) {
        System.out.println("\n--- Zadanie Matematyka: " + nazwyZadan[numerZadania - 1] + " ---");


        int efektywnyModM = this.aktualnyModM;



        int maxLiczba = BAZOWY_ZAKRES + (numerZadania * 5);
        int liczba1 = randomizer.nextInt(maxLiczba - 5) + 5;
        int liczba2 = randomizer.nextInt(maxLiczba - 5) + 5;

        int poprawnyWynik;
        String dzialanie;

        switch (numerZadania) {
            case 1:
                dzialanie = liczba1 + " + " + liczba2;
                poprawnyWynik = liczba1 + liczba2;
                break;
            case 2:
                if (liczba1 < liczba2) {
                    int temp = liczba1;
                    liczba1 = liczba2;
                    liczba2 = temp;
                }
                dzialanie = liczba1 + " - " + liczba2;
                poprawnyWynik = liczba1 - liczba2;
                break;
            case 3:
                liczba1 = randomizer.nextInt(8) + 2;
                liczba2 = randomizer.nextInt(8) + 2;
                dzialanie = liczba1 + " * " + liczba2;
                poprawnyWynik = liczba1 * liczba2;
                break;
            case 4:
                liczba2 = randomizer.nextInt(5) + 2;
                liczba1 = liczba2 * (randomizer.nextInt(4) + 2);
                dzialanie = liczba1 + " / " + liczba2;
                poprawnyWynik = liczba1 / liczba2;
                break;
            case 5:
            default:
                liczba1 = randomizer.nextInt(15) + 10;
                liczba2 = randomizer.nextInt(5) + 5;
                if (randomizer.nextBoolean()) {
                    dzialanie = liczba1 + " - " + liczba2;
                    poprawnyWynik = liczba1 - liczba2;
                } else {
                    dzialanie = liczba1 + " * " + liczba2;
                    poprawnyWynik = liczba1 * liczba2;
                }
                break;
        }

        System.out.println("Rozwiąż przykład: " + dzialanie + " ?");
        System.out.print("\n Twój wynik: ");

        int wynikUcznia;
        try {
            wynikUcznia = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            System.out.println("Błąd wprowadzania. Uznano odpowiedź za niepoprawną.");
            wynikUcznia = Integer.MIN_VALUE;
        }

        boolean czyPoprawnie;
        if(efektywnyModM!=0 && poprawnyWynik!=wynikUcznia){
            System.out.println("Odpowiedź nieprawidłowa! Poprawny wynik to: " + poprawnyWynik +
                    ", ale zezwala " + efektywnyModM + " błąd w wyniku." + " Więc odpowiedź jest liczona :)");
            this.aktualnyModM--;
            czyPoprawnie = true;

        }
        else if(poprawnyWynik==wynikUcznia){
            System.out.println("Poprawna odpowiedź!");
            czyPoprawnie = true;
        }
        else{
            System.out.println("Odpowiedź nieprawidłowa! Poprawny wynik to: " + poprawnyWynik);
            czyPoprawnie = false;
        }
        return czyPoprawnie;

    }

    @Override
    public void rozpocznijLekcje(Szkola gra) {
        this.aktualnyModM = Math.max(0, gra.getModyfikatorTrudnosci());

        if (this.aktualnyModM > 0) {
            System.out.println("UWAGA! Twoja charakterystyka zezwala " + this.aktualnyModM + " błąd w wyniku.");
        }
        else{
            System.out.println("UWAGA! Twoja charakterystyka nie pozwala na uproszczenia :(");
        }
        prowadzLekcje(gra);
    }

}