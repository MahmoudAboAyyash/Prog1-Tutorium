package zoo;

import java.util.Scanner;

public class ZooSpiel {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        zoo.hinzufuegen(new Hund("Balu", 4, "Rolle"));
        zoo.hinzufuegen(new Papagei("Pico", 7, "Hallo"));
        zoo.hinzufuegen(new Robbe("Luna", 3, "Ball"));

        Scanner scanner = new Scanner(System.in);
        int rest = 10;
        while (rest > 0) {
            System.out.println("\nZOO | Noch " + rest + " Trainings");
            System.out.println("1 Anzeigen | 2 Suchen | 3 Trainieren | 4 Rangliste | 0 Ende");
            if (!scanner.hasNextLine()) {
                return;
            }
            switch (scanner.nextLine().trim()) {
                case "1":
                    zoo.alleAnzeigen();
                    break;
                case "2":
                    System.out.print("Name: ");
                    if (!scanner.hasNextLine()) {
                        return;
                    }
                    Tier tier = zoo.suchen(scanner.nextLine().trim());
                    if (tier == null) {
                        System.out.println("Tier nicht gefunden.");
                    } else {
                        tier.infoAusgeben();
                    }
                    break;
                case "3":
                    zoo.zufallsTraining(1);
                    rest--;
                    break;
                case "4":
                    zoo.sortieren();
                    zoo.alleAnzeigen();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Ungültige Auswahl.");
            }
        }
        System.out.println("Spielende nach 10 Trainings. Rangliste:");
        zoo.sortieren();
        zoo.alleAnzeigen();
    }
}
