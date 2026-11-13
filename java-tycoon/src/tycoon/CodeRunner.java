package tycoon;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;

/** Uebersetzt den Code mit dem echten Java-Compiler und startet ihn als eigenen Prozess. */
final class CodeRunner {
    record Problem(long line, String message, String tip) {}

    record Compiled(Path dir, List<Problem> problems) {
        boolean ok() {
            return dir != null;
        }
    }

    record Result(String stdout, String stderr, int exitCode, boolean timedOut, boolean flooded) {}

    static final int MAX_OUTPUT = 100_000;

    private static final Map<String, String> COMPILE_TIPS = Map.ofEntries(
            Map.entry("compiler.err.expected", "Hier fehlt ein Zeichen. Am häufigsten ist es das Semikolon ; am Ende einer Anweisung."),
            Map.entry("compiler.err.expected2", "Hier fehlt ein Zeichen. Prüfe Klammern und Semikolons in dieser Zeile."),
            Map.entry("compiler.err.expected3", "Hier fehlt ein Zeichen. Prüfe Klammern und Semikolons in dieser Zeile."),
            Map.entry("compiler.err.cant.resolve.location", "Java kennt diesen Namen nicht. Tippfehler? Groß-/Kleinschreibung? Wurde die Variable schon angelegt?"),
            Map.entry("compiler.err.cant.resolve", "Java kennt diesen Namen nicht. Tippfehler? Groß-/Kleinschreibung?"),
            Map.entry("compiler.err.cant.resolve.location.args", "Diese Methode gibt es so nicht. Stimmen Name, Schreibweise und die Werte in den Klammern?"),
            Map.entry("compiler.err.prob.found.req", "Der Wert passt nicht zum Datentyp. Zum Beispiel passt Text nicht in ein int."),
            Map.entry("compiler.err.missing.ret.stmt", "Die Methode verspricht einen Rückgabewert, aber es fehlt ein return."),
            Map.entry("compiler.err.var.might.not.have.been.initialized", "Die Variable hat noch keinen Wert. Gib ihr beim Anlegen einen, z. B. int x = 0;"),
            Map.entry("compiler.err.premature.eof", "Die Datei endet zu früh. Meistens fehlt eine schließende Klammer }."),
            Map.entry("compiler.err.unclosed.str.lit", "Ein Text wurde mit \" geöffnet, aber nicht wieder geschlossen."),
            Map.entry("compiler.err.already.defined", "Diesen Namen gibt es schon. Lass den Datentyp weg, wenn du nur einen neuen Wert zuweisen willst."),
            Map.entry("compiler.err.illegal.start.of.expr", "Hier steht etwas, das Java an dieser Stelle nicht erwartet. Oft fehlt davor eine Klammer."),
            Map.entry("compiler.err.not.stmt", "Das ist keine vollständige Anweisung. Fehlt eine Zuweisung oder ein Methodenaufruf?"),
            Map.entry("compiler.err.cant.apply.symbol", "Die Methode wird mit falschen Werten aufgerufen. Prüfe Anzahl und Datentypen in den Klammern."),
            Map.entry("compiler.err.class.public.should.be.in.file", "Nur die Klasse Main darf public sein. Schreib vor andere Klassen kein public."));

    private static final Map<String, String> RUNTIME_TIPS = Map.of(
            "InputMismatchException", "Die Eingabe passt nicht zum Datentyp, z. B. Text statt Zahl bei nextInt().",
            "NoSuchElementException", "Dein Programm wollte noch etwas einlesen, aber es gab keine Eingabe mehr.",
            "ArrayIndexOutOfBoundsException", "Zugriff außerhalb des Arrays. Gültig sind die Positionen 0 bis length - 1.",
            "ArithmeticException", "Rechenfehler, meistens eine Division durch 0.",
            "NullPointerException", "Du benutzt eine Variable, die noch auf kein Objekt zeigt (null).",
            "StringIndexOutOfBoundsException", "Zugriff außerhalb des Textes. Gültig sind die Positionen 0 bis length() - 1.",
            "NumberFormatException", "Dieser Text lässt sich nicht in eine Zahl umwandeln.",
            "StackOverflowError", "Eine Methode ruft sich endlos selbst auf.");

    static boolean compilerAvailable() {
        return ToolProvider.getSystemJavaCompiler() != null;
    }

    static Compiled compile(String source) throws IOException {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            return new Compiled(null, List.of(new Problem(-1,
                    "Kein Java-Compiler gefunden.",
                    "Starte das Spiel mit einem JDK (nicht nur einer JRE), Version 17 oder neuer.")));
        }
        Path dir = Files.createTempDirectory("code-tycoon");
        DiagnosticCollector<JavaFileObject> diags = new DiagnosticCollector<>();
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Main.java"), JavaFileObject.Kind.SOURCE) {
            @Override
            public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return source;
            }
        };
        boolean ok = compiler.getTask(null, null, diags,
                List.of("-d", dir.toString(), "-proc:none", "-Xlint:none"), null, List.of(file)).call();
        List<Problem> problems = new ArrayList<>();
        for (Diagnostic<? extends JavaFileObject> d : diags.getDiagnostics()) {
            if (d.getKind() != Diagnostic.Kind.ERROR) continue;
            problems.add(new Problem(d.getLineNumber(), d.getMessage(Locale.GERMAN), COMPILE_TIPS.get(d.getCode())));
        }
        if (ok && !Files.exists(dir.resolve("Main.class"))) {
            ok = false;
            problems.add(new Problem(-1, "Die Klasse Main fehlt.",
                    "Dein Programm braucht 'public class Main' mit einer main-Methode."));
        }
        if (!ok) {
            delete(dir);
            return new Compiled(null, problems);
        }
        return new Compiled(dir, problems);
    }

    static Process start(Path dir) throws IOException {
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        ProcessBuilder pb = new ProcessBuilder(java, "-Xmx128m", "-XX:TieredStopAtLevel=1",
                "-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8",
                "-cp", dir.toString(), "Main");
        pb.environment().remove("JAVA_TOOL_OPTIONS");
        pb.environment().remove("_JAVA_OPTIONS");
        pb.directory(dir.toFile());
        return pb.start();
    }

    /** Laesst das Programm mit fester Eingabe laufen (fuer die automatischen Tests). */
    static Result run(Path dir, String input, long timeoutMs) throws IOException, InterruptedException {
        Process p = start(dir);
        StringBuilder out = new StringBuilder();
        StringBuilder err = new StringBuilder();
        boolean[] flooded = {false};
        Thread t1 = pump(p.getInputStream(), out, p, flooded);
        Thread t2 = pump(p.getErrorStream(), err, p, flooded);
        try (OutputStream os = p.getOutputStream()) {
            os.write(input.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ignored) {
            // Programm hat die Eingabe nicht (ganz) gelesen
        }
        boolean finished = p.waitFor(timeoutMs, TimeUnit.MILLISECONDS);
        if (!finished) p.destroyForcibly();
        t1.join(2000);
        t2.join(2000);
        int code = finished ? p.exitValue() : -1;
        return new Result(out.toString(), err.toString(), code, !finished, flooded[0]);
    }

    private static Thread pump(InputStream in, StringBuilder into, Process p, boolean[] flooded) {
        Thread t = new Thread(() -> {
            try (Reader r = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                char[] buf = new char[4096];
                int n;
                while ((n = r.read(buf)) > 0) {
                    synchronized (into) {
                        into.append(buf, 0, n);
                        if (into.length() > MAX_OUTPUT) {
                            flooded[0] = true;
                            p.destroyForcibly();
                            return;
                        }
                    }
                }
            } catch (IOException ignored) {
                // Prozess beendet
            }
        });
        t.setDaemon(true);
        t.start();
        return t;
    }

    static String runtimeTip(String stderr) {
        for (var e : RUNTIME_TIPS.entrySet()) {
            if (stderr.contains(e.getKey())) return e.getValue();
        }
        return null;
    }

    static void delete(Path dir) {
        if (dir == null) return;
        try (Stream<Path> s = Files.walk(dir)) {
            s.sorted(Comparator.reverseOrder()).forEach(f -> f.toFile().delete());
        } catch (IOException ignored) {
            // Temp-Ordner bleibt liegen, kein Drama
        }
    }
}
