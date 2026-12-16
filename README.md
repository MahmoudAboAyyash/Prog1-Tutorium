# Programmieren 1 · Musterlösung zu Blatt 1

[Aufgabenblatt](Aufgaben/Uebungsblatt-1.pdf) · [Starterprojekt](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/tree/main) · [Musikprogramm](src/musik) · [Transferaufgabe](src/zoo)

**In VS Code** den gesamten Projektordner öffnen, das Extension Pack for Java installieren und unter „Ausführen und Debuggen“ Musik, Zoo-Spiel oder Tests auswählen. Mit F5 starten. Eingaben gehören ins Terminal.

Zwei Java-Konsolenprogramme für das Tutorium. Die Wiedergabe wird über Text und Zähler simuliert. Es werden keine Audiodateien benötigt.

## Auf dem PC starten

1. ZIP vollständig entpacken. JDK 17 oder neuer installieren und mit `javac -version` prüfen.
2. Unter Windows `Start.bat` öffnen und Musik, Zoo oder Tests auswählen.
3. Zum Bearbeiten in IntelliJ IDEA den entpackten Projektordner öffnen. Das JDK als Project SDK auswählen und bei Bedarf per Rechtsklick auf `src` unter *Mark Directory as* den Eintrag *Sources Root* wählen. Die gewünschte main-Methode über das grüne Dreieck starten.

| Startklasse | Ausprobieren |
|---|---|
| [musik.Main](src/musik/Main.java) | 2 wählen, 3 eingeben, mit 1 die Aufrufe prüfen. Mit 4 den Titel Hello liken. |
| [zoo.ZooSpiel](src/zoo/ZooSpiel.java) | Mit 3 trainieren und mit 4 die Rangliste prüfen. Nach zehn Trainings endet das Spiel. |
| [tests.EtappenTest](src/tests/EtappenTest.java) | Elf Prüfungen. Bei einem Fehler nennt ein AssertionError die betroffene Etappe. |

Alternativ im Projektordner im Terminal ausführen. Nach dem Kompilieren eine der drei Startklassen auswählen.

```sh
javac -encoding UTF-8 -d out -sourcepath src src/musik/Main.java src/zoo/ZooSpiel.java src/tests/EtappenTest.java
java -cp out musik.Main
java -cp out zoo.ZooSpiel
java -cp out tests.EtappenTest
```

## Schritte 1–5 · Musik-Streaming

### 1 · Analyse

Nomen wie Lied und Podcast-Folge bezeichnen eigenständige Objekte. Name und Länge beschreiben sie. Verben wie abspielen, liken und suchen deuten auf Methoden hin.

| Klasse | Attribute mit Typ | Methoden |
|---|---|---|
| Medium | String name, int laenge (Sekunden), int abspielAnzahl | abspielen(), infoAusgeben(), Getter |
| Lied | String interpret, boolean geliked | liken(), infoAusgeben(), Getter |
| PodcastFolge | int folgenNummer, String kurzbeschreibung | infoAusgeben(), Getter |
| Bibliothek | int MAX, Medium[] eintraege, int anzahl, Random random | hinzufuegen(), alleAnzeigen(), suchen(), shuffle() |
| Main | lokale Variablen für Bibliothek und Eingabe | main() |

```mermaid
classDiagram
    Medium <|-- Lied
    Medium <|-- PodcastFolge
    Bibliothek "1" o-- "0..5" Medium
    Main ..> Bibliothek
```

Diskussionspunkt für das Paar – Braucht der Interpret eine eigene Klasse? Hier genügt ein Name. Für eine Diskografie mit mehreren Alben wäre eine eigene Klasse sinnvoll.

### 2 · Klasse und Objekt

[Medium](src/musik/Medium.java) legt die gemeinsamen Daten und das Verhalten fest. Die zwei Objekte a und b in EtappenTest haben eigene Zähler. Nach a.abspielen() steht nur der erste auf 1. Private Attribute verhindern, dass anderer Code den Zähler beliebig setzt. Getter erlauben das Lesen.

### 3 · Vererbung

[Lied](src/musik/Lied.java) und [PodcastFolge](src/musik/PodcastFolge.java) reichen Name und Länge mit super(name, laenge) an den Konstruktor von Medium weiter. Medium hat keinen parameterlosen Konstruktor. Beide Unterklassen ergänzen bei infoAusgeben() die gemeinsamen Angaben um eigene Details. Nur ein Lied lässt sich liken.

**Typischer Fehler aus dem Tutorium**

Bei der Meldung `required: String, int, int` und `found: String, int` hat der Konstruktor von Medium einen Parameter mehr als der Aufruf in Lied. In dieser Lösung startet der Zähler automatisch bei null. Beide Unterklassen übergeben deshalb genau zwei Werte.

```java
public Medium(String name, int laenge) {
    this.name = name;
    this.laenge = laenge;
    this.abspielAnzahl = 0;
}
```

**Was passiert bei einem Like?** Wählt im Musikmenü zuerst 3 und gebt Hello ein. Wählt dann 4 und gebt wieder Hello ein. Die beiden Ausgaben zeigen, dass sich nur die Markierung ändert.

```text
Lied von Adele | Hello | 295 s | Aufrufe: 0
Lied von Adele [Like] | Hello | 295 s | Aufrufe: 0
```

### 4 · Sammlung

Die [Bibliothek](src/musik/Bibliothek.java) speichert beide Arten in einem Medium-Array. Bei drei Einträgen sind die Indizes 0 bis 2 belegt. Index 3 ist frei. Beim sechsten Versuch liefert hinzufuegen() false und die fünf Einträge bleiben erhalten. Die Suche liefert den ersten passenden Titel unabhängig von Großschreibung oder null. Im Menü sind bereits fünf Beispiele geladen.

### 5 · Zufall und Menü

Die for-Schleife zieht pro Wiedergabe einen Index von 0 bis anzahl − 1. Wiederholungen sind möglich. Eine leere Bibliothek beendet shuffle() vor nextInt(0). Das Menü erlaubt pro Aufruf 1 bis 100 Wiedergaben, damit die Ausgabe überschaubar bleibt. Die while-Schleife läuft bis zur Wahl 0 oder zum Eingabeende. break verlässt hier nur den switch, return beendet main.

## Schritt 6 · Transfer

### A · Szenario

In einem kleinen Zoo üben Hunde und Papageien für eine Vorführung. Jedes Tier hat einen Namen, ein Alter und anfangs null Trainingspunkte. Hunde führen einen bestimmten Trick vor. Papageien sprechen ihr Lieblingswort. Insgesamt gibt es fünf Plätze. Bei jedem Training wird zufällig ein Teilnehmer ausgewählt, der seine Fähigkeit zeigt und einen Punkt erhält. Über ein Menü kann man alle Teilnehmer anzeigen, nach Namen suchen, trainieren, die Rangliste öffnen oder aufhören. Nach zehn Trainings erscheint die Abschlussrangliste.

### B · Beispielanalyse für das zweite Paar

**Nomen** sind Zoo, Hund, Papagei und Tier. *Eigenschaften* sind Name, Alter, Trainingspunkte, Trick und Lieblingswort. Die Verben **anzeigen, suchen, trainieren, vorführen, sprechen und sortieren** geben Hinweise auf das Verhalten.

| Klasse | Attribute | Methoden |
|---|---|---|
| Tier | String name, int alter, int punkte | Getter, trainieren(), infoAusgeben() |
| Hund | String trick | vorfuehren(), trainieren(), infoAusgeben() |
| Papagei | String wort | sprechen(), trainieren(), infoAusgeben() |
| Robbe (F) | String spielzeug | balancieren(), trainieren(), infoAusgeben() |
| Zoo | Tier[] tiere, int anzahl, Random random | hinzufuegen(), alleAnzeigen(), suchen(), zufallsTraining(), sortieren() |
| ZooSpiel | lokal int rest, Scanner scanner, Zoo zoo | main() |

**Rückfragen und Annahmen für die Musterlösung**

- Ist ein Trick eine eigene Klasse? Ein Text reicht, solange es nur um den Namen geht.
- Zählt eine Suche als Training? Nur Menüpunkt 3 verbraucht eine Runde.
- Was gilt bei Gleichstand? Die bisherige Reihenfolge bleibt erhalten.

### C · Entwurf einschließlich Erweiterung

```mermaid
classDiagram
    Tier <|-- Hund
    Tier <|-- Papagei
    Tier <|-- Robbe
    Zoo "1" o-- "0..5" Tier
    ZooSpiel ..> Zoo
    class Tier {
        -String name
        -int alter
        -int punkte
        +trainieren()
        +infoAusgeben()
        +getName() String
        +getAlter() int
        +getPunkte() int
    }
    class Hund {
        -String trick
        +vorfuehren()
        +trainieren()
        +infoAusgeben()
    }
    class Papagei {
        -String wort
        +sprechen()
        +trainieren()
        +infoAusgeben()
    }
    class Robbe {
        -String spielzeug
        +balancieren()
        +trainieren()
        +infoAusgeben()
    }
    class Zoo {
        -Tier[] tiere
        -int anzahl
        -Random random
        +hinzufuegen(Tier tier) boolean
        +alleAnzeigen()
        +suchen(String name) Tier
        +zufallsTraining(int runden)
        +sortieren()
    }
    class ZooSpiel {
        +main(String[] args)
    }
```

- Tier verwaltet die gemeinsamen Daten und erhöht die Punkte.
- Hund führt seinen Trick vor.
- Papagei spricht sein Wort.
- Robbe balanciert ihr Spielzeug.
- Zoo verwaltet das Array und wählt Teilnehmer aus.
- ZooSpiel liest Eingaben und zählt die verbleibenden Trainings.

### D · Etappen und Tests

| Etappe | Prüfschritt | Erwartung |
|---|---|---|
| 1 | Tier erzeugen und ausgeben | Alter stimmt, Punkte sind 0 |
| 2 | Nur Pico trainieren | Pico hat 1, Balu hat 0 |
| 3 | pico suchen und sechstes Tier einfügen | Pico wird gefunden, Einfügen scheitert |
| 4 | Fünf weitere Trainings durchführen | Punktesumme steigt von 1 auf 6 |
| 5 | Im Zoo zuerst x, dann 2 und Luna, dann 0 eingeben | Fehlermeldung, Treffer, Ende |

Die ersten vier Etappen prüft EtappenTest. Für die fünfte Etappe den Menüablauf in ZooSpiel ausprobieren.

### E · Erklärrunde

1. Warum private? Nur Tier selbst schreibt den Punktestand. Dadurch lässt sich die Punktevergabe an trainieren() binden.
2. Was macht super? Der Konstruktor der Oberklasse setzt Name und Alter. Beim Training führt super.trainieren() die gemeinsame Punktevergabe aus.
3. Was passiert bei Platzmangel? Die Prüfung vor dem Arrayzugriff liefert false. Kein bestehender Eintrag wird überschrieben.
4. Wann enden die Schleifen? Die for-Schleife zählt Trainings. Die while-Schleife endet bei null übrigen Trainings, bei Wahl 0 oder am Eingabeende.
5. Warum steht die Punktevergabe in Tier? Für jede Tierart gilt dieselbe Regel. Die jeweilige Vorführung legt jede Unterklasse selbst fest.

### F · Erweiterungen

Die Robbe ist die dritte Tierart. Alle drei Arten überschreiben trainieren() und zeigen vor dem Punktgewinn ihre Fähigkeit. Bubble Sort tauscht benachbarte Tiere, wenn das rechte mehr Punkte hat. Nach zehn Trainings endet die Partie automatisch. Zur Kontrolle müssen die Punkte in der Abschlussrangliste zusammen zehn ergeben und absteigend geordnet sein.
