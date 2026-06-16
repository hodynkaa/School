package Persons;
import GUI.Szkola;
import java.util.HashMap;
import java.util.Map;


public class JezykPolski extends Lekcja {
    private static final Map<String, String> SLOWNIK_BLEDOW = new HashMap<>();

    private int aktualnyModP;

    static {
        SLOWNIK_BLEDOW.put("drzewo", "drzewo");
        SLOWNIK_BLEDOW.put("przyjacial", "przyjaciel");
        SLOWNIK_BLEDOW.put("niespodziawanka", "niespodzianka");
        SLOWNIK_BLEDOW.put("infarmitika", "informatyka");
        SLOWNIK_BLEDOW.put("pszepraszam", "przepraszam");
        SLOWNIK_BLEDOW.put("wżystko", "wszystko");
        SLOWNIK_BLEDOW.put("warszawa", "Warszawa");
        SLOWNIK_BLEDOW.put("gura", "góra");
        SLOWNIK_BLEDOW.put("olija", "oliya");
        SLOWNIK_BLEDOW.put("sklep", "sklep");
    }

    private final String[] kluczeSlownika;

    public JezykPolski() {
        super("Język Polski", 15);

        this.kluczeSlownika = SLOWNIK_BLEDOW.keySet().toArray(new String[0]);
    }
    public static JezykPolski createJezykPolski() { return new JezykPolski(); }

    @Override
    protected boolean zaliczZadanie(int numerZadania, int modyfikator) {
        System.out.println("\n--- Zadanie Polski: " + nazwyZadan[numerZadania - 1] + " (Korekta Błędów) ---");

        int efektywnyModP = this.aktualnyModP;

        String bledneSlowo = kluczeSlownika[randomizer.nextInt(kluczeSlownika.length)];
        String slowoPoprawne = SLOWNIK_BLEDOW.get(bledneSlowo);

        System.out.println("Popraw słowo: " + bledneSlowo + " (Zadanie  " + numerZadania + ")\n");
        System.out.print("Wpisz poprawną formę: ");

        String slowoUcznia = scanner.nextLine().trim().toLowerCase();

        boolean porownanie = slowoPoprawne.equals(slowoUcznia);
        boolean czyPoprawnie;

        if (!porownanie && efektywnyModP!=0) {
            System.out.println("Odpowiedź nieprawidłowa! Poprawny wynik to: " + slowoPoprawne +
                    ", ale zezwala " + efektywnyModP + " błąd w wyniku." + " Więc odpowiedź jest liczona :)");
            this.aktualnyModP--;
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
        this.aktualnyModP = Math.max(0, gra.getModyfikatorTrudnosci());

        if (this.aktualnyModP > 0) {
            System.out.println("UWAGA! Twoja charakterystyka zezwala " + this.aktualnyModP + " błąd w wyniku.");
        }
        else{
            System.out.println("UWAGA! Twoja charakterystyka nie pozwala na uproszczenia :(");
        }
        prowadzLekcje(gra);
    }
}
