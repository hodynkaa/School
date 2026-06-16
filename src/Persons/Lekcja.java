package Persons;

import GUI.Szkola;
import java.util.Random;
import java.util.Scanner;

public abstract class Lekcja {

    protected static Random randomizer = new Random();
    protected static String[] nazwyZadan = {"Proste", "Średnie", "Trudne", "Bardzo Trudne", "Krytyczne"};
    protected static Scanner scanner = new Scanner(System.in);

    private final String nazwaLekcji;
    private final int maxZadan = 5;

    private int zadaniaUkonczone;
    protected int ocena;
    protected double bonus = 0.0;


    protected boolean czySkonczone = false;

    public Lekcja(String nazwaPrzedmiotu, int trudnoscBazowa) {
        this.nazwaLekcji = nazwaPrzedmiotu;

    }


    public String getNazwa() {
        return nazwaLekcji;
    }
    public int getZadaniaUkonczone() {
        return zadaniaUkonczone;
    }
    public int getMaxZadan() {
        return maxZadan;
    }
    public int getOcena() {
        return ocena;
    }
    public double getBonus() {
        return bonus;
    }
    public boolean czyDostepna() {
        return !czySkonczone;
    }


    public abstract void rozpocznijLekcje(Szkola gra);

    protected abstract boolean zaliczZadanie(int numerZadania, int modyfikator);

    protected void ustawOcene() {
        this.ocena = Math.min(zadaniaUkonczone, maxZadan);
        System.out.println("Ocena końcowa: " + this.ocena + "/" + maxZadan);
    }

    protected void dodajUkonczoneZadania(int liczba) {
        this.zadaniaUkonczone = Math.min(zadaniaUkonczone + liczba, maxZadan);
    }

    public void przerwijLekcje() {
        this.czySkonczone = false;
        ustawOcene();
        System.out.println(nazwaLekcji + " przerwana. Wracasz do Lobby.");
    }

    public void zakonczLekcje() {
        this.czySkonczone = true;
        ustawOcene();
    }

    protected void prowadzLekcje(Szkola gra) {
        System.out.println("\n--- Kontynuacja/Rozpoczęcie lekcji: " + getNazwa() + " ---");

        int modyfikator = gra.getModyfikatorTrudnosci();

        for (int i = getZadaniaUkonczone(); i < getMaxZadan(); i++) {

            boolean sukces = zaliczZadanie(i + 1, modyfikator);

            if (sukces) {
                dodajUkonczoneZadania(1);
                System.out.println("Zadanie zaliczone! Postęp: " + getZadaniaUkonczone() + "/" + getMaxZadan());
            } else {
                System.out.println("Postęp nie zaliczony, ale możesz kontynuować rozwiązywanie.");
            }

            if (i < getMaxZadan() - 1) {
                ustawOcene();
                System.out.print("Chcesz kontynuować do kolejnego zadania? (T/N): ");
                String wybor = scanner.nextLine().trim().toUpperCase();

                if (!wybor.equals("T")) {
                    przerwijLekcje();
                    return;
                }
            }
        }
        zakonczLekcje();
    }

    @Override
    public String toString() {
        return nazwaLekcji + " [Postęp: " + getZadaniaUkonczone() + "/" + getMaxZadan() +
                ", Ocena: " + getOcena() + "]";
    }
}