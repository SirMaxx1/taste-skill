package tycoon;

/** Prueft ohne Oberflaeche, dass jede Musterloesung ihre Tests besteht und jede Vorlage durchfaellt. */
final class SelfTest {
    public static void main(String[] args) throws Exception {
        int failures = 0;
        for (Quest q : Quests.ALL) {
            String problem = verify(q, q.solution, true);
            if (problem == null) problem = verify(q, q.starter, false);
            System.out.println((problem == null ? "ok    " : "FEHLER") + " " + q.id + (problem == null ? "" : " -> " + problem));
            if (problem != null) failures++;
        }
        System.out.println(failures == 0 ? "Alle " + Quests.ALL.size() + " Quests in Ordnung." : failures + " Quests fehlerhaft.");
        System.exit(failures == 0 ? 0 : 1);
    }

    private static String verify(Quest q, String code, boolean shouldPass) throws Exception {
        boolean passed = true;
        String why = Judge.checkRules(q, code);
        if (why != null) passed = false;
        if (passed) {
            CodeRunner.Compiled c = CodeRunner.compile(code);
            if (!c.ok()) {
                passed = false;
                why = "Compilerfehler: " + c.problems();
            } else {
                for (Quest.Test t : q.tests) {
                    Judge.Outcome o = Judge.runTest(c.dir(), t);
                    if (!o.passed()) {
                        passed = false;
                        why = o.message() + " | Ausgabe: " + o.result().stdout() + o.result().stderr();
                        break;
                    }
                }
                CodeRunner.delete(c.dir());
            }
        }
        if (shouldPass && !passed) return "Musterlösung fällt durch: " + why;
        if (!shouldPass && passed) return "Vorlage besteht ohne Änderung";
        return null;
    }
}
