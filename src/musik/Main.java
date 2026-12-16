package musik;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bibliothek bib = new Bibliothek();
        bib.hinzufuegen(new Lied("Believer", 204, "Imagine Dragons"));
        bib.hinzufuegen(new Lied("Hello", 295, "Adele"));
        bib.hinzufuegen(new Lied("Starboy", 230, "The Weeknd"));
        bib.hinzufuegen(new PodcastFolge("Java", 1200, 1, "Grundlagen"));
        bib.hinzufuegen(new PodcastFolge("OOP", 1500, 2, "Vererbung"));

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nMUSIK | 1 Anzeigen | 2 Shuffle | 3 Suchen | 4 Liken | 0 Ende");
            if (!scanner.hasNextLine()) {
                return;
            }
            String wahl = scanner.nextLine().trim();
            switch (wahl) {
                case "1":
                    bib.alleAnzeigen();
                    break;
                case "2":
                    System.out.print("Wie viele Wiedergaben (1 bis 100)? ");
                    if (!scanner.hasNextLine()) {
                        return;
                    }
                    try {
                        int n = Integer.parseInt(scanner.nextLine().trim());
                        if (n >= 1 && n <= 100) {
                            bib.shuffle(n);
                        } else {
                            System.out.println("Bitte 1 bis 100 wählen.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Bitte eine ganze Zahl eingeben.");
                    }
                    break;
                case "3":
                case "4":
                    System.out.print("Titel: ");
                    if (!scanner.hasNextLine()) {
                        return;
                    }
                    Medium treffer = bib.suchen(scanner.nextLine().trim());
                    if (treffer == null) {
                        System.out.println("Titel nicht gefunden.");
                    } else if (wahl.equals("3")) {
                        treffer.infoAusgeben();
                    } else if (treffer instanceof Lied) {
                        Lied lied = (Lied) treffer;
                        lied.liken();
                        lied.infoAusgeben();
                    } else {
                        System.out.println("Nur Lieder können geliked werden.");
                    }
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Ungültige Auswahl.");
            }
        }
    }
}
