package tycoon;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Startpunkt des Spiels. */
public final class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UIManager.put("ToolTip.background", Theme.PANEL2);
            UIManager.put("ToolTip.foreground", Theme.TEXT);
            UIManager.put("ToolTip.font", Theme.mono(12));

            if (!CodeRunner.compilerAvailable()) {
                JOptionPane.showMessageDialog(null,
                        "Code Tycoon braucht ein JDK (Java Development Kit) ab Version 17,\n"
                        + "damit dein Code übersetzt werden kann. Gefunden wurde nur eine JRE.\n\n"
                        + "Ein kostenloses JDK gibt es zum Beispiel unter https://adoptium.net",
                        "Kein Java-Compiler gefunden", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }

            GameState state = new GameState();
            state.load();
            if (state.company.isBlank()) {
                String name = JOptionPane.showInputDialog(null,
                        "Willkommen bei Code Tycoon!\n\n"
                        + "Du gründest eine Software-Firma in einer Garage und lernst dabei Java.\n"
                        + "Löse Aufträge, verdiene Geld und bau deine Firma aus.\n\n"
                        + "Wie soll deine Firma heißen?", "Pixel Soft");
                name = name == null || name.isBlank() ? "Pixel Soft" : name.strip();
                state.company = name.length() > 18 ? name.substring(0, 18) : name;
                state.save();
            }
            new GameFrame(state).setVisible(true);
        });
    }
}
