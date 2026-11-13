package tycoon;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

/** Das Hauptfenster: links Firma und Auftraege, in der Mitte Lektion und Aufgabe, rechts die IDE. */
final class GameFrame extends JFrame {
    private final GameState state;
    private final OfficeView office;
    private final CodeEditor editor = new CodeEditor();
    private final ConsolePanel console = new ConsolePanel();
    private final JEditorPane lessonPane = htmlPane();
    private final JEditorPane taskPane = htmlPane();
    private final JPanel questList = new JPanel();
    private final JPanel shopList = new JPanel();
    private final JLabel moneyLabel = new JLabel();
    private final JLabel incomeLabel = new JLabel();
    private final JLabel stageLabel = new JLabel();
    private final JLabel progressLabel = new JLabel();

    private final JButton runButton = new Theme.PixelButton("AUSFÜHREN", Theme.GREEN);
    private final JButton stopButton = new Theme.PixelButton("STOPP", Theme.RED);
    private final JButton submitButton = new Theme.PixelButton("ABGEBEN", Theme.GOLD);
    private final JButton hintButton = new Theme.PixelButton("TIPP", Theme.CYAN);
    private final JButton solutionButton = new Theme.PixelButton("LÖSUNG", Theme.PURPLE);
    private final JButton resetButton = new Theme.PixelButton("RESET", new Color(0x8f8db0));
    private final JButton nextButton = new Theme.PixelButton("WEITER >", Theme.ORANGE);

    private final ExecutorService worker = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "code-runner");
        t.setDaemon(true);
        return t;
    });
    private volatile Process process;
    private boolean busy;
    private Quest current;
    private int hintIndex;
    private String shopSignature = "";
    private long ticks;

    GameFrame(GameState state) {
        super("Code Tycoon");
        this.state = state;
        this.office = new OfficeView(state);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                shutdown();
            }
        });
        getContentPane().setBackground(Theme.BG);
        setLayout(new BorderLayout(4, 4));
        add(buildTopBar(), BorderLayout.NORTH);
        add(buildLeft(), BorderLayout.WEST);
        add(buildMain(), BorderLayout.CENTER);
        setSize(1440, 860);
        setMinimumSize(new Dimension(1100, 680));
        setLocationRelativeTo(null);

        console.onInput(this::sendInput);
        state.onChange(this::refresh);
        bindKey("F5", this::runProgram);
        bindKey("control ENTER", this::runProgram);
        bindKey("F6", this::submit);
        bindKey("control shift ENTER", this::submit);

        Quest start = Quests.byId(state.lastQuest);
        if (start == null || !state.isUnlocked(start)) start = firstOpenQuest();
        select(start);
        refresh();
        new Timer(100, e -> tick()).start();
    }

    // ------------------------------------------------------------------ Aufbau

    private static JEditorPane htmlPane() {
        JEditorPane p = new JEditorPane();
        HTMLEditorKit kit = new HTMLEditorKit();
        StyleSheet css = new StyleSheet();
        css.addRule("body { color: #e8e6f0; font-family: SansSerif; font-size: 13pt; margin: 8px 12px; }");
        css.addRule("h1 { color: #f7c948; font-family: Monospaced; font-size: 15pt; margin-top: 2px; margin-bottom: 4px; }");
        css.addRule("h2 { color: #5ad1e6; font-family: Monospaced; font-size: 13pt; margin-top: 14px; margin-bottom: 2px; }");
        css.addRule("p { margin-top: 5px; margin-bottom: 5px; }");
        css.addRule("pre { background-color: #0b0b1a; color: #9fe8a8; font-family: Monospaced; font-size: 12pt; padding: 7px; margin-top: 4px; margin-bottom: 6px; }");
        css.addRule("code { color: #f7c948; font-family: Monospaced; font-size: 12pt; }");
        css.addRule("ul { margin-left: 18px; margin-top: 4px; margin-bottom: 4px; }");
        css.addRule(".client { color: #b9b7d4; }");
        css.addRule(".dim { color: #8f8db0; }");
        kit.setStyleSheet(css);
        p.setEditorKit(kit);
        p.setEditable(false);
        p.setBackground(Theme.PANEL);
        return p;
    }

    private JComponent buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Theme.PANEL);
        bar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)));
        JLabel logo = new JLabel("CODE TYCOON");
        logo.setFont(Theme.bold(20));
        logo.setForeground(Theme.GOLD);
        stageLabel.setFont(Theme.bold(14));
        stageLabel.setForeground(Theme.TEXT);
        JPanel left = row(FlowLayout.LEFT, 18);
        left.add(logo);
        left.add(stageLabel);

        moneyLabel.setFont(Theme.bold(20));
        moneyLabel.setForeground(Theme.GOLD);
        incomeLabel.setFont(Theme.bold(14));
        incomeLabel.setForeground(Theme.GREEN);
        progressLabel.setFont(Theme.bold(14));
        progressLabel.setForeground(Theme.CYAN);
        JPanel right = row(FlowLayout.RIGHT, 22);
        right.add(progressLabel);
        right.add(incomeLabel);
        right.add(moneyLabel);
        bar.add(left, BorderLayout.WEST);
        bar.add(right, BorderLayout.EAST);
        return bar;
    }

    private static JPanel row(int align, int gap) {
        JPanel p = new JPanel(new FlowLayout(align, gap, 0));
        p.setOpaque(false);
        return p;
    }

    private JComponent buildLeft() {
        JPanel left = new JPanel(new BorderLayout(0, 4));
        left.setBackground(Theme.BG);
        left.setPreferredSize(new Dimension(OfficeView.W * 2 + 12, 100));
        left.setBorder(BorderFactory.createEmptyBorder(0, 4, 4, 0));

        JPanel officeBox = new JPanel(new BorderLayout());
        officeBox.setBorder(Theme.pixelBorder());
        officeBox.add(office);
        left.add(officeBox, BorderLayout.NORTH);

        CardLayout cards = new CardLayout();
        JPanel cardPanel = new JPanel(cards);
        questList.setLayout(new BoxLayout(questList, BoxLayout.Y_AXIS));
        questList.setBackground(Theme.PANEL);
        shopList.setLayout(new BoxLayout(shopList, BoxLayout.Y_AXIS));
        shopList.setBackground(Theme.PANEL);
        cardPanel.add(Theme.scroll(questList), "quests");
        cardPanel.add(Theme.scroll(shopList), "shop");

        JButton questsTab = new Theme.PixelButton("AUFTRÄGE", Theme.GOLD);
        JButton shopTab = new Theme.PixelButton("FIRMA AUSBAUEN", Theme.CYAN);
        questsTab.addActionListener(e -> cards.show(cardPanel, "quests"));
        shopTab.addActionListener(e -> cards.show(cardPanel, "shop"));
        JPanel tabs = new JPanel(new GridLayout(1, 2, 4, 0));
        tabs.setOpaque(false);
        tabs.add(questsTab);
        tabs.add(shopTab);

        JPanel lower = new JPanel(new BorderLayout(0, 4));
        lower.setOpaque(false);
        lower.add(tabs, BorderLayout.NORTH);
        cardPanel.setBorder(Theme.pixelBorder());
        lower.add(cardPanel, BorderLayout.CENTER);
        left.add(lower, BorderLayout.CENTER);
        return left;
    }

    private JComponent buildMain() {
        JPanel lessonBox = titled("LEKTION", Theme.scroll(lessonPane));
        JPanel taskBox = titled("DEINE AUFGABE", Theme.scroll(taskPane));
        JSplitPane docs = split(JSplitPane.VERTICAL_SPLIT, lessonBox, taskBox, 0.58);

        JPanel toolbar = new JPanel(new GridLayout(1, 7, 4, 0));
        toolbar.setBackground(Theme.PANEL);
        toolbar.setBorder(BorderFactory.createEmptyBorder(5, 6, 5, 6));
        for (JButton b : List.of(runButton, stopButton, submitButton, hintButton, solutionButton, resetButton, nextButton)) {
            toolbar.add(b);
        }
        runButton.setToolTipText("Programm starten (F5 oder Strg+Enter)");
        submitButton.setToolTipText("Lösung prüfen lassen und Lohn kassieren (F6)");
        stopButton.setToolTipText("Laufendes Programm beenden");
        hintButton.setToolTipText("Einen Tipp anzeigen (kostenlos)");
        solutionButton.setToolTipText("Musterlösung ansehen (halbiert den Lohn)");
        resetButton.setToolTipText("Code auf die Vorlage zurücksetzen");
        nextButton.setToolTipText("Zum nächsten Auftrag");
        runButton.addActionListener(e -> runProgram());
        stopButton.addActionListener(e -> stopProgram());
        submitButton.addActionListener(e -> submit());
        hintButton.addActionListener(e -> showHint());
        solutionButton.addActionListener(e -> showSolution());
        resetButton.addActionListener(e -> resetCode());
        nextButton.addActionListener(e -> goNext());

        JPanel editorBox = new JPanel(new BorderLayout());
        editorBox.add(toolbar, BorderLayout.NORTH);
        editorBox.add(editor, BorderLayout.CENTER);
        editorBox.setBorder(Theme.pixelBorder());
        console.setBorder(Theme.pixelBorder());
        JSplitPane ide = split(JSplitPane.VERTICAL_SPLIT, editorBox, console, 0.6);

        JSplitPane main = split(JSplitPane.HORIZONTAL_SPLIT, docs, ide, 0.34);
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(Theme.BG);
        wrap.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 4));
        wrap.add(main);
        return wrap;
    }

    private static JSplitPane split(int orientation, JComponent a, JComponent b, double weight) {
        JSplitPane sp = new JSplitPane(orientation, a, b);
        sp.setUI(new javax.swing.plaf.basic.BasicSplitPaneUI());
        sp.setResizeWeight(weight);
        sp.setBorder(null);
        sp.setDividerSize(6);
        sp.setBackground(Theme.BG);
        sp.setContinuousLayout(true);
        if (sp.getUI() instanceof javax.swing.plaf.basic.BasicSplitPaneUI ui) {
            ui.getDivider().setBorder(null);
            ui.getDivider().setBackground(Theme.BG);
        }
        a.setMinimumSize(new Dimension(200, 120));
        b.setMinimumSize(new Dimension(200, 120));
        return sp;
    }

    private static JPanel titled(String title, JComponent content) {
        JLabel l = new JLabel(" " + title);
        l.setFont(Theme.bold(12));
        l.setForeground(Theme.DIM);
        l.setOpaque(true);
        l.setBackground(Theme.PANEL2);
        l.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        JPanel p = new JPanel(new BorderLayout());
        p.add(l, BorderLayout.NORTH);
        p.add(content, BorderLayout.CENTER);
        p.setBorder(Theme.pixelBorder());
        return p;
    }

    private void bindKey(String key, Runnable action) {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key);
        getRootPane().getActionMap().put(key, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    // ------------------------------------------------------------------ Spielschleife

    private static String euro(double amount) {
        return String.format(Locale.GERMANY, "%,d €", (long) Math.floor(amount));
    }

    private void tick() {
        ticks++;
        state.money += state.incomePerSecond() * 0.1;
        office.tick();
        moneyLabel.setText(euro(state.money));
        String sig = shopSignature();
        if (!sig.equals(shopSignature)) {
            shopSignature = sig;
            rebuildShop();
        }
        if (ticks % 100 == 0) state.save();
    }

    private String shopSignature() {
        StringBuilder sb = new StringBuilder().append(state.stage).append(state.items).append(state.chapterDone(state.stage));
        for (GameState.Item i : GameState.ITEMS) sb.append(state.money >= i.cost() ? '1' : '0');
        return sb.append(state.canMove()).toString();
    }

    private void refresh() {
        moneyLabel.setText(euro(state.money));
        incomeLabel.setText(String.format(Locale.GERMANY, "+%.1f €/s", state.incomePerSecond()));
        String name = state.company.isBlank() ? "Pixel Soft" : state.company;
        stageLabel.setText(name + " · " + GameState.STAGE_NAMES[state.stage]);
        progressLabel.setText("Aufträge " + state.done.size() + "/" + Quests.ALL.size());
        rebuildQuests();
        rebuildShop();
        updateButtons();
    }

    private void updateButtons() {
        boolean running = process != null;
        runButton.setEnabled(!busy);
        submitButton.setEnabled(!busy);
        stopButton.setEnabled(running);
        Quest next = nextQuest();
        nextButton.setEnabled(current != null && state.done.contains(current.id) && next != null && state.isUnlocked(next));
        hintButton.setEnabled(current != null && !current.hints.isEmpty());
    }

    private Quest firstOpenQuest() {
        for (Quest q : Quests.ALL) {
            if (state.isUnlocked(q) && !state.done.contains(q.id)) return q;
        }
        Quest last = Quests.ALL.get(0);
        for (Quest q : Quests.ALL) {
            if (state.isUnlocked(q)) last = q;
        }
        return last;
    }

    private Quest nextQuest() {
        int i = Quests.ALL.indexOf(current);
        return i >= 0 && i + 1 < Quests.ALL.size() ? Quests.ALL.get(i + 1) : null;
    }

    private void select(Quest q) {
        if (q == null || !state.isUnlocked(q)) return;
        if (current != null) state.saveCode(current, editor.getText());
        stopProgram();
        current = q;
        hintIndex = 0;
        state.lastQuest = q.id;
        editor.setText(state.loadCode(q));
        int nr = Quests.ALL.indexOf(q) + 1;
        lessonPane.setText("<html><body><h1>" + Markup.esc(q.title) + "</h1><p class='client'>"
                + Markup.esc(q.client) + "</p>" + Markup.html(q.lesson) + "</body></html>");
        lessonPane.setCaretPosition(0);
        String pay = state.done.contains(q.id) ? "Bereits erledigt – du kannst hier frei weiter üben."
                : "Lohn: " + euro(state.rewardFor(q));
        taskPane.setText("<html><body>" + Markup.html(q.task) + "<p class='dim'>" + pay + "</p></body></html>");
        taskPane.setCaretPosition(0);
        console.clear();
        console.println("Auftrag " + nr + ": " + q.title, Theme.GOLD);
        console.println("AUSFÜHREN startet dein Programm. ABGEBEN prüft die Lösung.", Theme.DIM);
        rebuildQuests();
        updateButtons();
        editor.focus();
    }

    private void goNext() {
        Quest next = nextQuest();
        if (next != null && state.isUnlocked(next)) select(next);
    }

    // ------------------------------------------------------------------ Listen links

    private void rebuildQuests() {
        questList.removeAll();
        int chapter = -1;
        for (Quest q : Quests.ALL) {
            if (q.chapter != chapter) {
                chapter = q.chapter;
                JLabel head = new JLabel(Quests.CHAPTERS[chapter]);
                head.setFont(Theme.bold(12));
                head.setForeground(chapter <= state.stage ? Theme.CYAN : Theme.DIM);
                head.setBorder(BorderFactory.createEmptyBorder(10, 8, 4, 8));
                head.setAlignmentX(Component.LEFT_ALIGNMENT);
                questList.add(head);
                if (chapter > state.stage) {
                    JLabel lock = new JLabel("Umzug nötig: " + GameState.STAGE_NAMES[chapter]);
                    lock.setFont(Theme.mono(12));
                    lock.setForeground(Theme.DIM);
                    lock.setBorder(BorderFactory.createEmptyBorder(0, 8, 2, 8));
                    lock.setAlignmentX(Component.LEFT_ALIGNMENT);
                    questList.add(lock);
                }
            }
            questList.add(new QuestRow(q));
        }
        questList.add(Box.createVerticalGlue());
        questList.revalidate();
        questList.repaint();
    }

    private final class QuestRow extends JComponent {
        private final Quest quest;

        QuestRow(Quest quest) {
            this.quest = quest;
            setAlignmentX(Component.LEFT_ALIGNMENT);
            setPreferredSize(new Dimension(300, 30));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            if (state.isUnlocked(quest)) {
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        select(quest);
                    }
                });
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            boolean done = state.done.contains(quest.id);
            boolean open = state.isUnlocked(quest);
            if (quest == current) {
                g.setColor(Theme.PANEL2);
                g.fillRect(0, 0, getWidth(), getHeight());
                g.setColor(Theme.GOLD);
                g.fillRect(0, 0, 4, getHeight());
            }
            int x = 12, y = 9;
            g.setColor(Theme.BORDER);
            g.fillRect(x, y, 12, 12);
            g.setColor(done ? Theme.GREEN : open ? Theme.GOLD : new Color(0x4a4a66));
            g.fillRect(x + 2, y + 2, 8, 8);
            g.setColor(Theme.BORDER);
            if (done) {
                g.fillRect(x + 3, y + 6, 2, 2);
                g.fillRect(x + 5, y + 7, 2, 2);
                g.fillRect(x + 7, y + 4, 2, 3);
            } else if (!open) {
                g.fillRect(x + 4, y + 5, 4, 4);
            }
            g.setFont(open ? Theme.bold(13) : Theme.mono(13));
            g.setColor(open ? Theme.TEXT : Theme.DIM);
            g.drawString(quest.title, 34, 20);
            String pay = done ? "erledigt" : euro(quest.reward);
            g.setFont(Theme.mono(12));
            g.setColor(done ? Theme.GREEN : open ? Theme.GOLD : Theme.DIM);
            g.drawString(pay, getWidth() - 10 - g.getFontMetrics().stringWidth(pay), 20);
        }
    }

    private void rebuildShop() {
        shopList.removeAll();
        if (state.stage < GameState.STAGE_NAMES.length - 1) {
            int next = state.stage + 1;
            boolean ready = state.chapterDone(state.stage);
            String desc = ready ? "Schaltet " + Quests.CHAPTERS[next] + " frei."
                    : "Löse erst alle Aufträge aus Kapitel " + (state.stage + 1) + ".";
            JButton b = new Theme.PixelButton(euro(GameState.STAGE_COST[next]), Theme.GOLD);
            b.setEnabled(state.canMove());
            b.addActionListener(e -> moveUp());
            shopList.add(shopRow("UMZUG: " + GameState.STAGE_NAMES[next], desc, Theme.GOLD, b));
        } else {
            String desc = state.done.size() == Quests.ALL.size() ? "Börsengang geschafft. Du bist Java-Tycoon!"
                    : "Letzte Station. Löse das Finale für den Börsengang.";
            shopList.add(shopRow("PIXEL TOWER", desc, Theme.GOLD, null));
        }
        for (GameState.Item item : GameState.ITEMS) {
            String desc = item.desc() + String.format(Locale.GERMANY, "  +%.1f €/s", item.income());
            JComponent right;
            if (state.items.contains(item.id())) {
                right = tag("GEKAUFT", Theme.GREEN);
            } else if (item.minStage() > state.stage) {
                right = tag("ab " + GameState.STAGE_NAMES[item.minStage()], Theme.DIM);
            } else {
                JButton b = new Theme.PixelButton(euro(item.cost()), Theme.CYAN);
                b.setEnabled(state.money >= item.cost());
                b.addActionListener(e -> buy(item));
                right = b;
            }
            shopList.add(shopRow(item.name(), desc, Theme.TEXT, right));
        }
        shopList.add(Box.createVerticalGlue());
        shopList.revalidate();
        shopList.repaint();
    }

    private static JLabel tag(String text, Color c) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.bold(12));
        l.setForeground(c);
        return l;
    }

    private static JPanel shopRow(String name, String desc, Color nameColor, JComponent right) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        row.setBackground(Theme.PANEL);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.BG),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        JLabel n = new JLabel(name);
        n.setFont(Theme.bold(13));
        n.setForeground(nameColor);
        JLabel d = new JLabel(desc);
        d.setFont(new java.awt.Font(java.awt.Font.SANS_SERIF, java.awt.Font.PLAIN, 12));
        d.setForeground(Theme.DIM);
        JPanel text = new JPanel(new GridLayout(2, 1, 0, 2));
        text.setOpaque(false);
        text.add(n);
        text.add(d);
        row.add(text, BorderLayout.CENTER);
        if (right != null) row.add(right, BorderLayout.EAST);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        return row;
    }

    private void buy(GameState.Item item) {
        if (state.items.contains(item.id()) || state.money < item.cost()) return;
        state.money -= item.cost();
        state.items.add(item.id());
        office.pop(item.name() + "!", Theme.CYAN);
        state.save();
        state.changed();
    }

    private void moveUp() {
        if (!state.canMove()) return;
        state.stage++;
        state.money -= GameState.STAGE_COST[state.stage];
        office.pop("Umzug!", Theme.GOLD);
        state.save();
        state.changed();
        console.println("\nUmzug ins " + GameState.STAGE_NAMES[state.stage] + "! " + Quests.CHAPTERS[state.stage] + " ist freigeschaltet.", Theme.GOLD);
    }

    // ------------------------------------------------------------------ Ausfuehren

    private void ui(Runnable r) {
        SwingUtilities.invokeLater(r);
    }

    private void setBusy(boolean b) {
        busy = b;
        updateButtons();
    }

    private void showProblems(CodeRunner.Compiled c) {
        Set<Integer> lines = new HashSet<>();
        console.println("Der Compiler hat " + c.problems().size() + " Fehler gefunden:\n", Theme.RED);
        for (CodeRunner.Problem p : c.problems()) {
            if (p.line() > 0) lines.add((int) p.line());
            console.println((p.line() > 0 ? "Zeile " + p.line() + ": " : "") + p.message(), Theme.RED);
            if (p.tip() != null) console.println("  Tipp: " + p.tip(), Theme.GOLD);
        }
        console.println("\nKeine Sorge – Compilerfehler gehören dazu. Beginne mit dem ersten Fehler.", Theme.DIM);
        editor.setErrorLines(lines);
    }

    private void runProgram() {
        if (busy || current == null) return;
        String code = editor.getText();
        state.saveCode(current, code);
        console.clear();
        console.println("Übersetze Main.java …", Theme.DIM);
        setBusy(true);
        worker.submit(() -> {
            CodeRunner.Compiled c = null;
            try {
                c = CodeRunner.compile(code);
                if (!c.ok()) {
                    CodeRunner.Compiled failed = c;
                    ui(() -> showProblems(failed));
                    return;
                }
                Process p = CodeRunner.start(c.dir());
                process = p;
                ui(() -> {
                    console.clear();
                    console.println("Programm läuft. Eingaben tippst du unten ein.\n", Theme.DIM);
                    console.setWaiting(true);
                    updateButtons();
                });
                AtomicInteger budget = new AtomicInteger(CodeRunner.MAX_OUTPUT);
                StringBuffer errors = new StringBuffer();
                Thread t1 = pump(p, p.getInputStream(), Theme.TEXT, budget, null);
                Thread t2 = pump(p, p.getErrorStream(), Theme.RED, budget, errors);
                int exit = p.waitFor();
                t1.join(1500);
                t2.join(1500);
                boolean flooded = budget.get() <= 0;
                ui(() -> {
                    if (flooded) {
                        console.println("\nAbgebrochen: Dein Programm gibt endlos Text aus. Prüfe die Schleifenbedingung.", Theme.GOLD);
                    } else {
                        String tip = CodeRunner.runtimeTip(errors.toString());
                        if (tip != null) console.println("\nTipp: " + tip, Theme.GOLD);
                        console.println("\nProgramm beendet" + (exit == 0 ? "." : " (Fehlercode " + exit + ")."), Theme.DIM);
                    }
                });
            } catch (IOException e) {
                ui(() -> console.println("Das Programm konnte nicht gestartet werden: " + e.getMessage(), Theme.RED));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                process = null;
                if (c != null) CodeRunner.delete(c.dir());
                ui(() -> {
                    console.setWaiting(false);
                    setBusy(false);
                });
            }
        });
    }

    private Thread pump(Process p, InputStream in, Color color, AtomicInteger budget, StringBuffer copy) {
        Thread t = new Thread(() -> {
            try (Reader r = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                char[] buf = new char[2048];
                int n;
                while ((n = r.read(buf)) > 0) {
                    String chunk = new String(buf, 0, n).replace("\r", "");
                    if (copy != null) copy.append(chunk);
                    if (budget.addAndGet(-n) <= 0) {
                        p.destroyForcibly();
                        return;
                    }
                    ui(() -> console.print(chunk, color));
                }
            } catch (IOException ignored) {
                // Prozess beendet
            }
        });
        t.setDaemon(true);
        t.start();
        return t;
    }

    private void sendInput(String line) {
        Process p = process;
        if (p == null || !p.isAlive()) return;
        console.println(line, Theme.GREEN);
        try {
            OutputStream os = p.getOutputStream();
            os.write((line + "\n").getBytes(StandardCharsets.UTF_8));
            os.flush();
        } catch (IOException e) {
            console.println("(Das Programm nimmt keine Eingabe mehr an.)", Theme.DIM);
        }
    }

    private void stopProgram() {
        Process p = process;
        if (p != null) {
            p.destroyForcibly();
            console.println("\nProgramm gestoppt.", Theme.GOLD);
        }
    }

    // ------------------------------------------------------------------ Abgeben

    private void submit() {
        if (busy || current == null) return;
        Quest quest = current;
        String code = editor.getText();
        state.saveCode(quest, code);
        console.clear();
        String ruleProblem = Judge.checkRules(quest, code);
        if (ruleProblem != null) {
            console.println("Noch nicht ganz:", Theme.GOLD);
            console.println(ruleProblem, Theme.TEXT);
            return;
        }
        console.println("Prüfe deine Lösung …", Theme.DIM);
        setBusy(true);
        worker.submit(() -> {
            CodeRunner.Compiled c = null;
            try {
                c = CodeRunner.compile(code);
                if (!c.ok()) {
                    CodeRunner.Compiled failed = c;
                    ui(() -> showProblems(failed));
                    return;
                }
                int n = quest.tests.size();
                for (int i = 0; i < n; i++) {
                    Judge.Outcome o = Judge.runTest(c.dir(), quest.tests.get(i));
                    int nr = i + 1;
                    ui(() -> printOutcome(o, nr, n));
                    if (!o.passed()) return;
                }
                ui(() -> complete(quest));
            } catch (IOException e) {
                ui(() -> console.println("Die Prüfung konnte nicht gestartet werden: " + e.getMessage(), Theme.RED));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                if (c != null) CodeRunner.delete(c.dir());
                ui(() -> setBusy(false));
            }
        });
    }

    private void printOutcome(Judge.Outcome o, int nr, int total) {
        console.println("\n--- Test " + nr + " von " + total + " ---", Theme.CYAN);
        if (!o.test().input().isBlank()) {
            console.println("Eingabe:", Theme.DIM);
            console.println(o.test().input().stripTrailing(), Theme.GREEN);
        }
        console.println("Ausgabe:", Theme.DIM);
        String out = o.result().stdout().stripTrailing();
        console.println(out.isEmpty() ? "(keine Ausgabe)" : out, Theme.TEXT);
        if (!o.result().stderr().isBlank()) {
            console.println(o.result().stderr().stripTrailing(), Theme.RED);
            String tip = CodeRunner.runtimeTip(o.result().stderr());
            if (tip != null) console.println("Tipp: " + tip, Theme.GOLD);
        }
        if (o.passed()) {
            console.println("[OK] bestanden", Theme.GREEN);
        } else {
            console.println("[X] " + o.message(), Theme.RED);
            console.println("Erwartet:", Theme.DIM);
            console.println(o.test().expected().stripTrailing(), Theme.CYAN);
        }
    }

    private void complete(Quest quest) {
        int reward = state.rewardFor(quest);
        boolean first = state.done.add(quest.id);
        console.println("", Theme.TEXT);
        if (!first) {
            console.println("Alle Tests bestanden! (Dieser Auftrag war schon bezahlt.)", Theme.GREEN);
        } else {
            state.money += reward;
            office.pop("+" + euro(reward), Theme.GOLD);
            console.println("AUFTRAG ERLEDIGT! Der Kunde zahlt " + euro(reward) + ".", Theme.GOLD);
            if (state.done.size() == Quests.ALL.size()) {
                console.println("\nDu hast alle Aufträge gelöst. " + (state.company.isBlank() ? "Pixel Soft" : state.company)
                        + " geht an die Börse – und du kannst Java!", Theme.GREEN);
            } else if (state.chapterDone(quest.chapter) && quest.chapter == state.stage) {
                console.println("Kapitel abgeschlossen! Unter FIRMA AUSBAUEN kannst du jetzt umziehen ("
                        + euro(GameState.STAGE_COST[state.stage + 1]) + "), um das nächste Kapitel freizuschalten.", Theme.CYAN);
            } else {
                console.println("Mit WEITER geht es zum nächsten Auftrag.", Theme.DIM);
            }
        }
        state.save();
        state.changed();
    }

    // ------------------------------------------------------------------ Hilfen

    private void showHint() {
        if (current == null || current.hints.isEmpty()) return;
        int i = Math.min(hintIndex, current.hints.size() - 1);
        console.println("\nTipp " + (i + 1) + " von " + current.hints.size() + ": " + current.hints.get(i), Theme.GOLD);
        hintIndex++;
    }

    private void showSolution() {
        if (current == null) return;
        if (!state.done.contains(current.id) && !state.solutionSeen.contains(current.id)) {
            int ok = JOptionPane.showConfirmDialog(this,
                    "Wenn du die Musterlösung ansiehst, zahlt der Kunde nur den halben Lohn.\n"
                    + "Probier vorher die Tipps aus. Lösung trotzdem ansehen?",
                    "Musterlösung", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (ok != JOptionPane.YES_OPTION) return;
            state.solutionSeen.add(current.id);
            state.save();
            select(current);
        }
        JTextArea area = new JTextArea(current.solution.strip(), 24, 64);
        area.setFont(Theme.mono(14));
        area.setEditable(false);
        area.setBackground(Theme.EDITOR);
        area.setForeground(Theme.TEXT);
        area.setCaretPosition(0);
        JOptionPane.showMessageDialog(this, new JScrollPane(area),
                "Musterlösung – am meisten lernst du, wenn du sie abtippst statt kopierst", JOptionPane.PLAIN_MESSAGE);
    }

    private void resetCode() {
        if (current == null) return;
        int ok = JOptionPane.showConfirmDialog(this, "Deinen Code für diesen Auftrag verwerfen und die Vorlage laden?",
                "Zurücksetzen", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            editor.setText(current.starter);
            state.saveCode(current, current.starter);
        }
    }

    private void shutdown() {
        if (current != null) state.saveCode(current, editor.getText());
        Process p = process;
        if (p != null) p.destroyForcibly();
        state.save();
        dispose();
        System.exit(0);
    }
}
