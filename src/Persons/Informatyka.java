package Persons;

import GUI.Szkola;


public class Informatyka extends Lekcja {

    public Informatyka() {
        super("BONUS", 1);
    }
    public static Informatyka createInformatyka() {
        return new Informatyka();
    }

    @Override
    protected boolean zaliczZadanie(int numerZadania, int modyfikator) {

        System.out.println("\n--- BONUS ---");
        System.out.println("Zadanie: Napisz kod, który wyświetli 'Hello World' w języku Python.");
        System.out.print("Twój kod: ");

        String kodUcznia= scanner.nextLine().trim();

        String poprawnyKod = "print(\"Hello World\")".toLowerCase().replaceAll("\\s", "");
        String inputKod = kodUcznia.toLowerCase().replaceAll("\\s", "");

        boolean sukces = inputKod.contains(poprawnyKod);

        if (sukces) {
            System.out.println("Kompilacja udana! Kod działa poprawnie.");
        } else {
            System.out.println("Błąd składni! Spróbuj ponownie innym razem (projekt nie zmienia Twojej średniej).");
        }

        return sukces;
    }

    @Override
    public void rozpocznijLekcje(Szkola gra) {
        prowadzProjekt(gra);
    }

    protected void prowadzProjekt(Szkola gra) {

        if (getZadaniaUkonczone() >= 1) {
            System.out.println("Projekt został już zaliczony/niezaliczony.");
            return;
        }

        boolean sukces = zaliczZadanie(1, gra.getModyfikatorTrudnosci());

        if (sukces) {
            dodajUkonczoneZadania(1);
            this.bonus = 0.5;
            zakonczLekcje();
            System.out.println("GRATULACJE! Bonus 0.5 do średniej został odblokowany!");
        } else {
            this.bonus = 0.0;
            zakonczLekcje();
        }
    }
}