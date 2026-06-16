package Persons;

public interface Charakter {

    enum WartoscCharakteru implements Charakter {
        GENIALNY("Genialny", 2),
        WESOLY("Wesoły", 0),
        ROZPRASZAJACY("Rozpraszający", -1),
        GLUPI("Głupi", -2),
        CIEKAWY("Ciekawy", 1),
        LENIWY("Leniwy", -1),
        NERWOWY("Nerwowy", -1);

        private final String nazwa;
        private final int modyfikator;

        WartoscCharakteru(String nazwa, int modyfikator) {
            this.nazwa = nazwa;
            this.modyfikator = modyfikator;
        }

        public String getNazwa() {
            return nazwa;
        }
        public int getModyfikator() {
            return modyfikator;
        }


        public static WartoscCharakteru wylosujCharakter() {
            WartoscCharakteru[] wartosci = WartoscCharakteru.values();
            return wartosci[new java.util.Random().nextInt(wartosci.length)];
        }
    }
}