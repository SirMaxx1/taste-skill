package tycoon;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import javax.swing.undo.UndoManager;

/** Code-Editor mit Zeilennummern, Syntaxfarben, Auto-Einrueckung und Undo. */
final class CodeEditor extends JPanel {
    private static final Pattern TOKENS = Pattern.compile(
            "(?<comment>//[^\\n]*|/\\*(?s:.*?)(?:\\*/|\\z))"
            + "|(?<string>\"(?:\\\\.|[^\"\\\\\\n])*\"?|'(?:\\\\.|[^'\\\\\\n])*'?)"
            + "|(?<number>\\b\\d+(?:\\.\\d+)?\\b)"
            + "|(?<keyword>\\b(?:public|private|static|void|class|new|return|if|else|for|while|do|break|continue|"
            + "import|package|final|this|true|false|null|switch|case|default|extends|implements|try|catch|throw|throws)\\b)"
            + "|(?<type>\\b(?:int|double|boolean|char|long|float|byte|short|var|[A-Z][A-Za-z0-9_]*)\\b)");

    private final JTextPane pane = new JTextPane() {
        @Override
        public boolean getScrollableTracksViewportWidth() {
            return getUI().getPreferredSize(this).width <= getParent().getSize().width;
        }
    };
    private final UndoManager undo = new UndoManager();
    private final Set<Integer> errorLines = new HashSet<>();
    private final Gutter gutter = new Gutter();
    private boolean highlighting;

    CodeEditor() {
        super(new BorderLayout());
        pane.setFont(Theme.mono(15));
        pane.setBackground(Theme.EDITOR);
        pane.setForeground(Theme.TEXT);
        pane.setCaretColor(Theme.GOLD);
        pane.setSelectionColor(new Color(0x3a3a78));
        pane.setSelectedTextColor(Theme.TEXT);
        pane.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));

        JScrollPane sp = Theme.scroll(pane);
        sp.setRowHeaderView(gutter);
        add(sp, BorderLayout.CENTER);

        pane.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { textChanged(); }
            public void removeUpdate(DocumentEvent e) { textChanged(); }
            public void changedUpdate(DocumentEvent e) {}
        });
        pane.getDocument().addUndoableEditListener(e -> {
            if (!highlighting) undo.addEdit(e.getEdit());
        });

        bind("control Z", () -> { if (undo.canUndo()) undo.undo(); });
        bind("control Y", () -> { if (undo.canRedo()) undo.redo(); });
        bind("meta Z", () -> { if (undo.canUndo()) undo.undo(); });
        bind("TAB", () -> pane.replaceSelection("    "));
        bind("ENTER", this::newline);
        pane.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (e.getKeyChar() == '}') dedentBeforeBrace();
            }
        });
    }

    private void bind(String key, Runnable action) {
        pane.getInputMap().put(KeyStroke.getKeyStroke(key), key);
        pane.getActionMap().put(key, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    String getText() {
        return pane.getText().replace("\r", "");
    }

    void setText(String text) {
        pane.setText(text);
        pane.setCaretPosition(0);
        undo.discardAllEdits();
        setErrorLines(Set.of());
    }

    void setErrorLines(Set<Integer> lines) {
        errorLines.clear();
        errorLines.addAll(lines);
        gutter.repaint();
    }

    void focus() {
        pane.requestFocusInWindow();
    }

    JComponent textComponent() {
        return pane;
    }

    private void textChanged() {
        if (highlighting) return;
        if (!errorLines.isEmpty()) errorLines.clear();
        SwingUtilities.invokeLater(() -> {
            highlight();
            gutter.revalidate();
            gutter.repaint();
        });
    }

    private void newline() {
        try {
            int pos = pane.getCaretPosition();
            String text = pane.getDocument().getText(0, pos);
            String line = text.substring(text.lastIndexOf('\n') + 1);
            StringBuilder indent = new StringBuilder();
            for (char c : line.toCharArray()) {
                if (c != ' ') break;
                indent.append(' ');
            }
            if (line.stripTrailing().endsWith("{")) indent.append("    ");
            pane.replaceSelection("\n" + indent);
        } catch (BadLocationException ignored) {
            pane.replaceSelection("\n");
        }
    }

    private void dedentBeforeBrace() {
        try {
            int pos = pane.getCaretPosition();
            String text = pane.getDocument().getText(0, pos);
            String line = text.substring(text.lastIndexOf('\n') + 1);
            if (line.isBlank() && line.length() >= 4 && pane.getSelectedText() == null) {
                pane.getDocument().remove(pos - 4, 4);
            }
        } catch (BadLocationException ignored) {
            // dann eben ohne Ausruecken
        }
    }

    private static SimpleAttributeSet color(Color c) {
        SimpleAttributeSet a = new SimpleAttributeSet();
        StyleConstants.setForeground(a, c);
        return a;
    }

    private static final SimpleAttributeSet PLAIN = color(Theme.TEXT), COMMENT = color(new Color(0x6f7a99)),
            STRING = color(Theme.GREEN), NUMBER = color(Theme.ORANGE), KEYWORD = color(Theme.PURPLE), TYPE = color(Theme.CYAN);

    private void highlight() {
        highlighting = true;
        try {
            StyledDocument doc = pane.getStyledDocument();
            String text = doc.getText(0, doc.getLength());
            doc.setCharacterAttributes(0, text.length(), PLAIN, true);
            Matcher m = TOKENS.matcher(text);
            while (m.find()) {
                SimpleAttributeSet a = m.group("comment") != null ? COMMENT
                        : m.group("string") != null ? STRING
                        : m.group("number") != null ? NUMBER
                        : m.group("keyword") != null ? KEYWORD : TYPE;
                doc.setCharacterAttributes(m.start(), m.end() - m.start(), a, true);
            }
        } catch (BadLocationException ignored) {
            // naechster Tastendruck faerbt neu
        } finally {
            highlighting = false;
        }
    }

    private final class Gutter extends JComponent {
        @Override
        public Dimension getPreferredSize() {
            return new Dimension(44, pane.getPreferredSize().height);
        }

        @Override
        protected void paintComponent(Graphics g) {
            g.setColor(Theme.PANEL);
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setFont(pane.getFont());
            var fm = g.getFontMetrics();
            int lines = getText().split("\n", -1).length;
            int lh = fm.getHeight();
            var clip = g.getClipBounds();
            for (int i = 1; i <= lines; i++) {
                int top = 6 + (i - 1) * lh;
                if (top + lh < clip.y || top > clip.y + clip.height) continue;
                boolean err = errorLines.contains(i);
                if (err) {
                    g.setColor(new Color(0x7a2233));
                    g.fillRect(0, top, getWidth(), lh);
                }
                String s = String.valueOf(i);
                g.setColor(err ? Color.WHITE : Theme.DIM);
                g.drawString(s, getWidth() - 8 - fm.stringWidth(s), top + fm.getAscent());
            }
        }
    }
}
