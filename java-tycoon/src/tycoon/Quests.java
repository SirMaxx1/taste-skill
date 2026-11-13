package tycoon;

import java.util.ArrayList;
import java.util.List;

/** Alle Auftraege des Spiels, sortiert nach Kapiteln (= Firmenstufen). */
final class Quests {
    static final String[] CHAPTERS = {
        "Kapitel 1 · Erste Schritte",
        "Kapitel 2 · Eingabe & Entscheidungen",
        "Kapitel 3 · Schleifen",
        "Kapitel 4 · Arrays & Methoden",
        "Kapitel 5 · Klassen & Objekte"
    };

    static final List<Quest> ALL = new ArrayList<>();

    private static final String EMPTY = """
            public class Main {
                public static void main(String[] args) {
                    // Dein Code kommt hier hin

                }
            }
            """;

    private static final String WITH_SCANNER = """
            import java.util.Scanner;

            public class Main {
                public static void main(String[] args) {
                    Scanner eingabe = new Scanner(System.in);
                    // Dein Code kommt hier hin

                }
            }
            """;

    private static Quest q(String id, int chapter, String title, int reward) {
        Quest quest = new Quest(id, chapter, title, reward);
        ALL.add(quest);
        return quest;
    }

    static Quest byId(String id) {
        return ALL.stream().filter(x -> x.id.equals(id)).findFirst().orElse(null);
    }

    static {
        // ================= Kapitel 1: Garage =================
        q("hallo", 0, "Hallo Welt!", 100)
            .client("Dein erster Tag in der Garage. Bevor Kunden kommen, muss der Rechner beweisen, dass er dir gehorcht.")
            .lesson("""
                # So sieht ein Java-Programm aus
                Jedes Java-Programm steckt in einer **Klasse**. Unsere heißt immer `Main`.
                Darin liegt die Methode `main` – dort startet das Programm. Die geschweiften
                Klammern `{ }` zeigen, was zusammengehört.

                ```
                public class Main {
                    public static void main(String[] args) {
                        System.out.println("Hi!");
                    }
                }
                ```

                # Text ausgeben
                `System.out.println("...")` schreibt einen Text in die Konsole und springt danach
                in die nächste Zeile.

                - Text steht immer in doppelten Anführungszeichen: `"so"`
                - Jede Anweisung endet mit einem Semikolon `;`
                - Java unterscheidet Groß- und Kleinschreibung: `System`, nicht `system`

                # Die IDE
                Rechts oben schreibst du Code. **Ausführen** startet dein Programm, die Ausgabe
                erscheint unten in der Konsole. **Abgeben** prüft deine Lösung und zahlt den Lohn aus.
                """)
            .task("Gib in der Konsole genau diesen Text aus:\n```\nHallo Welt!\n```")
            .starter(EMPTY)
            .solution("""
                public class Main {
                    public static void main(String[] args) {
                        System.out.println("Hallo Welt!");
                    }
                }
                """)
            .hint("Die Anweisung heißt System.out.println(...). In die Klammern kommt der Text in Anführungszeichen.")
            .hint("Vergiss das Semikolon am Ende nicht. Achte auf das große H, das große W und das Ausrufezeichen.")
            .hint("System.out.println(\"Hallo Welt!\");")
            .exact("Hallo Welt!");

        q("schild", 0, "Das Firmenschild", 120)
            .client("Eine Garage ohne Schild ist nur eine Garage. Druck ein Schild für die Tür – in ASCII-Kunst.")
            .lesson("""
                # Mehrere Anweisungen
                Java führt Anweisungen **von oben nach unten** aus, eine nach der anderen.

                ```
                System.out.println("Erste Zeile");
                System.out.println("Zweite Zeile");
                ```

                # println und print
                - `System.out.println(...)` – Ausgabe **mit** Zeilenumbruch danach
                - `System.out.print(...)` – Ausgabe **ohne** Zeilenumbruch

                ```
                System.out.print("Pixel ");
                System.out.println("Soft");
                ```
                ergibt eine einzige Zeile: `Pixel Soft`

                # Kommentare
                Alles hinter `//` ignoriert Java. Kommentare sind Notizen für Menschen.
                """)
            .task("""
                Gib dieses Schild aus – vier Zeilen, Zeichen für Zeichen genau so:
                ```
                **************
                * PIXEL SOFT *
                **************
                Wir coden alles!
                ```
                """)
            .starter(EMPTY)
            .solution("""
                public class Main {
                    public static void main(String[] args) {
                        System.out.println("**************");
                        System.out.println("* PIXEL SOFT *");
                        System.out.println("**************");
                        System.out.println("Wir coden alles!");
                    }
                }
                """)
            .hint("Du brauchst vier println-Anweisungen untereinander.")
            .hint("Die Sternchen-Zeile hat genau 14 Sterne. Die mittlere Zeile beginnt mit Stern + Leerzeichen.")
            .exact("**************\n* PIXEL SOFT *\n**************\nWir coden alles!");

        q("variablen", 0, "Die Firmenakte", 150)
            .client("Das Finanzamt will Daten sehen. Zeit, sich Dinge zu merken – mit Variablen.")
            .lesson("""
                # Variablen
                Eine Variable ist eine beschriftete Schublade für einen Wert. Beim Anlegen
                sagst du Java, **welche Art** Wert hineinpasst (der Datentyp):

                ```
                int alter = 27;            // ganze Zahl
                String name = "Ada";       // Text
                ```

                - `int` speichert ganze Zahlen
                - `String` speichert Text (großes S!)
                - Das `=` bedeutet: „bekommt den Wert"

                # Text und Variablen verbinden
                Mit `+` klebst du Texte und Werte aneinander:

                ```
                int alter = 27;
                System.out.println("Alter: " + alter + " Jahre");
                ```
                Ausgabe: `Alter: 27 Jahre`

                Achte auf die Leerzeichen **innerhalb** der Anführungszeichen – Java fügt keine hinzu.
                """)
            .task("""
                Lege drei Variablen an:
                - `firma` mit dem Text `Pixel Soft`
                - `mitarbeiter` mit der Zahl `1`
                - `startkapital` mit der Zahl `500`

                Gib sie dann **mithilfe der Variablen** so aus:
                ```
                Firma: Pixel Soft
                Mitarbeiter: 1
                Startkapital: 500 Euro
                ```
                """)
            .starter(EMPTY)
            .solution("""
                public class Main {
                    public static void main(String[] args) {
                        String firma = "Pixel Soft";
                        int mitarbeiter = 1;
                        int startkapital = 500;
                        System.out.println("Firma: " + firma);
                        System.out.println("Mitarbeiter: " + mitarbeiter);
                        System.out.println("Startkapital: " + startkapital + " Euro");
                    }
                }
                """)
            .hint("Text-Variable: String firma = \"Pixel Soft\";  Zahl-Variable: int mitarbeiter = 1;")
            .hint("Ausgabe mit Variable: System.out.println(\"Firma: \" + firma);")
            .hint("Letzte Zeile: \"Startkapital: \" + startkapital + \" Euro\" – beachte das Leerzeichen vor Euro.")
            .rule("String\\s+firma\\s*=", "Lege eine String-Variable namens firma an.")
            .rule("int\\s+mitarbeiter\\s*=", "Lege eine int-Variable namens mitarbeiter an.")
            .rule("int\\s+startkapital\\s*=", "Lege eine int-Variable namens startkapital an.")
            .rule("\\+\\s*startkapital", "Benutze die Variable startkapital in der Ausgabe, statt die Zahl direkt in den Text zu schreiben.")
            .exact("Firma: Pixel Soft\nMitarbeiter: 1\nStartkapital: 500 Euro");

        q("rechnen", 0, "Die erste Rechnung", 180)
            .client("Bäckerei Krümel möchte eine Website. 12 Stunden Arbeit zu je 45 Euro – was kostet das?")
            .lesson("""
                # Rechnen
                Java rechnet mit `+`, `-`, `*` (mal) und `/` (geteilt). Das Ergebnis kannst du
                direkt in einer Variable speichern:

                ```
                int preis = 3 * 20;      // 60
                int rest = preis - 15;   // 45
                ```

                # Die Falle: int geteilt durch int
                Teilst du zwei ganze Zahlen, schneidet Java die Nachkommastellen **einfach ab**:

                ```
                System.out.println(7 / 2);     // 3  (nicht 3.5!)
                System.out.println(7 / 2.0);   // 3.5
                ```

                # Kommazahlen: double
                Für Zahlen mit Nachkommastellen gibt es den Datentyp `double`. Java schreibt
                einen **Punkt** statt eines Kommas:

                ```
                double schnitt = 7 / 2.0;
                ```
                Sobald eine der beiden Zahlen eine Kommazahl ist (wie `2.0`), rechnet Java genau.
                """)
            .task("""
                In der Vorlage stehen `stunden` und `stundensatz` schon bereit.
                - Berechne den `umsatz` (Stunden mal Stundensatz) als `int`.
                - Die Arbeit verteilt sich auf 8 Tage. Berechne `proTag` als `double`.

                Ausgabe:
                ```
                Umsatz: 540 Euro
                Pro Tag: 67.5 Euro
                ```
                """)
            .starter("""
                public class Main {
                    public static void main(String[] args) {
                        int stunden = 12;
                        int stundensatz = 45;
                        // Berechne umsatz und proTag und gib beides aus

                    }
                }
                """)
            .solution("""
                public class Main {
                    public static void main(String[] args) {
                        int stunden = 12;
                        int stundensatz = 45;
                        int umsatz = stunden * stundensatz;
                        double proTag = umsatz / 8.0;
                        System.out.println("Umsatz: " + umsatz + " Euro");
                        System.out.println("Pro Tag: " + proTag + " Euro");
                    }
                }
                """)
            .hint("int umsatz = stunden * stundensatz;")
            .hint("Kommt bei dir 67.0 oder 67 heraus? Dann teilst du int durch int. Teile durch 8.0 statt durch 8.")
            .hint("double proTag = umsatz / 8.0;")
            .rule("stunden\\s*\\*\\s*stundensatz|stundensatz\\s*\\*\\s*stunden", "Lass Java rechnen: multipliziere stunden mit stundensatz.")
            .rule("double\\s+proTag", "Lege eine double-Variable namens proTag an.")
            .exact("Umsatz: 540 Euro\nPro Tag: 67.5 Euro");

        q("konto", 0, "Kassensturz", 200)
            .client("Die Bäckerei hat bezahlt, der Vermieter will Geld für die Garage. Wie steht das Konto?")
            .lesson("""
                # Variablen verändern
                Eine Variable darf jederzeit einen neuen Wert bekommen. Den Datentyp schreibst
                du nur beim **ersten** Mal:

                ```
                int konto = 100;
                konto = konto + 50;   // jetzt 150
                ```

                # Kurzschreibweisen
                Weil das so oft vorkommt, gibt es Abkürzungen:

                ```
                konto += 50;   // wie konto = konto + 50
                konto -= 20;   // wie konto = konto - 20
                konto *= 2;    // wie konto = konto * 2
                kunden++;      // wie kunden = kunden + 1
                kunden--;      // wie kunden = kunden - 1
                ```

                Das `++` wirst du später in Schleifen ständig brauchen.
                """)
            .task("""
                Das Konto startet bei 500 Euro, die Kundenzahl bei 0.
                - Die Bäckerei zahlt 540 Euro: erhöhe `konto` mit `+=`
                - Die Miete kostet 120 Euro: verringere `konto` mit `-=`
                - Du hast einen Kunden gewonnen: erhöhe `kunden` mit `++`

                Ausgabe:
                ```
                Kontostand: 920 Euro
                Kunden: 1
                ```
                """)
            .starter("""
                public class Main {
                    public static void main(String[] args) {
                        int konto = 500;
                        int kunden = 0;
                        // Buche Einnahme, Miete und den neuen Kunden

                    }
                }
                """)
            .solution("""
                public class Main {
                    public static void main(String[] args) {
                        int konto = 500;
                        int kunden = 0;
                        konto += 540;
                        konto -= 120;
                        kunden++;
                        System.out.println("Kontostand: " + konto + " Euro");
                        System.out.println("Kunden: " + kunden);
                    }
                }
                """)
            .hint("konto += 540; erhöht das Konto um 540.")
            .hint("Schreib nicht noch einmal int davor – die Variablen gibt es schon.")
            .rule("konto\\s*\\+=", "Benutze += um das Konto zu erhöhen.")
            .rule("konto\\s*-=", "Benutze -= um die Miete abzuziehen.")
            .rule("kunden\\s*\\+\\+|\\+\\+\\s*kunden", "Benutze ++ um die Kundenzahl zu erhöhen.")
            .exact("Kontostand: 920 Euro\nKunden: 1");

        // ================= Kapitel 2: Kellerbuero =================
        q("begruessung", 1, "Der Empfangs-Bot", 250)
            .client("Im neuen Büro kommen Besucher. Ein Programm soll sie mit Namen begrüßen.")
            .lesson("""
                # Eingaben lesen mit dem Scanner
                Bisher hat dein Programm nur geredet. Jetzt hört es zu. Dafür gibt es den
                `Scanner`. Er muss ganz oben **importiert** und einmal angelegt werden:

                ```
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        String name = eingabe.nextLine();
                    }
                }
                ```

                `eingabe.nextLine()` wartet, bis jemand eine Zeile tippt und Enter drückt, und
                liefert den Text zurück.

                # Eingabe in der IDE
                Klick auf **Ausführen**. Wenn dein Programm wartet, tippst du unten in das Feld
                **Eingabe** und drückst Enter. Deine Eingabe erscheint grün in der Konsole.

                Beim **Abgeben** tippt das Spiel selbst verschiedene Eingaben ein und prüft,
                ob dein Programm jedes Mal richtig antwortet.
                """)
            .task("""
                Lies einen Namen ein und begrüße die Person. Für die Eingabe `Ada` soll erscheinen:
                ```
                Willkommen bei Pixel Soft, Ada!
                ```
                Du darfst vorher gern eine Frage ausgeben, z. B. `Wie heisst du?`
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        System.out.println("Wie heisst du?");
                        String name = eingabe.nextLine();
                        System.out.println("Willkommen bei Pixel Soft, " + name + "!");
                    }
                }
                """)
            .hint("String name = eingabe.nextLine(); liest eine Zeile ein.")
            .hint("Baue die Antwort aus drei Teilen: \"Willkommen bei Pixel Soft, \" + name + \"!\"")
            .rule("nextLine\\s*\\(|\\.next\\s*\\(", "Lies den Namen mit eingabe.nextLine() ein.")
            .io("Ada\n", "Willkommen bei Pixel Soft, Ada!")
            .io("Linus\n", "Willkommen bei Pixel Soft, Linus!");

        q("angebot", 1, "Der Angebots-Rechner", 280)
            .client("Kunden fragen ständig nach Preisen. Ein Rechner soll aus Stunden und Stundensatz das Angebot machen.")
            .lesson("""
                # Zahlen einlesen
                `nextLine()` liefert immer Text. Für ganze Zahlen gibt es `nextInt()`:

                ```
                Scanner eingabe = new Scanner(System.in);
                int anzahl = eingabe.nextInt();
                int preis = eingabe.nextInt();
                System.out.println(anzahl * preis);
                ```

                Die Zahlen dürfen in einer Zeile stehen (durch Leerzeichen getrennt) oder
                jeweils in einer eigenen Zeile – `nextInt()` nimmt einfach die nächste Zahl.

                - `nextInt()` – nächste ganze Zahl
                - `nextDouble()` – nächste Kommazahl
                - `nextBoolean()` – `true` oder `false`
                - `next()` – nächstes Wort

                Tippt jemand Text statt einer Zahl, stürzt das Programm mit einer
                `InputMismatchException` ab. Probier es ruhig einmal aus!
                """)
            .task("""
                Lies zuerst die Stunden, dann den Stundensatz ein (zwei ganze Zahlen) und gib
                den Gesamtpreis aus. Für die Eingaben `10` und `50`:
                ```
                Angebot: 500 Euro
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        System.out.print("Stunden: ");
                        int stunden = eingabe.nextInt();
                        System.out.print("Stundensatz: ");
                        int satz = eingabe.nextInt();
                        System.out.println("Angebot: " + stunden * satz + " Euro");
                    }
                }
                """)
            .hint("int stunden = eingabe.nextInt(); und dasselbe noch einmal für den Stundensatz.")
            .hint("\"Angebot: \" + stunden * satz + \" Euro\" – Java rechnet mal vor plus.")
            .rule("nextInt\\s*\\(", "Lies die Zahlen mit eingabe.nextInt() ein.")
            .io("10\n50\n", "Angebot: 500 Euro")
            .io("7\n65\n", "Angebot: 455 Euro");

        q("rabatt", 1, "Mengenrabatt", 320)
            .client("Großkunden wollen Rabatt. Ab 1000 Euro Auftragswert gibt es 10 Prozent Nachlass.")
            .lesson("""
                # Entscheidungen: if und else
                Mit `if` führt Java Code nur aus, **wenn** eine Bedingung stimmt. `else` ist der
                Plan B für alle anderen Fälle:

                ```
                if (alter >= 18) {
                    System.out.println("Erwachsen");
                } else {
                    System.out.println("Minderjaehrig");
                }
                ```

                # Vergleiche
                - `a > b` größer, `a < b` kleiner
                - `a >= b` größer oder gleich, `a <= b` kleiner oder gleich
                - `a == b` gleich (zwei Gleichheitszeichen!)
                - `a != b` ungleich

                Ein einzelnes `=` weist einen Wert zu, `==` vergleicht. Das ist der
                häufigste Anfängerfehler überhaupt.

                Der `else`-Teil ist freiwillig. Ohne ihn passiert im anderen Fall einfach nichts.
                """)
            .task("""
                Lies den Auftragswert als ganze Zahl ein. Ab 1000 Euro (einschließlich) werden
                10 Prozent abgezogen, sonst bleibt der Preis gleich. Rechne mit `int`.

                Eingabe `1000` ergibt:
                ```
                Preis: 900 Euro
                ```
                Eingabe `400` ergibt:
                ```
                Preis: 400 Euro
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int betrag = eingabe.nextInt();
                        if (betrag >= 1000) {
                            betrag = betrag - betrag / 10;
                        }
                        System.out.println("Preis: " + betrag + " Euro");
                    }
                }
                """)
            .hint("10 Prozent eines Betrags sind betrag / 10.")
            .hint("if (betrag >= 1000) { betrag = betrag - betrag / 10; }")
            .hint("Die Ausgabe steht nach dem if, damit sie in beiden Fällen erscheint.")
            .rule("\\bif\\s*\\(", "Benutze eine if-Anweisung.")
            .io("1000\n", "Preis: 900 Euro")
            .io("400\n", "Preis: 400 Euro")
            .io("2500\n", "Preis: 2250 Euro")
            .io("999\n", "Preis: 999 Euro");

        q("tickets", 1, "Das Ticket-System", 360)
            .client("Die Support-Hotline brennt. Tickets sollen automatisch nach Dringlichkeit sortiert werden.")
            .lesson("""
                # Mehr als zwei Fälle: else if
                Mit `else if` hängst du weitere Prüfungen an. Java geht die Kette von oben
                durch und nimmt den **ersten** Zweig, der passt – danach ist Schluss:

                ```
                if (punkte >= 90) {
                    System.out.println("Sehr gut");
                } else if (punkte >= 50) {
                    System.out.println("Bestanden");
                } else {
                    System.out.println("Durchgefallen");
                }
                ```

                Die Reihenfolge ist wichtig! Stünde `punkte >= 50` zuerst, käme bei 95 Punkten
                nie „Sehr gut" heraus.

                # Text in einer Variable merken
                Oft ist es eleganter, das Ergebnis erst zu speichern und am Ende einmal auszugeben:

                ```
                String note;
                if (punkte >= 50) { note = "Bestanden"; } else { note = "Durchgefallen"; }
                System.out.println("Ergebnis: " + note);
                ```
                """)
            .task("""
                Lies ein, wie viele Nutzer von einem Fehler betroffen sind, und gib die Priorität aus:
                - ab 1000 Nutzern: `KRITISCH`
                - ab 100 Nutzern: `HOCH`
                - ab 10 Nutzern: `MITTEL`
                - sonst: `NIEDRIG`

                Eingabe `250` ergibt:
                ```
                Prioritaet: HOCH
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int nutzer = eingabe.nextInt();
                        String prio;
                        if (nutzer >= 1000) {
                            prio = "KRITISCH";
                        } else if (nutzer >= 100) {
                            prio = "HOCH";
                        } else if (nutzer >= 10) {
                            prio = "MITTEL";
                        } else {
                            prio = "NIEDRIG";
                        }
                        System.out.println("Prioritaet: " + prio);
                    }
                }
                """)
            .hint("Beginne mit der größten Grenze: if (nutzer >= 1000) ... else if (nutzer >= 100) ...")
            .hint("Schreib Prioritaet mit ae – so umgehst du Ärger mit Umlauten.")
            .rule("else\\s+if", "Benutze else if für die mittleren Fälle.")
            .io("250\n", "Prioritaet: HOCH")
            .io("1000\n", "Prioritaet: KRITISCH")
            .io("10\n", "Prioritaet: MITTEL")
            .io("3\n", "Prioritaet: NIEDRIG")
            .io("99\n", "Prioritaet: MITTEL");

        q("bewerber", 1, "Bewerber-Check", 400)
            .client("Die Bewerbungen stapeln sich. Ein Programm soll vorsortieren, wen du einlädst.")
            .lesson("""
                # Wahrheitswerte: boolean
                Der Datentyp `boolean` kennt nur zwei Werte: `true` (wahr) und `false` (falsch).
                Jeder Vergleich liefert einen boolean:

                ```
                boolean volljaehrig = alter >= 18;
                ```

                # Bedingungen verknüpfen
                - `a && b` – **und**: beide müssen wahr sein
                - `a || b` – **oder**: mindestens eines muss wahr sein
                - `!a` – **nicht**: dreht den Wert um

                ```
                if (alter >= 18 && hatTicket) {
                    System.out.println("Einlass");
                }
                ```

                Mit runden Klammern legst du fest, was zusammengehört:

                ```
                if ((a && b) || c) { ... }
                ```

                Einen boolean liest du mit `eingabe.nextBoolean()` ein – getippt wird `true` oder `false`.
                """)
            .task("""
                Lies die Jahre Berufserfahrung (`int`) und danach ein, ob die Person Java kann (`boolean`).

                Eingeladen wird, wer **Java kann und mindestens 2 Jahre** Erfahrung hat –
                **oder** wer mindestens 10 Jahre Erfahrung hat (der lernt Java dann schon).

                Eingabe `3 true` ergibt:
                ```
                Einladen
                ```
                Eingabe `1 true` ergibt:
                ```
                Absage
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int jahre = eingabe.nextInt();
                        boolean kannJava = eingabe.nextBoolean();
                        if ((kannJava && jahre >= 2) || jahre >= 10) {
                            System.out.println("Einladen");
                        } else {
                            System.out.println("Absage");
                        }
                    }
                }
                """)
            .hint("boolean kannJava = eingabe.nextBoolean();")
            .hint("Die Bedingung: (kannJava && jahre >= 2) || jahre >= 10")
            .rule("&&", "Verknüpfe zwei Bedingungen mit && (und).")
            .rule("\\|\\|", "Benutze || (oder) für die Ausnahme mit 10 Jahren.")
            .io("3 true\n", "Einladen")
            .io("1 true\n", "Absage")
            .io("12 false\n", "Einladen")
            .io("5 false\n", "Absage")
            .io("2 true\n", "Einladen");

        // ================= Kapitel 3: Loft =================
        q("countdown", 2, "Launch-Countdown", 500)
            .client("Eure erste App geht live! Der Kunde wünscht sich einen dramatischen Countdown.")
            .lesson("""
                # Wiederholungen: die for-Schleife
                Statt dieselbe Zeile zehnmal zu schreiben, lässt du Java zählen:

                ```
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Runde " + i);
                }
                ```

                In den Klammern stehen drei Teile, getrennt durch Semikolons:
                - **Start**: `int i = 1` – die Zählvariable beginnt bei 1
                - **Bedingung**: `i <= 5` – solange das stimmt, geht es weiter
                - **Schritt**: `i++` – nach jeder Runde wird i um 1 erhöht

                # Rückwärts zählen
                Genauso gut kannst du herunterzählen:

                ```
                for (int i = 10; i >= 1; i--) { ... }
                ```

                Alles zwischen `{` und `}` wird in jeder Runde ausgeführt. Was danach steht,
                passiert genau einmal, wenn die Schleife fertig ist.
                """)
            .task("""
                Lies eine Zahl `n` ein und zähle von `n` bis 1 herunter – jede Zahl in einer eigenen
                Zeile. Danach kommt `Launch!`. Für die Eingabe `3`:
                ```
                3
                2
                1
                Launch!
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int n = eingabe.nextInt();
                        for (int i = n; i >= 1; i--) {
                            System.out.println(i);
                        }
                        System.out.println("Launch!");
                    }
                }
                """)
            .hint("Die Schleife startet bei n: for (int i = n; i >= 1; i--)")
            .hint("Launch! gehört hinter die schließende Klammer der Schleife.")
            .rule("\\b(for|while)\\s*\\(", "Benutze eine Schleife.")
            .io("3\n", "3\n2\n1\nLaunch!")
            .io("6\n", "6\n5\n4\n3\n2\n1\nLaunch!");

        q("summe", 2, "Die Bonus-Staffel", 550)
            .client("Ein Kunde zahlt gestaffelt: am 1. Tag 1 Euro, am 2. Tag 2 Euro, am 3. Tag 3 Euro … Was kommt zusammen?")
            .lesson("""
                # Werte in einer Schleife aufsammeln
                Ein Klassiker: Vor der Schleife legst du eine Variable mit 0 an, in der Schleife
                addierst du jedes Mal etwas dazu.

                ```
                int summe = 0;
                for (int i = 1; i <= 4; i++) {
                    summe += i;
                }
                System.out.println(summe);   // 1+2+3+4 = 10
                ```

                # Wo lebt eine Variable?
                Eine Variable existiert nur innerhalb der geschweiften Klammern, in denen sie
                angelegt wurde. Darum steht `summe` **vor** der Schleife: Würdest du sie in der
                Schleife anlegen, wäre sie in jeder Runde neu und danach verschwunden.

                Die Zählvariable `i` gibt es nur innerhalb der Schleife.
                """)
            .task("""
                Lies die Anzahl der Tage `n` ein und berechne `1 + 2 + 3 + … + n`.
                Für die Eingabe `10`:
                ```
                Summe: 55
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int n = eingabe.nextInt();
                        int summe = 0;
                        for (int i = 1; i <= n; i++) {
                            summe += i;
                        }
                        System.out.println("Summe: " + summe);
                    }
                }
                """)
            .hint("Lege vor der Schleife int summe = 0; an.")
            .hint("In der Schleife: summe += i;  Die Schleife läuft von 1 bis n (i <= n).")
            .rule("\\b(for|while)\\s*\\(", "Benutze eine Schleife.")
            .io("10\n", "Summe: 55")
            .io("100\n", "Summe: 5050")
            .io("1\n", "Summe: 1");

        q("sparziel", 2, "Das Sparziel", 600)
            .client("Du willst einen Server kaufen. Wie viele Monate musst du dafür sparen?")
            .lesson("""
                # Die while-Schleife
                `for` ist ideal, wenn du weißt, wie oft etwas passieren soll. Wenn du es **nicht**
                weißt, nimmst du `while`: Die Schleife läuft, solange die Bedingung wahr ist.

                ```
                int wasser = 0;
                int eimer = 0;
                while (wasser < 100) {
                    wasser += 15;
                    eimer++;
                }
                System.out.println(eimer + " Eimer");
                ```

                # Vorsicht, Endlosschleife!
                Wird die Bedingung nie falsch, läuft das Programm ewig. Sorge dafür, dass sich
                in der Schleife etwas ändert, das die Bedingung irgendwann beendet.

                Falls es doch passiert: Der **Stopp**-Knopf beendet dein Programm.
                """)
            .task("""
                Lies das Sparziel und danach den monatlichen Sparbetrag ein (ganze Zahlen).
                Das Konto startet bei 0. Zähle, nach wie vielen Monaten das Ziel erreicht
                oder überschritten ist. Für die Eingaben `1000` und `300`:
                ```
                Monate: 4
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int ziel = eingabe.nextInt();
                        int rate = eingabe.nextInt();
                        int konto = 0;
                        int monate = 0;
                        while (konto < ziel) {
                            konto += rate;
                            monate++;
                        }
                        System.out.println("Monate: " + monate);
                    }
                }
                """)
            .hint("Du brauchst zwei Variablen, die bei 0 starten: konto und monate.")
            .hint("while (konto < ziel) { konto += rate; monate++; }")
            .rule("\\bwhile\\s*\\(", "Benutze eine while-Schleife.")
            .io("1000\n300\n", "Monate: 4")
            .io("5000\n250\n", "Monate: 20")
            .io("100\n100\n", "Monate: 1");

        q("bugfix", 2, "Bug & Fix", 700)
            .client("Die Qualitätssicherung braucht ein Prüfprotokoll: jedes 3. Modul wird auf Bugs geprüft, jedes 5. gefixt.")
            .lesson("""
                # Der Rest-Operator %
                `a % b` liefert den **Rest** einer Division:

                ```
                System.out.println(7 % 3);    // 1, denn 7 = 2*3 + 1
                System.out.println(12 % 4);   // 0, geht glatt auf
                ```

                Damit prüfst du Teilbarkeit: Ist `zahl % 3 == 0`, dann ist die Zahl durch 3 teilbar.

                # if in einer Schleife
                Schleifen und Entscheidungen lassen sich beliebig ineinander stecken:

                ```
                for (int i = 1; i <= 6; i++) {
                    if (i % 2 == 0) {
                        System.out.println(i + " ist gerade");
                    } else {
                        System.out.println(i + " ist ungerade");
                    }
                }
                ```

                Denk an die Reihenfolge bei `else if`: Der speziellste Fall muss zuerst geprüft werden.
                """)
            .task("""
                Lies `n` ein und gib für jede Zahl von 1 bis `n` eine Zeile aus:
                - durch 3 **und** 5 teilbar: `BugFix`
                - nur durch 3 teilbar: `Bug`
                - nur durch 5 teilbar: `Fix`
                - sonst: die Zahl selbst

                Für die Eingabe `5`:
                ```
                1
                2
                Bug
                4
                Fix
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int n = eingabe.nextInt();
                        for (int i = 1; i <= n; i++) {
                            if (i % 3 == 0 && i % 5 == 0) {
                                System.out.println("BugFix");
                            } else if (i % 3 == 0) {
                                System.out.println("Bug");
                            } else if (i % 5 == 0) {
                                System.out.println("Fix");
                            } else {
                                System.out.println(i);
                            }
                        }
                    }
                }
                """)
            .hint("Teilbar durch 3: i % 3 == 0")
            .hint("Prüfe zuerst den Fall „durch 3 und 5\", sonst gewinnt vorher schon „durch 3\".")
            .rule("%", "Benutze den Rest-Operator %.")
            .rule("\\b(for|while)\\s*\\(", "Benutze eine Schleife.")
            .io("5\n", "1\n2\nBug\n4\nFix")
            .io("15\n", "1\n2\nBug\n4\nFix\nBug\n7\n8\nBug\nFix\n11\nBug\n13\n14\nBugFix");

        // ================= Kapitel 4: Bueroetage =================
        q("wochenumsatz", 3, "Der Wochenbericht", 800)
            .client("Die Buchhaltung will Zahlen: Wie viel Umsatz kam in den letzten Tagen zusammen?")
            .lesson("""
                # Arrays: viele Werte unter einem Namen
                Ein Array ist eine Reihe von Schubladen desselben Typs. Die Größe legst du
                beim Erstellen fest:

                ```
                int[] zahlen = new int[3];   // drei ints, alle 0
                zahlen[0] = 10;
                zahlen[1] = 20;
                zahlen[2] = 30;
                ```

                - Die Positionen (Indizes) beginnen bei **0**
                - Die letzte Position ist `length - 1`
                - `zahlen.length` verrät die Größe

                # Arrays und Schleifen
                Arrays und for-Schleifen sind beste Freunde:

                ```
                for (int i = 0; i < zahlen.length; i++) {
                    System.out.println(zahlen[i]);
                }
                ```

                Beachte `i < zahlen.length` (nicht `<=`), sonst greifst du eine Position zu weit
                und bekommst eine `ArrayIndexOutOfBoundsException`.

                Stehen die Werte schon fest, geht es kürzer: `int[] zahlen = {10, 20, 30};`
                """)
            .task("""
                Die Eingabe beginnt mit der Anzahl der Tage `n`, danach folgen `n` Tagesumsätze.
                Speichere die Umsätze in einem Array und gib die Summe aus.

                Für die Eingabe `5` und dann `1200 850 1430 990 1610`:
                ```
                Wochenumsatz: 6080
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int n = eingabe.nextInt();
                        int[] umsaetze = new int[n];
                        for (int i = 0; i < n; i++) {
                            umsaetze[i] = eingabe.nextInt();
                        }
                        int summe = 0;
                        for (int i = 0; i < umsaetze.length; i++) {
                            summe += umsaetze[i];
                        }
                        System.out.println("Wochenumsatz: " + summe);
                    }
                }
                """)
            .hint("Erst n einlesen, dann das Array anlegen: int[] umsaetze = new int[n];")
            .hint("Erste Schleife füllt das Array: umsaetze[i] = eingabe.nextInt();")
            .hint("Zweite Schleife addiert: summe += umsaetze[i];")
            .rule("new\\s+int\\s*\\[", "Lege ein int-Array mit new int[...] an.")
            .io("5\n1200 850 1430 990 1610\n", "Wochenumsatz: 6080")
            .io("3\n100 200 300\n", "Wochenumsatz: 600")
            .io("1\n42\n", "Wochenumsatz: 42");

        q("bestertag", 3, "Der beste Tag", 900)
            .client("Das Marketing will wissen, an welchem Tag am meisten verkauft wurde.")
            .lesson("""
                # Das Maximum finden
                Um den größten Wert zu finden, merkst du dir den **bisher besten** und
                vergleichst ihn mit jedem weiteren:

                ```
                int[] werte = {4, 9, 2};
                int max = werte[0];
                for (int i = 1; i < werte.length; i++) {
                    if (werte[i] > max) {
                        max = werte[i];
                    }
                }
                ```

                # Die Position merken
                Willst du wissen, **wo** das Maximum steht, merkst du dir zusätzlich den Index:

                ```
                int bester = 0;
                for (int i = 1; i < werte.length; i++) {
                    if (werte[i] > werte[bester]) {
                        bester = i;
                    }
                }
                ```

                Menschen zählen ab 1, Arrays ab 0. Für die Ausgabe musst du also oft `+ 1` rechnen.
                Setze die Rechnung in Klammern: `"Tag: " + (bester + 1)`.
                """)
            .task("""
                Die Eingabe ist wie beim letzten Auftrag: erst `n`, dann `n` Umsätze.
                Gib aus, welcher Tag der beste war (der erste Tag ist Tag 1) und wie hoch der Umsatz war.

                Für die Eingabe `5` und dann `1200 850 1430 990 1610`:
                ```
                Bester Tag: 5
                Umsatz: 1610
                ```
                """)
            .starter(WITH_SCANNER)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int n = eingabe.nextInt();
                        int[] umsaetze = new int[n];
                        for (int i = 0; i < n; i++) {
                            umsaetze[i] = eingabe.nextInt();
                        }
                        int bester = 0;
                        for (int i = 1; i < n; i++) {
                            if (umsaetze[i] > umsaetze[bester]) {
                                bester = i;
                            }
                        }
                        System.out.println("Bester Tag: " + (bester + 1));
                        System.out.println("Umsatz: " + umsaetze[bester]);
                    }
                }
                """)
            .hint("Merke dir den Index des besten Tages: int bester = 0;")
            .hint("if (umsaetze[i] > umsaetze[bester]) { bester = i; }")
            .hint("Ausgabe mit Klammern: \"Bester Tag: \" + (bester + 1)")
            .rule("\\[", "Speichere die Umsätze in einem Array.")
            .io("5\n1200 850 1430 990 1610\n", "Bester Tag: 5\nUmsatz: 1610")
            .io("4\n900 2000 150 700\n", "Bester Tag: 2\nUmsatz: 2000")
            .io("3\n77 5 60\n", "Bester Tag: 1\nUmsatz: 77");

        q("brutto", 3, "Die Steuer-Methode", 1000)
            .client("An zwanzig Stellen im Code wird die Mehrwertsteuer berechnet – jedes Mal von Hand. Das muss besser gehen.")
            .lesson("""
                # Eigene Methoden
                Eine Methode ist ein benannter Code-Baustein, den du beliebig oft aufrufen kannst.
                `println` ist eine Methode – jetzt schreibst du deine eigene.

                ```
                static int verdoppeln(int zahl) {
                    return zahl * 2;
                }
                ```

                - `static` – brauchen wir vorerst immer, damit `main` die Methode nutzen kann
                - `int` – der Datentyp des Ergebnisses (Rückgabetyp)
                - `verdoppeln` – der Name
                - `(int zahl)` – der **Parameter**: ein Wert, den die Methode beim Aufruf bekommt
                - `return` – gibt das Ergebnis zurück und beendet die Methode

                # Aufrufen
                ```
                int x = verdoppeln(21);              // x ist 42
                System.out.println(verdoppeln(5));   // 10
                ```

                Methoden stehen **in der Klasse**, aber **neben** `main` – nicht darin.
                Eine Methode ohne Ergebnis bekommt den Rückgabetyp `void`.
                """)
            .task("""
                Schreibe die Methode `brutto`. Sie bekommt einen Nettobetrag (`int`) und gibt den
                Betrag plus 19 Prozent Steuer zurück (`int`, gerechnet mit `netto * 19 / 100`).

                Die `main`-Methode ist fertig und ruft deine Methode auf.
                Für die Eingabe `100` erscheint dann:
                ```
                Brutto: 119
                ```
                """)
            .starter("""
                import java.util.Scanner;

                public class Main {
                    // Schreibe hier die Methode brutto


                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int netto = eingabe.nextInt();
                        System.out.println("Brutto: " + brutto(netto));
                    }
                }
                """)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    static int brutto(int netto) {
                        return netto + netto * 19 / 100;
                    }

                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        int netto = eingabe.nextInt();
                        System.out.println("Brutto: " + brutto(netto));
                    }
                }
                """)
            .hint("Der Kopf der Methode: static int brutto(int netto) { ... }")
            .hint("In der Methode: return netto + netto * 19 / 100;")
            .rule("static\\s+int\\s+brutto\\s*\\(\\s*int\\s+\\w+\\s*\\)", "Schreibe die Methode so: static int brutto(int netto)")
            .rule("\\breturn\\b", "Die Methode muss ihr Ergebnis mit return zurückgeben.")
            .io("100\n", "Brutto: 119")
            .io("2000\n", "Brutto: 2380")
            .io("50\n", "Brutto: 59");

        q("passwort", 3, "Der Passwort-Wächter", 1100)
            .client("Ein Kunde wurde gehackt – Passwort: „hallo“. Bau einen Prüfer, der schwache Passwörter ablehnt.")
            .lesson("""
                # Text untersuchen
                Ein `String` bringt nützliche Methoden mit:

                ```
                String wort = "Java";
                wort.length()     // 4, die Anzahl der Zeichen
                wort.charAt(0)    // 'J', das Zeichen an Position 0
                ```

                Ein einzelnes Zeichen hat den Datentyp `char` und steht in **einfachen**
                Anführungszeichen: `'J'`.

                # Jedes Zeichen prüfen
                ```
                for (int i = 0; i < wort.length(); i++) {
                    char c = wort.charAt(i);
                    if (Character.isDigit(c)) {
                        System.out.println("Ziffer gefunden!");
                    }
                }
                ```

                `Character.isDigit(c)` ist `true`, wenn das Zeichen eine Ziffer von 0 bis 9 ist.

                # Methoden mit boolean
                Eine Methode kann auch `true` oder `false` zurückgeben. Ein `return` mitten in
                einer Schleife beendet die Methode sofort – praktisch, sobald die Antwort feststeht.

                Wichtig: Texte vergleichst du nie mit `==`, sondern mit `a.equals(b)`.
                """)
            .task("""
                Schreibe die Methode `istSicher`. Sie bekommt ein Passwort (`String`) und gibt
                `true` zurück, wenn es **mindestens 8 Zeichen** lang ist **und mindestens eine Ziffer** enthält.

                Die `main`-Methode ist fertig. Für die Eingabe `pixel2024`:
                ```
                Sicher
                ```
                Für die Eingabe `geheim`:
                ```
                Unsicher
                ```
                """)
            .starter("""
                import java.util.Scanner;

                public class Main {
                    // Schreibe hier die Methode istSicher


                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        String passwort = eingabe.nextLine();
                        if (istSicher(passwort)) {
                            System.out.println("Sicher");
                        } else {
                            System.out.println("Unsicher");
                        }
                    }
                }
                """)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    static boolean istSicher(String passwort) {
                        if (passwort.length() < 8) {
                            return false;
                        }
                        for (int i = 0; i < passwort.length(); i++) {
                            if (Character.isDigit(passwort.charAt(i))) {
                                return true;
                            }
                        }
                        return false;
                    }

                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        String passwort = eingabe.nextLine();
                        if (istSicher(passwort)) {
                            System.out.println("Sicher");
                        } else {
                            System.out.println("Unsicher");
                        }
                    }
                }
                """)
            .hint("Der Kopf: static boolean istSicher(String passwort) { ... }")
            .hint("Zu kurz? Dann sofort: if (passwort.length() < 8) { return false; }")
            .hint("Geh danach alle Zeichen durch. Findest du eine Ziffer: return true. Nach der Schleife: return false.")
            .rule("static\\s+boolean\\s+istSicher\\s*\\(\\s*String\\s+\\w+\\s*\\)", "Schreibe die Methode so: static boolean istSicher(String passwort)")
            .io("pixel2024\n", "Sicher")
            .io("geheim\n", "Unsicher")
            .io("superlangespasswort\n", "Unsicher")
            .io("a1\n", "Unsicher")
            .io("geheim12\n", "Sicher");

        // ================= Kapitel 5: Pixel Tower =================
        q("mitarbeiter", 4, "Die Personalakte", 1500)
            .client("Die Firma wächst. Name hier, Gehalt da – lose Variablen reichen nicht mehr. Zeit für echte Objekte.")
            .lesson("""
                # Klassen: eigene Datentypen
                Bisher kennst du `int`, `String` und Co. Mit einer **Klasse** baust du dir einen
                eigenen Datentyp, der mehrere Werte bündelt. Die Klasse ist der Bauplan:

                ```
                class Hund {
                    String name;
                    int alter;

                    Hund(String name, int alter) {
                        this.name = name;
                        this.alter = alter;
                    }
                }
                ```

                - `name` und `alter` sind **Felder** (auch Attribute): Variablen, die jedes Objekt besitzt
                - `Hund(...)` ist der **Konstruktor**: Er heißt wie die Klasse, hat keinen
                  Rückgabetyp und läuft, wenn ein neues Objekt entsteht
                - `this.name` meint das Feld des Objekts, `name` den Parameter

                # Objekte erzeugen
                Aus dem Bauplan entstehen mit `new` beliebig viele **Objekte**:

                ```
                Hund rex = new Hund("Rex", 3);
                System.out.println(rex.name);   // Rex
                ```

                Mit dem Punkt greifst du auf die Felder eines Objekts zu.

                Die neue Klasse schreibst du in dieselbe Datei, **unter** die Klasse `Main` –
                und ohne `public` davor.
                """)
            .task("""
                Schreibe die Klasse `Mitarbeiter` mit den Feldern `name` (`String`) und `gehalt` (`int`)
                und einem Konstruktor, der beide Werte entgegennimmt.

                Die `main`-Methode ist fertig. Für die Eingabe `Ada 4200`:
                ```
                Ada verdient 4200 Euro
                ```
                """)
            .starter("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        String name = eingabe.next();
                        int gehalt = eingabe.nextInt();
                        Mitarbeiter m = new Mitarbeiter(name, gehalt);
                        System.out.println(m.name + " verdient " + m.gehalt + " Euro");
                    }
                }

                // Schreibe hier die Klasse Mitarbeiter

                """)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        String name = eingabe.next();
                        int gehalt = eingabe.nextInt();
                        Mitarbeiter m = new Mitarbeiter(name, gehalt);
                        System.out.println(m.name + " verdient " + m.gehalt + " Euro");
                    }
                }

                class Mitarbeiter {
                    String name;
                    int gehalt;

                    Mitarbeiter(String name, int gehalt) {
                        this.name = name;
                        this.gehalt = gehalt;
                    }
                }
                """)
            .hint("Beginne mit: class Mitarbeiter { String name; int gehalt; }")
            .hint("Der Konstruktor: Mitarbeiter(String name, int gehalt) { this.name = name; this.gehalt = gehalt; }")
            .rule("class\\s+Mitarbeiter\\b", "Schreibe eine Klasse namens Mitarbeiter.")
            .io("Ada 4200\n", "Ada verdient 4200 Euro")
            .io("Linus 3100\n", "Linus verdient 3100 Euro");

        q("gehalt", 4, "Gehaltsrunde", 1800)
            .client("Jahresgespräche! Objekte sollen nicht nur Daten halten, sondern auch etwas können.")
            .lesson("""
                # Methoden in Klassen
                Objekte haben nicht nur Daten, sondern auch Verhalten. Methoden in einer Klasse
                arbeiten direkt mit den Feldern des jeweiligen Objekts:

                ```
                class Konto {
                    int stand;

                    Konto(int stand) {
                        this.stand = stand;
                    }

                    void einzahlen(int betrag) {
                        stand += betrag;
                    }

                    int zinsen() {
                        return stand * 2 / 100;
                    }
                }
                ```

                Diese Methoden haben **kein** `static` – sie gehören zu einem einzelnen Objekt.

                # Aufrufen
                ```
                Konto k = new Konto(1000);
                k.einzahlen(500);
                System.out.println(k.stand);      // 1500
                System.out.println(k.zinsen());   // 30
                ```

                - `void` – die Methode verändert etwas, gibt aber nichts zurück
                - Jedes Objekt hat seine eigenen Feldwerte: Zwei Konten beeinflussen sich nicht
                """)
            .task("""
                Die Klasse `Mitarbeiter` ist schon da. Ergänze zwei Methoden:
                - `void gehaltErhoehen(int prozent)` erhöht das Gehalt um so viele Prozent
                  (gerechnet mit `gehalt * prozent / 100`)
                - `int jahresgehalt()` gibt das Gehalt mal 12 zurück

                Für die Eingabe `Ada 4000 10`:
                ```
                Neues Gehalt: 4400
                Jahresgehalt: 52800
                ```
                """)
            .starter("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        Mitarbeiter m = new Mitarbeiter(eingabe.next(), eingabe.nextInt());
                        int prozent = eingabe.nextInt();
                        m.gehaltErhoehen(prozent);
                        System.out.println("Neues Gehalt: " + m.gehalt);
                        System.out.println("Jahresgehalt: " + m.jahresgehalt());
                    }
                }

                class Mitarbeiter {
                    String name;
                    int gehalt;

                    Mitarbeiter(String name, int gehalt) {
                        this.name = name;
                        this.gehalt = gehalt;
                    }

                    // Ergänze hier gehaltErhoehen und jahresgehalt

                }
                """)
            .solution("""
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        Mitarbeiter m = new Mitarbeiter(eingabe.next(), eingabe.nextInt());
                        int prozent = eingabe.nextInt();
                        m.gehaltErhoehen(prozent);
                        System.out.println("Neues Gehalt: " + m.gehalt);
                        System.out.println("Jahresgehalt: " + m.jahresgehalt());
                    }
                }

                class Mitarbeiter {
                    String name;
                    int gehalt;

                    Mitarbeiter(String name, int gehalt) {
                        this.name = name;
                        this.gehalt = gehalt;
                    }

                    void gehaltErhoehen(int prozent) {
                        gehalt += gehalt * prozent / 100;
                    }

                    int jahresgehalt() {
                        return gehalt * 12;
                    }
                }
                """)
            .hint("void gehaltErhoehen(int prozent) { gehalt += gehalt * prozent / 100; }")
            .hint("int jahresgehalt() { return gehalt * 12; }")
            .hint("Beide Methoden stehen innerhalb der Klasse Mitarbeiter und haben kein static.")
            .rule("void\\s+gehaltErhoehen\\s*\\(", "Schreibe die Methode void gehaltErhoehen(int prozent).")
            .rule("int\\s+jahresgehalt\\s*\\(", "Schreibe die Methode int jahresgehalt().")
            .io("Ada 4000 10\n", "Neues Gehalt: 4400\nJahresgehalt: 52800")
            .io("Linus 3000 5\n", "Neues Gehalt: 3150\nJahresgehalt: 37800");

        q("team", 4, "Die Team-Liste", 2000)
            .client("Ständig kommen neue Leute. Ein Array mit fester Größe hilft da nicht – die Liste muss mitwachsen.")
            .lesson("""
                # ArrayList: die mitwachsende Liste
                Ein Array hat eine feste Größe. Eine `ArrayList` wächst, wenn du etwas hinzufügst.
                Sie muss importiert werden:

                ```
                import java.util.ArrayList;

                ArrayList<String> namen = new ArrayList<>();
                namen.add("Ada");
                namen.add("Linus");
                System.out.println(namen.size());   // 2
                System.out.println(namen.get(0));   // Ada
                ```

                In den spitzen Klammern steht, was in der Liste liegt: `ArrayList<String>` für
                Texte, `ArrayList<Mitarbeiter>` für deine eigenen Objekte.
                Für Zahlen schreibst du `ArrayList<Integer>` (nicht `int`).

                # Die for-each-Schleife
                Um alle Elemente zu besuchen, gibt es eine kurze Form:

                ```
                for (String n : namen) {
                    System.out.println(n);
                }
                ```
                Lies: „für jeden String n in namen".

                # Einlesen bis zu einem Stoppwort
                ```
                String wort = eingabe.next();
                while (!wort.equals("ende")) {
                    // wort verarbeiten
                    wort = eingabe.next();
                }
                ```
                """)
            .task("""
                Lies Namen ein (ein Wort pro Name), bis das Wort `ende` kommt. Speichere sie in einer
                `ArrayList` und gib danach die Teamgröße und alle Namen aus.

                Für die Eingabe `Ada Linus Grace ende`:
                ```
                Team (3):
                - Ada
                - Linus
                - Grace
                ```
                """)
            .starter("""
                import java.util.ArrayList;
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        // Dein Code kommt hier hin

                    }
                }
                """)
            .solution("""
                import java.util.ArrayList;
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        ArrayList<String> team = new ArrayList<>();
                        String name = eingabe.next();
                        while (!name.equals("ende")) {
                            team.add(name);
                            name = eingabe.next();
                        }
                        System.out.println("Team (" + team.size() + "):");
                        for (String n : team) {
                            System.out.println("- " + n);
                        }
                    }
                }
                """)
            .hint("ArrayList<String> team = new ArrayList<>();")
            .hint("Lies das erste Wort vor der Schleife und das nächste am Ende jeder Runde.")
            .hint("Kopfzeile: \"Team (\" + team.size() + \"):\"")
            .rule("ArrayList\\s*<", "Benutze eine ArrayList.")
            .rule("\\.equals\\s*\\(", "Vergleiche Texte mit equals, nicht mit ==.")
            .io("Ada Linus Grace ende\n", "Team (3):\n- Ada\n- Linus\n- Grace")
            .io("Mia\nende\n", "Team (1):\n- Mia")
            .io("Tom Ben Eva Kim Jo ende\n", "Team (5):\n- Tom\n- Ben\n- Eva\n- Kim\n- Jo");

        q("finale", 4, "Finale: Die Firmenverwaltung", 5000)
            .client("Der Börsengang steht bevor. Die Investoren wollen eine Verwaltungssoftware sehen – geschrieben vom Chef persönlich.")
            .lesson("""
                # Alles zusammen
                Dieser Auftrag verlangt nichts Neues – aber alles auf einmal: Scanner, Schleife,
                Entscheidungen, eine eigene Klasse und eine ArrayList.

                # Ein Befehls-Interpreter
                Viele Programme lesen Befehle, bis jemand „ende" sagt:

                ```
                String befehl = eingabe.next();
                while (!befehl.equals("ende")) {
                    if (befehl.equals("hallo")) {
                        System.out.println("Hi!");
                    } else if (befehl.equals("plus")) {
                        int a = eingabe.nextInt();
                        int b = eingabe.nextInt();
                        System.out.println(a + b);
                    }
                    befehl = eingabe.next();
                }
                ```

                Nach dem Befehlswort liest du mit `next()` oder `nextInt()` einfach die Werte,
                die zu diesem Befehl gehören.

                # Objekte in einer Liste
                ```
                ArrayList<Mitarbeiter> team = new ArrayList<>();
                team.add(new Mitarbeiter("Ada", 4000));
                for (Mitarbeiter m : team) {
                    System.out.println(m.gehalt);
                }
                ```

                Geh Schritt für Schritt vor und teste zwischendurch mit **Ausführen**.
                Du schaffst das – du hast alles dafür gelernt.
                """)
            .task("""
                Schreibe eine Firmenverwaltung. Sie liest Befehle, bis `ende` kommt:
                - `einstellen NAME GEHALT` – legt ein `Mitarbeiter`-Objekt an und speichert es in einer `ArrayList`
                - `auftrag BETRAG` – erhöht den Umsatz um den Betrag

                Nach `ende` erscheint der Bericht. Der Gewinn ist Umsatz minus alle Gehälter.

                Für die Eingabe
                ```
                einstellen Ada 4000
                einstellen Linus 3500
                auftrag 12000
                auftrag 3000
                ende
                ```
                lautet der Bericht:
                ```
                Mitarbeiter: 2
                Gehaelter: 7500
                Umsatz: 15000
                Gewinn: 7500
                ```
                """)
            .starter("""
                import java.util.ArrayList;
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        // Dein Code kommt hier hin

                    }
                }

                class Mitarbeiter {
                    // Felder und Konstruktor

                }
                """)
            .solution("""
                import java.util.ArrayList;
                import java.util.Scanner;

                public class Main {
                    public static void main(String[] args) {
                        Scanner eingabe = new Scanner(System.in);
                        ArrayList<Mitarbeiter> team = new ArrayList<>();
                        int umsatz = 0;
                        String befehl = eingabe.next();
                        while (!befehl.equals("ende")) {
                            if (befehl.equals("einstellen")) {
                                String name = eingabe.next();
                                int gehalt = eingabe.nextInt();
                                team.add(new Mitarbeiter(name, gehalt));
                            } else if (befehl.equals("auftrag")) {
                                umsatz += eingabe.nextInt();
                            }
                            befehl = eingabe.next();
                        }
                        int gehaelter = 0;
                        for (Mitarbeiter m : team) {
                            gehaelter += m.gehalt;
                        }
                        System.out.println("Mitarbeiter: " + team.size());
                        System.out.println("Gehaelter: " + gehaelter);
                        System.out.println("Umsatz: " + umsatz);
                        System.out.println("Gewinn: " + (umsatz - gehaelter));
                    }
                }

                class Mitarbeiter {
                    String name;
                    int gehalt;

                    Mitarbeiter(String name, int gehalt) {
                        this.name = name;
                        this.gehalt = gehalt;
                    }
                }
                """)
            .hint("Starte mit der Klasse Mitarbeiter (wie in der Personalakte) und der Befehlsschleife aus der Lektion.")
            .hint("Bei einstellen: team.add(new Mitarbeiter(eingabe.next(), eingabe.nextInt()));  Bei auftrag: umsatz += eingabe.nextInt();")
            .hint("Nach der Schleife: alle Gehälter mit einer for-each-Schleife addieren. Gewinn in Klammern: (umsatz - gehaelter)")
            .rule("class\\s+Mitarbeiter\\b", "Schreibe eine Klasse namens Mitarbeiter.")
            .rule("ArrayList\\s*<\\s*Mitarbeiter\\s*>", "Speichere die Mitarbeiter in einer ArrayList<Mitarbeiter>.")
            .rule("new\\s+Mitarbeiter\\s*\\(", "Erzeuge Mitarbeiter-Objekte mit new Mitarbeiter(...).")
            .io("einstellen Ada 4000\neinstellen Linus 3500\nauftrag 12000\nauftrag 3000\nende\n",
                "Mitarbeiter: 2\nGehaelter: 7500\nUmsatz: 15000\nGewinn: 7500")
            .io("einstellen Grace 5000\nauftrag 2000\nende\n",
                "Mitarbeiter: 1\nGehaelter: 5000\nUmsatz: 2000\nGewinn: -3000")
            .io("auftrag 100\nauftrag 200\nauftrag 300\nende\n",
                "Mitarbeiter: 0\nGehaelter: 0\nUmsatz: 600\nGewinn: 600");
    }

    private Quests() {}
}
