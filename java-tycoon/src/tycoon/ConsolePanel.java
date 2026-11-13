package tycoon;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

/** Konsole: oben die Ausgabe des Programms (samt getippter Eingaben), unten das Eingabefeld. */
final class ConsolePanel extends JPanel {
    private static final int MAX_CHARS = 150_000;

    private final JTextPane out = new JTextPane();
    private final JTextField in = new JTextField();
    private final JLabel prompt = new JLabel(" Eingabe > ");
    private Consumer<String> onInput = s -> {};

    ConsolePanel() {
        super(new BorderLayout());
        setBackground(Theme.BORDER);
        out.setEditable(false);
        out.setFont(Theme.mono(14));
        out.setBackground(new Color(0x07070f));
        out.setForeground(Theme.TEXT);
        out.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));

        JLabel title = new JLabel(" KONSOLE");
        title.setFont(Theme.bold(12));
        title.setForeground(Theme.DIM);
        title.setOpaque(true);
        title.setBackground(Theme.PANEL);
        title.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        prompt.setFont(Theme.bold(14));
        prompt.setOpaque(true);
        prompt.setBackground(Theme.PANEL);
        in.setFont(Theme.mono(14));
        in.setBackground(new Color(0x0c1a12));
        in.setForeground(Theme.GREEN);
        in.setCaretColor(Theme.GREEN);
        in.setBorder(BorderFactory.createEmptyBorder(7, 6, 7, 6));
        in.addActionListener(e -> {
            String line = in.getText();
            in.setText("");
            onInput.accept(line);
        });
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(prompt, BorderLayout.WEST);
        bottom.add(in, BorderLayout.CENTER);

        add(title, BorderLayout.NORTH);
        add(Theme.scroll(out), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
        setWaiting(false);
    }

    void onInput(Consumer<String> handler) {
        onInput = handler;
    }

    /** Zeigt an, ob gerade ein Programm laeuft, das Eingaben annehmen kann. */
    void setWaiting(boolean running) {
        prompt.setForeground(running ? Theme.GREEN : Theme.DIM);
        in.setEnabled(running);
        in.setToolTipText(running ? "Tippe hier und drücke Enter" : "Starte dein Programm mit „Ausführen“, um etwas einzugeben");
        if (running) in.requestFocusInWindow();
    }

    void clear() {
        out.setText("");
    }

    void print(String text, Color color) {
        StyledDocument doc = out.getStyledDocument();
        SimpleAttributeSet a = new SimpleAttributeSet();
        StyleConstants.setForeground(a, color);
        try {
            doc.insertString(doc.getLength(), text, a);
            if (doc.getLength() > MAX_CHARS) doc.remove(0, doc.getLength() - MAX_CHARS);
        } catch (BadLocationException ignored) {
            // kann bei gueltigen Offsets nicht passieren
        }
        out.setCaretPosition(doc.getLength());
    }

    void println(String text, Color color) {
        print(text + "\n", color);
    }

    String text() {
        return out.getText();
    }
}
