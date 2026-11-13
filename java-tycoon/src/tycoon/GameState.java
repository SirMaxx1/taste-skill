package tycoon;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

/** Der komplette Spielstand: Geld, Firmenstufe, geloeste Quests, gekaufte Ausstattung. */
final class GameState {
    record Item(String id, String name, String desc, int cost, double income, int minStage) {}

    static final String[] STAGE_NAMES = {"Garage", "Kellerbüro", "Loft", "Büroetage", "Pixel Tower"};
    static final int[] STAGE_COST = {0, 400, 1200, 2500, 5000};

    static final List<Item> ITEMS = List.of(
            new Item("plant", "Zimmerpflanze", "Gute Luft, gute Laune.", 60, 0.3, 0),
            new Item("coffee", "Kaffeemaschine", "Treibstoff für Entwickler.", 120, 0.6, 0),
            new Item("monitor", "Zweiter Monitor", "Doppelt so viel Code im Blick.", 220, 1.0, 0),
            new Item("whiteboard", "Whiteboard", "Für große Pläne.", 300, 1.5, 1),
            new Item("cat", "Bürokatze", "Fängt Bugs. Meistens.", 450, 2.0, 1),
            new Item("intern", "Praktikant", "Lernt schnell, tippt schneller.", 700, 3.5, 1),
            new Item("server", "Server-Rack", "Eigene Cloud im Büro.", 1500, 8.0, 2),
            new Item("senior", "Senior-Entwicklerin", "Kennt jeden Stacktrace.", 3000, 18.0, 3));

    double money = 0;
    int stage = 0;
    String company = "";
    String lastQuest = "";
    final Set<String> done = new LinkedHashSet<>();
    final Set<String> items = new LinkedHashSet<>();
    final Set<String> solutionSeen = new LinkedHashSet<>();

    private final Path dir;
    private final List<Runnable> listeners = new ArrayList<>();

    GameState() {
        String home = System.getProperty("codetycoon.home");
        dir = home != null ? Path.of(home) : Path.of(System.getProperty("user.home"), ".code-tycoon");
    }

    void onChange(Runnable r) {
        listeners.add(r);
    }

    void changed() {
        listeners.forEach(Runnable::run);
    }

    double incomePerSecond() {
        double sum = 0;
        for (Item i : ITEMS) {
            if (items.contains(i.id())) sum += i.income();
        }
        return sum;
    }

    boolean isUnlocked(Quest q) {
        if (q.chapter > stage) return false;
        int idx = Quests.ALL.indexOf(q);
        return idx == 0 || done.contains(Quests.ALL.get(idx - 1).id);
    }

    boolean chapterDone(int chapter) {
        return Quests.ALL.stream().filter(q -> q.chapter == chapter).allMatch(q -> done.contains(q.id));
    }

    boolean canMove() {
        return stage < STAGE_NAMES.length - 1 && chapterDone(stage) && money >= STAGE_COST[stage + 1];
    }

    int rewardFor(Quest q) {
        if (done.contains(q.id)) return 0;
        return solutionSeen.contains(q.id) ? q.reward / 2 : q.reward;
    }

    // ---------- Code der Spielerin / des Spielers ----------

    String loadCode(Quest q) {
        Path f = dir.resolve("code").resolve(q.id + ".java");
        try {
            if (Files.exists(f)) return Files.readString(f, StandardCharsets.UTF_8);
        } catch (IOException ignored) {
            // dann eben die Vorlage
        }
        return q.starter;
    }

    void saveCode(Quest q, String code) {
        try {
            Path f = dir.resolve("code").resolve(q.id + ".java");
            Files.createDirectories(f.getParent());
            Files.writeString(f, code, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Code konnte nicht gespeichert werden: " + e);
        }
    }

    // ---------- Spielstand ----------

    void load() {
        Path f = dir.resolve("save.properties");
        if (!Files.exists(f)) return;
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(f, StandardCharsets.UTF_8)) {
            p.load(r);
            money = Double.parseDouble(p.getProperty("money", "0"));
            stage = Math.max(0, Math.min(STAGE_NAMES.length - 1, Integer.parseInt(p.getProperty("stage", "0"))));
            company = p.getProperty("company", "");
            lastQuest = p.getProperty("lastQuest", "");
            split(p.getProperty("done", ""), done);
            split(p.getProperty("items", ""), items);
            split(p.getProperty("seen", ""), solutionSeen);
        } catch (IOException | NumberFormatException e) {
            System.err.println("Spielstand konnte nicht gelesen werden: " + e);
        }
    }

    void save() {
        Properties p = new Properties();
        p.setProperty("money", String.valueOf(money));
        p.setProperty("stage", String.valueOf(stage));
        p.setProperty("company", company);
        p.setProperty("lastQuest", lastQuest);
        p.setProperty("done", String.join(",", done));
        p.setProperty("items", String.join(",", items));
        p.setProperty("seen", String.join(",", solutionSeen));
        try {
            Files.createDirectories(dir);
            try (Writer w = Files.newBufferedWriter(dir.resolve("save.properties"), StandardCharsets.UTF_8)) {
                p.store(w, "Code Tycoon Spielstand");
            }
        } catch (IOException e) {
            System.err.println("Spielstand konnte nicht gespeichert werden: " + e);
        }
    }

    private static void split(String s, Set<String> into) {
        for (String part : s.split(",")) {
            if (!part.isBlank()) into.add(part.trim());
        }
    }
}
