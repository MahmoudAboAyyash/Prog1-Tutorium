# Programmieren 1 · Tutorium

HTW Berlin · Wirtschaftsinformatik · Wintersemester 2026/27

## 📚 Übungsblätter und Musterlösungen

| Übungsblatt | Aufgaben | Starterprojekt | Musterlösung |
|---|:---:|:---:|:---:|
| **Blatt 1** · Musik-Streaming | [📄 PDF öffnen](Aufgaben/Uebungsblatt-1.pdf) | [Eigenen Fork erstellen](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/fork) | [✅ Ansehen](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/tree/loesungen-blatt-1#readme) · [ZIP herunterladen](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/archive/refs/heads/loesungen-blatt-1.zip) |
| **Blatt 2** · Demnächst | 🔒 | 🔒 | 🔒 |
| **Blatt 3** · Demnächst | 🔒 | 🔒 | 🔒 |

**Zum ersten Mal hier?** Öffnet zuerst das PDF und besprecht Seite 1 zu zweit. Haltet eure Ideen in den [Notizen zur Partnerarbeit](Aufgaben/Notizen.md) fest. Versucht anschließend die Aufgaben selbst und nutzt die Musterlösung zum Vergleichen.

## Blatt 1 · Musik-Streaming

Ihr baut eine Musikbibliothek für fünf Lieder und Podcast-Folgen. Am Ende könnt ihr die Einträge anzeigen, zufällig abspielen und die Aufrufe zählen.

## In fünf Schritten zum ersten Start

1. **Eigene Kopie erstellen (Fork).** Meldet euch bei GitHub an und klickt auf [Eigenen Fork erstellen](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/fork). Wählt unter **Owner** euer Konto. Setzt das Häkchen bei **Copy the main branch only** und klickt auf **Create fork**. So bekommt ihr nur den Zweig `main` mit dem Aufgabenblatt und den vorbereiteten Klassen. Euer Fork ist öffentlich. Ladet keine Matrikelnummern, Zugangsdaten oder persönlichen Unterlagen hoch.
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

## Eigene Lösung vergleichen

Speichert zuerst eure Arbeit. Öffnet dann die [Musterlösung mit Erklärungen](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/tree/loesungen-blatt-1#readme) in einem neuen Tab. Sie liegt im Originalprojekt im Zweig `loesungen-blatt-1`. Ihr könnt sie direkt im Browser lesen, auch wenn euer Fork nur `main` enthält.

- **A1 bis A5** · Vergleicht im [Musikprogramm](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/tree/loesungen-blatt-1/src/musik), wo der Wiedergabezähler gespeichert wird und wie Shuffle leere Plätze vermeidet.
- **A6** · Das [Zoo-Spiel](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/tree/loesungen-blatt-1/src/zoo) zeigt ein mögliches eigenes Szenario. Welche Klassen übernehmen bei euch ähnliche Aufgaben?

Zum Ausprobieren könnt ihr die [Musterlösung als ZIP herunterladen](https://github.com/MahmoudAboAyyash/Prog1-Tutorium/archive/refs/heads/loesungen-blatt-1.zip). Entpackt sie in einen **separaten Ordner** und öffnet ihn in einem neuen VS-Code-Fenster. So bleiben eure eigenen Dateien erhalten.

## Wenn der Start hakt

- **Häkchen beim Fork vergessen?** Wählt in eurem Fork oben links im Branch-Menü `main`. Dort findet ihr das Starterprojekt. Ihr könnt euren Fork behalten.
- **cannot find symbol** bei mehreren Klassen oder **java Main** im Ausgabefenster? Code Runner startet möglicherweise nur eine einzelne Datei. Verwendet **F5** im Projektordner oder die Terminalbefehle oben. Lasst `package musik;` stehen.
- **Keine Eingabe möglich?** In A5 erwartet der Scanner Eingaben im Tab **Terminal**. Das unveränderte Starterprogramm endet sofort nach der Begrüßung.
- **javac nicht gefunden?** Prüft die JDK-Installation und öffnet VS Code nach der Installation neu.
