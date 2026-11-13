# Code Tycoon

Ein Tycoon-Spiel mit Pixelgrafik, in dem du Java lernst. Du gründest eine Software-Firma in
einer Garage, löst Kundenaufträge mit echtem Java-Code und baust die Firma mit dem verdienten
Geld bis zum Pixel Tower aus.

![Code Tycoon: Büro, Lektion, Editor und Konsole](docs/screenshot.png)

## Starten

Du brauchst ein **JDK ab Version 17** (nicht nur eine JRE), zum Beispiel von
[adoptium.net](https://adoptium.net). Weitere Abhängigkeiten gibt es nicht.

| System        | Befehl im Ordner `java-tycoon`      |
| ------------- | ----------------------------------- |
| Windows       | Doppelklick auf `run.bat`           |
| macOS / Linux | `./run.sh`                          |

Die Skripte übersetzen das Spiel und starten es. Von Hand geht es so:

```
javac -encoding UTF-8 -d out src/tycoon/*.java
java -cp out tycoon.Main
```

## So spielst du

- **Links** siehst du dein Büro, darunter die Aufträge und den Ausbau der Firma.
- **In der Mitte** stehen die Lektion zum Auftrag und die Aufgabe.
- **Rechts** ist die IDE: oben der Editor, unten die Konsole mit Ausgabe und Eingabefeld.

| Knopf     | Taste              | Wirkung                                                              |
| --------- | ------------------ | -------------------------------------------------------------------- |
| AUSFÜHREN | F5 oder Strg+Enter | Übersetzt und startet dein Programm. Eingaben tippst du unten ein.   |
| STOPP     |                    | Beendet ein laufendes Programm, etwa bei einer Endlosschleife.       |
| ABGEBEN   | F6                 | Prüft deine Lösung mit mehreren Tests und zahlt den Lohn aus.        |
| TIPP      |                    | Zeigt den nächsten Tipp, kostenlos.                                  |
| LÖSUNG    |                    | Zeigt die Musterlösung. Der Lohn für den Auftrag halbiert sich.      |
| RESET     |                    | Setzt den Code auf die Vorlage zurück.                               |

Dein Code läuft mit dem echten Java-Compiler. Fehlermeldungen erscheinen auf Deutsch, die
betroffenen Zeilen werden rot markiert und häufige Fehler bekommen einen erklärenden Tipp.

Mit dem Lohn kaufst du Ausstattung, die laufend Geld einbringt. Hast du alle Aufträge eines
Kapitels gelöst, kannst du umziehen und das nächste Kapitel freischalten.

## Lehrplan

| Kapitel | Firmenstufe | Inhalt                                                                  |
| ------- | ----------- | ----------------------------------------------------------------------- |
| 1       | Garage      | Programmaufbau, `println`, Variablen, `int`, `String`, `double`, Rechnen |
| 2       | Kellerbüro  | `Scanner`, `if` / `else`, `else if`, `boolean`, `&&` und `\|\|`          |
| 3       | Loft        | `for`, `while`, Summen bilden, der Rest-Operator `%`                    |
| 4       | Büroetage   | Arrays, Maximum suchen, eigene Methoden, Texte untersuchen              |
| 5       | Pixel Tower | Klassen, Konstruktoren, Objektmethoden, `ArrayList`, Abschlussprojekt   |

Insgesamt sind es 22 Aufträge.

## Spielstand

Spielstand und dein Code liegen im Ordner `.code-tycoon` in deinem Benutzerverzeichnis.
Löschst du den Ordner, beginnt das Spiel von vorn.

## Für Entwickler

`java -cp out tycoon.SelfTest` prüft ohne Oberfläche, dass jede Musterlösung ihre Tests besteht
und keine Vorlage unverändert durchkommt. Neue Aufträge trägst du in
`src/tycoon/Quests.java` ein.
