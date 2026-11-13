package tycoon;

import java.util.ArrayList;
import java.util.List;

/** Ein Kundenauftrag: Lektion, Aufgabe, Code-Vorlage und automatische Tests. */
final class Quest {
    /** exact = Ausgabe muss komplett stimmen; sonst muessen die erwarteten Zeilen in Reihenfolge vorkommen. */
    record Test(String input, String expected, boolean exact) {}

    record Rule(String regex, String message) {}

    final String id;
    final int chapter;
    final String title;
    final int reward;
    String client = "";
    String lesson = "";
    String task = "";
    String starter = "";
    String solution = "";
    final List<String> hints = new ArrayList<>();
    final List<Test> tests = new ArrayList<>();
    final List<Rule> rules = new ArrayList<>();

    Quest(String id, int chapter, String title, int reward) {
        this.id = id;
        this.chapter = chapter;
        this.title = title;
        this.reward = reward;
    }

    Quest client(String s) { client = s; return this; }
    Quest lesson(String s) { lesson = s; return this; }
    Quest task(String s) { task = s; return this; }
    Quest starter(String s) { starter = s; return this; }
    Quest solution(String s) { solution = s; return this; }
    Quest hint(String s) { hints.add(s); return this; }
    Quest exact(String expected) { tests.add(new Test("", expected, true)); return this; }
    Quest io(String input, String expected) { tests.add(new Test(input, expected, false)); return this; }
    Quest rule(String regex, String message) { rules.add(new Rule(regex, message)); return this; }
}
