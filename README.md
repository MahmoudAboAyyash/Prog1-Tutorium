# Programmieren 1 · Tutorium

HTW Berlin · Wirtschaftsinformatik · Wintersemester 2026/27

**[Übungsblatt 1 öffnen](Aufgaben/Uebungsblatt-1.pdf)** · [Notizen für die Partnerarbeit](Aufgaben/Notizen.md) · [Eigenen Fork erstellen](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/fork)

## Blatt 1 · Musik-Streaming

Ihr baut eine Musikbibliothek für fünf Lieder und Podcast-Folgen. Am Ende könnt ihr die Einträge anzeigen, zufällig abspielen und die Aufrufe zählen. **Beginnt mit der Situation auf Seite 1 des PDFs.** Vergleicht eure Ideen zu zweit, bevor ihr die vorbereiteten Klassen öffnet.

## In fünf Schritten zum ersten Start

1. **Fork erstellen.** Meldet euch bei GitHub an, klickt oben rechts auf **Fork**, wählt euer eigenes Konto und bestätigt mit **Create fork**. Der Fork ist öffentlich. Veröffentlicht darin keine Matrikelnummern, Zugangsdaten oder persönlichen Unterlagen.
2. **Kopie klonen.** Öffnet in eurem Fork **Code → HTTPS** und kopiert die URL. Wählt in VS Code mit `Strg+Umschalt+P` den Befehl **Git: Clone**, fügt die URL ein und öffnet anschließend den geklonten Ordner. Dafür braucht ihr [Git](https://git-scm.com/downloads).
3. **Java einrichten.** Verwendet ein [JDK ab Version 17](https://adoptium.net/temurin/releases/) und das [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack). Prüft im Terminal mit `javac -version`, ob der Compiler verfügbar ist.
4. **Projekt starten.** Öffnet den gesamten Ordner mit README und src. Öffnet [Main.java](src/musik/Main.java), wartet auf die Java-Erweiterung und drückt **F5**. Wählt gegebenenfalls **Blatt 1 – Musik starten**.
5. **Ausgabe prüfen.** Im integrierten Terminal erscheinen zunächst genau zwei Zeilen. Das Programm endet danach. Das interaktive Menü entwickelt ihr in A5.

```text
Willkommen im Prog1-Tutorium!
Blatt 1: Musik-Streaming
```

<details>
<summary>Start über das Terminal oder IntelliJ IDEA</summary>

Öffnet ein Terminal im Projektordner. Führt die Befehle nacheinander aus. Der zweite Befehl setzt eine erfolgreiche Kompilierung voraus.

```sh
javac -encoding UTF-8 -d out -sourcepath src src/musik/Main.java src/musik/Medium.java src/musik/Lied.java src/musik/PodcastFolge.java src/musik/Bibliothek.java
java -cp out musik.Main
```

In IntelliJ IDEA öffnet ihr den Projektordner und wählt ein JDK als Project SDK. Markiert bei Bedarf `src` über **Mark Directory as → Sources Root**. Startet die main-Methode über das grüne Dreieck.

</details>

## Aufgaben und Selbstkontrolle

Sucht mit `Strg+Umschalt+F` nach `TODO A2`, um alle Schritte zu Aufgabe 2 zu finden. Testet jede Etappe in Main, bevor ihr weitergeht. Die Zeitangaben sind ein Vorschlag für 90 Minuten einschließlich 10 Minuten Einrichtung und 5 Minuten zum Speichern.

| Fertig | Aufgabe | Wo ihr arbeitet | Woran ihr den Erfolg erkennt |
|---|---|---|---|
| ☐ | A1 · 10 min | [Analyse](Aufgaben/Notizen.md) | Ihr könnt begründen, welche Eigenschaften beide Medienarten teilen. |
| ☐ | A2 · 15 min | [Medium](src/musik/Medium.java) und [Main](src/musik/Main.java) | Spielt nur das erste von zwei Medien zweimal ab. Die Zähler zeigen 2 und 0. |
| ☐ | A3 · 15 min | [Lied](src/musik/Lied.java) und [PodcastFolge](src/musik/PodcastFolge.java) | Beide lassen sich abspielen. Nur das Lied kann einen Like erhalten. |
| ☐ | A4 · 20 min | [Bibliothek](src/musik/Bibliothek.java) | Ein sechster Eintrag überschreibt keinen der fünf vorhandenen. Die Suche findet einen bekannten Titel. |
| ☐ | A5 · 15 min | [Bibliothek](src/musik/Bibliothek.java) und [Main](src/musik/Main.java) | Nach drei Shuffle-Wiedergaben ist die Summe der Zähler um genau drei gestiegen. |
| ☐ | A6 · Transfer | [PDF ab Seite 3](Aufgaben/Uebungsblatt-1.pdf) und [Notizen](Aufgaben/Notizen.md) | Ihr könnt euer eigenes Szenario vorführen und den Code eures Gegenübers erklären. |

Für A6 legt ihr unter `src` ein neues Paket mit einem eigenen Namen an. So bleibt euer Musikprogramm lauffähig.

<details>
<summary>Hinweis zu A2 · Warum ändern sich beide Zähler?</summary>

Prüft, ob ihr tatsächlich zwei Objekte erzeugt habt. Überlegt, welche Daten jede Instanz für sich besitzen muss.

</details>

<details>
<summary>Hinweis zu A3 · Warum meldet der Konstruktor einen Fehler?</summary>

Welche Parameter erwartet der Konstruktor der Oberklasse? Vergleicht sie mit den Werten, die ihr beim Erstellen eines Lieds oder einer Folge kennt.

</details>

<details>
<summary>Hinweis zu A4 und A5 · Warum stürzt das Programm bei zwei Einträgen ab?</summary>

Zeichnet fünf Plätze und belegt nur zwei. Welche Indizes dürft ihr auswählen? Prüft auch, was passiert, wenn alle Plätze frei sind.

</details>

<details>
<summary>Beispiel für A5 · So könnte euer Menü aussehen</summary>

```text
1 Anzeigen | 2 Shuffle | 0 Ende
2
Wie viele Wiedergaben?
3
Hello wird abgespielt.
Java wird abgespielt.
Hello wird abgespielt.
1 Anzeigen | 2 Shuffle | 0 Ende
0
```

Die Reihenfolge ist zufällig. Probiert auch eine ungültige Auswahl und eine leere Bibliothek aus.

</details>

## Änderungen im eigenen Fork speichern

Öffnet **Source Control** in VS Code. Prüft die geänderten Dateien und markiert die gewünschten mit **+**. Gebt eine kurze Nachricht wie „A2 – Wiedergabezähler ergänzen“ ein. Klickt auf **Commit** und anschließend auf **Push** oder **Sync Changes**. Prüft auf GitHub im eigenen Fork, ob der Commit sichtbar ist. Zum Speichern eurer Arbeit braucht ihr keinen Pull Request.

Für spätere Blätter könnt ihr im eigenen Fork **Sync fork → Update branch** wählen und die Änderungen anschließend in VS Code mit **Git: Pull** holen. Speichert eure eigenen Änderungen vorher in einem Commit.

## Wenn der Start hakt

- **cannot find symbol** bei mehreren Klassen oder **java Main** im Ausgabefenster? Code Runner startet möglicherweise nur eine einzelne Datei. Verwendet **F5** im Projektordner oder die Terminalbefehle oben. Lasst `package musik;` stehen.
- **Keine Eingabe möglich?** In A5 erwartet der Scanner Eingaben im Tab **Terminal**. Das unveränderte Starterprogramm endet sofort nach der Begrüßung.
- **javac nicht gefunden?** Prüft die JDK-Installation und öffnet VS Code nach der Installation neu.
