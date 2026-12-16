package zoo;

import java.util.Random;

public class Zoo {
    private final Tier[] tiere = new Tier[5];
    private final Random random = new Random();
    private int anzahl = 0;

    public boolean hinzufuegen(Tier tier) {
        if (tier == null || anzahl >= tiere.length) {
            return false;
        }
        tiere[anzahl] = tier;
        anzahl++;
        return true;
    }

    public void alleAnzeigen() {
        if (anzahl == 0) {
            System.out.println("Der Zoo ist leer.");
        }
        for (int i = 0; i < anzahl; i++) {
            tiere[i].infoAusgeben();
        }
    }

    public Tier suchen(String name) {
        for (int i = 0; i < anzahl; i++) {
            if (tiere[i].getName().equalsIgnoreCase(name)) {
                return tiere[i];
            }
        }
        return null;
    }

    public void zufallsTraining(int runden) {
        if (anzahl == 0) {
            System.out.println("Keine Tiere zum Trainieren.");
            return;
        }
        for (int i = 0; i < runden; i++) {
            int index = random.nextInt(anzahl);
            tiere[index].trainieren();
        }
    }

    // Bubble Sort: Kleinere Punktzahlen wandern pro Durchlauf nach rechts.
    public void sortieren() {
        for (int ende = anzahl - 1; ende > 0; ende--) {
            for (int i = 0; i < ende; i++) {
                if (tiere[i].getPunkte() < tiere[i + 1].getPunkte()) {
                    Tier temp = tiere[i];
                    tiere[i] = tiere[i + 1];
                    tiere[i + 1] = temp;
                }
            }
        }
    }
}
