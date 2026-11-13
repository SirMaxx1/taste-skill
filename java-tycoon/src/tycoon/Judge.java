package tycoon;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/** Prueft, ob eine Abgabe die Tests eines Auftrags besteht. */
final class Judge {
    record Outcome(Quest.Test test, boolean passed, CodeRunner.Result result, String message) {}

    private Judge() {}

    static String normalize(String s) {
        List<String> lines = new ArrayList<>();
        for (String line : s.replace("\r", "").split("\n", -1)) lines.add(line.stripTrailing());
        while (!lines.isEmpty() && lines.get(lines.size() - 1).isEmpty()) lines.remove(lines.size() - 1);
        return String.join("\n", lines);
    }

    /** Liefert die Meldung der ersten verletzten Regel oder null. */
    static String checkRules(Quest q, String code) {
        String stripped = code.replaceAll("(?s)/\\*.*?\\*/", " ").replaceAll("//[^\n]*", " ");
        for (Quest.Rule r : q.rules) {
            if (!Pattern.compile(r.regex()).matcher(stripped).find()) return r.message();
        }
        return null;
    }

    static Outcome runTest(Path dir, Quest.Test t) throws IOException, InterruptedException {
        CodeRunner.Result r = CodeRunner.run(dir, t.input(), 8000);
        if (r.timedOut()) {
            return new Outcome(t, false, r, "Das Programm lief länger als 8 Sekunden. Endlosschleife? Oder wartet es auf mehr Eingabe?");
        }
        if (r.flooded()) {
            return new Outcome(t, false, r, "Das Programm gibt endlos Text aus. Prüfe die Bedingung deiner Schleife.");
        }
        if (r.exitCode() != 0) {
            return new Outcome(t, false, r, "Das Programm ist mit einem Fehler abgestürzt.");
        }
        String out = normalize(r.stdout());
        if (t.exact()) {
            String exp = normalize(t.expected());
            if (out.equals(exp)) return new Outcome(t, true, r, null);
            String msg = out.equalsIgnoreCase(exp)
                    ? "Fast! Achte auf Groß- und Kleinschreibung."
                    : out.replaceAll("\\s", "").equals(exp.replaceAll("\\s", ""))
                            ? "Fast! Leerzeichen oder Zeilenumbrüche stimmen noch nicht."
                            : "Die Ausgabe stimmt nicht mit der erwarteten überein.";
            return new Outcome(t, false, r, msg);
        }
        String[] lines = out.split("\n");
        int pos = 0;
        for (String exp : t.expected().split("\n")) {
            exp = exp.strip();
            if (exp.isEmpty()) continue;
            boolean found = false;
            while (pos < lines.length && !found) {
                found = lineMatches(lines[pos].strip(), exp);
                pos++;
            }
            if (!found) {
                return new Outcome(t, false, r, "In der Ausgabe fehlt (an der richtigen Stelle) die Zeile: " + exp);
            }
        }
        return new Outcome(t, true, r, null);
    }

    /** Die Zeile darf vor dem erwarteten Text eine Eingabeaufforderung enthalten ("Name: Hallo Ada"). */
    private static boolean lineMatches(String line, String exp) {
        if (line.equals(exp)) return true;
        if (!line.endsWith(exp)) return false;
        char before = line.charAt(line.length() - exp.length() - 1);
        return !Character.isLetterOrDigit(before) && before != '-';
    }
}
