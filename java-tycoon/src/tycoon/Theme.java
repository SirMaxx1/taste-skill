package tycoon;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicScrollBarUI;

/** Farben, Schriften und kleine Pixel-Look-Bausteine fuer die Oberflaeche. */
final class Theme {
    static final Color BG = new Color(0x15152a);
    static final Color PANEL = new Color(0x20203c);
    static final Color PANEL2 = new Color(0x2c2c52);
    static final Color EDITOR = new Color(0x101022);
    static final Color BORDER = new Color(0x08080f);
    static final Color TEXT = new Color(0xe8e6f0);
    static final Color DIM = new Color(0x8f8db0);
    static final Color GOLD = new Color(0xf7c948);
    static final Color GREEN = new Color(0x6be585);
    static final Color RED = new Color(0xff6b6b);
    static final Color CYAN = new Color(0x5ad1e6);
    static final Color PURPLE = new Color(0xb48cf2);
    static final Color ORANGE = new Color(0xf79a48);

    private Theme() {}

    static Font mono(int size) {
        return new Font(Font.MONOSPACED, Font.PLAIN, size);
    }

    static Font bold(int size) {
        return new Font(Font.MONOSPACED, Font.BOLD, size);
    }

    static Border pixelBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 2),
                BorderFactory.createLineBorder(PANEL2, 2));
    }

    static JScrollPane scroll(JComponent c) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getViewport().setBackground(c.getBackground());
        sp.getVerticalScrollBar().setUI(new PixelScrollBar());
        sp.getHorizontalScrollBar().setUI(new PixelScrollBar());
        sp.getVerticalScrollBar().setUnitIncrement(16);
        sp.setBackground(BG);
        for (String corner : new String[] {JScrollPane.LOWER_LEFT_CORNER, JScrollPane.LOWER_RIGHT_CORNER,
                JScrollPane.UPPER_RIGHT_CORNER, JScrollPane.UPPER_LEFT_CORNER}) {
            javax.swing.JPanel fill = new javax.swing.JPanel();
            fill.setBackground(BG);
            sp.setCorner(corner, fill);
        }
        return sp;
    }

    /** Eckiger Knopf mit hartem Schatten statt Farbverlauf. */
    static final class PixelButton extends JButton {
        private final Color base;

        PixelButton(String text, Color base) {
            super(text);
            this.base = base;
            setFont(bold(13));
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(7, 8, 9, 8));
        }

        @Override
        protected void paintComponent(Graphics g) {
            int w = getWidth(), h = getHeight();
            boolean down = getModel().isPressed() && isEnabled();
            Color c = !isEnabled() ? new Color(0x3a3a55)
                    : getModel().isRollover() ? base.brighter() : base;
            g.setColor(BORDER);
            g.fillRect(0, 0, w, h);
            int off = down ? 2 : 0;
            g.setColor(c.darker().darker());
            g.fillRect(2, 2, w - 4, h - 4);
            g.setColor(c);
            g.fillRect(2, 2 + off, w - 4, h - 6);
            g.setColor(new Color(255, 255, 255, 60));
            g.fillRect(2, 2 + off, w - 4, 2);
            g.setFont(getFont());
            g.setColor(isEnabled() ? BORDER : DIM);
            var fm = g.getFontMetrics();
            int tx = (w - fm.stringWidth(getText())) / 2;
            int ty = (h - 2 - fm.getHeight()) / 2 + fm.getAscent() + off;
            g.drawString(getText(), tx, ty);
        }
    }

    static final class PixelScrollBar extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            thumbColor = PANEL2;
            trackColor = BG;
        }

        @Override
        protected JButton createDecreaseButton(int o) {
            return none();
        }

        @Override
        protected JButton createIncreaseButton(int o) {
            return none();
        }

        private static JButton none() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            g.setColor(new Color(0x4a4a80));
            g.fillRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4);
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
            g.setColor(BG);
            g.fillRect(r.x, r.y, r.width, r.height);
        }
    }
}
