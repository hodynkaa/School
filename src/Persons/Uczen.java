package Persons;

import java.util.Scanner;

public class Uczen {

    private String imieUcznia;

    public Uczen(Scanner skaner) {
        wprowadzImie(skaner);
    }

    private void wprowadzImie(Scanner skaner) {
        System.out.println("--- ROZPOCZĘCIE WYZWANIA ---");
        System.out.print("Witaj, wprowadź imię ucznia: ");

        this.imieUcznia = skaner.nextLine().trim();

        if (this.imieUcznia.isEmpty()) {
            this.imieUcznia = "Ktoto :/";
        }
        System.out.printf("Witamy w Szkole, " + this.imieUcznia + "\n");
    }

    public String getImieUcznia() {
        return imieUcznia;
    }
}