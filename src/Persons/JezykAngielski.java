package Persons;


import GUI.Szkola;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class JezykAngielski extends Lekcja {

    private int aktualnyModA;

    private static final Map<String, String> SLOWNIK_TLUMACZEN = new HashMap<>();

    static {
        SLOWNIK_TLUMACZEN.put("kot", "cat");
        SLOWNIK_TLUMACZEN.put("pies", "dog");
        SLOWNIK_TLUMACZEN.put("dom", "house");
        SLOWNIK_TLUMACZEN.put("książka", "book");
        SLOWNIK_TLUMACZEN.put("woda", "water");
        SLOWNIK_TLUMACZEN.put("jabłko", "apple");
        SLOWNIK_TLUMACZEN.put("stół", "table");
        SLOWNIK_TLUMACZEN.put("szkoła", "school");
        SLOWNIK_TLUMACZEN.put("jeden", "one");
        SLOWNIK_TLUMACZEN.put("czerwony", "red");
        SLOWNIK_TLUMACZEN.put("żółty", "yellow");
    }

    private List<String> dostepneKlucze;

    public JezykAngielski() {
        super("Język Angielski", 25);
        this.dostepneKlucze = new ArrayList<>(SLOWNIK_TLUMACZEN.keySet());
    }
    public static JezykAngielski createJezykAngielski() { return new JezykAngielski(); }

    private void resetKluczyJesliPusto() {
        if (dostepneKlucze.isEmpty()) {
            System.out.println("--- Pula słów do tłumaczenia wyczerpana, resetuję. ---");
            dostepneKlucze.addAll(SLOWNIK_TLUMACZEN.keySet());
        }
    }

    @Override
    protected boolean zaliczZadanie(int numerZadania, int modyfikator) {
        System.out.println("\n--- Zadanie Angielski: " + nazwyZadan[numerZadania - 1] + " (Tłumaczenie PL -> EN) ---");

        int efektywnyModA = this.aktualnyModA;

        int index = randomizer.nextInt(dostepneKlucze.size());
        String polskieSlowo = dostepneKlucze.remove(index);
        String slowoPoprawne = SLOWNIK_TLUMACZEN.get(polskieSlowo);

        System.out.println("Przetłumacz na angielski: " + polskieSlowo + " (Zadanie " + numerZadania +")\n");
        System.out.print("Twoja odpowiedź: ");

        String slowoUcznia = scanner.nextLine().trim().toLowerCase();

        boolean porownanie = slowoPoprawne.equals(slowoUcznia);
        boolean czyPoprawnie;

        if (!porownanie && efektywnyModA!=0) {
            System.out.println("Odpowiedź nieprawidłowa! Poprawny wynik to: " + slowoPoprawne +
                    ", ale zezwala " + efektywnyModA + " błąd w wyniku." + " Więc odpowiedź jest liczona :)");
            this.aktualnyModA--;
            czyPoprawnie = true;
        }
        else if(porownanie){
            System.out.println("Poprawna odpowiedź!");
            czyPoprawnie = true;
        }
        else{
            System.out.println("Odpowiedź nieprawidłowa! Poprawny wynik to: " + slowoPoprawne);
            czyPoprawnie = false;
        }
        return czyPoprawnie;

    }

    @Override
    public void rozpocznijLekcje(Szkola gra) {
        this.aktualnyModA = Math.max(0, gra.getModyfikatorTrudnosci());

        if (this.aktualnyModA > 0) {
            System.out.println("UWAGA! Twoja charakterystyka zezwala " + this.aktualnyModA + " błąd w wyniku.");
        }
        else{
            System.out.println("UWAGA! Twoja charakterystyka nie pozwala na uproszczenia :(");
        }
        prowadzLekcje(gra);
    }
}
