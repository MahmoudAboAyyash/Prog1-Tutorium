package musik;

import java.util.Random;

public class Bibliothek {
    private static final int MAX = 5;
    private final Medium[] eintraege = new Medium[MAX];
    private int anzahl = 0;
    private final Random random = new Random();

    public boolean hinzufuegen(Medium m) {
        if (m == null) {
            return false;
        }
        if (anzahl >= MAX) {
            System.out.println("Bibliothek ist voll! Kein Platz für " + m.getName());
            return false;
        }
        // anzahl ist zugleich der Index des nächsten freien Platzes.
        eintraege[anzahl] = m;
        anzahl++;
        return true;
    }

    public void alleAnzeigen() {
        if (anzahl == 0) {
            System.out.println("Die Bibliothek ist leer.");
            return;
        }
        for (int i = 0; i < anzahl; i++) {
            System.out.print((i + 1) + ". ");
            eintraege[i].infoAusgeben();
        }
    }

    public Medium suchen(String name) {
        for (int i = 0; i < anzahl; i++) {
            if (eintraege[i].getName().equalsIgnoreCase(name)) {
                return eintraege[i];
            }
        }
        return null;
    }

    public void shuffle(int durchgaenge) {
        if (anzahl == 0) {
            System.out.println("Nichts zum Abspielen vorhanden.");
            return;
        }
        for (int i = 0; i < durchgaenge; i++) {
            // Die obere Grenze ist ausgeschlossen. Wiederholungen sind möglich.
            int zufall = random.nextInt(anzahl);
            eintraege[zufall].abspielen();
        }
    }
}
