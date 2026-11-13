package tycoon;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JComponent;

/** Das Pixel-Buero: wird in 192x120 gezeichnet und ohne Glaettung hochskaliert. */
final class OfficeView extends JComponent {
    static final int W = 192, H = 120;

    private record Pop(String text, Color color, double x, double[] y, int[] life) {}

    private final GameState state;
    private final BufferedImage img = new BufferedImage(W, H, BufferedImage.TYPE_INT_RGB);
    private final List<Pop> pops = new ArrayList<>();
    private long tick;
    private Graphics2D g;

    OfficeView(GameState state) {
        this.state = state;
        setPreferredSize(new Dimension(W * 2, H * 2));
    }

    void tick() {
        tick++;
        for (Iterator<Pop> it = pops.iterator(); it.hasNext();) {
            Pop p = it.next();
            p.y()[0] -= 0.6;
            if (--p.life()[0] <= 0) it.remove();
        }
        double income = state.incomePerSecond();
        if (income > 0 && tick % 25 == 0) {
            pops.add(new Pop("+" + (int) Math.round(income * 2.5), Theme.GOLD, 60 + (tick * 37) % 80, new double[] {60}, new int[] {18}));
        }
        repaint();
    }

    void pop(String text, Color color) {
        pops.add(new Pop(text, color, 70, new double[] {48 + 9 * (pops.size() % 3)}, new int[] {45}));
    }

    @Override
    protected void paintComponent(Graphics screen) {
        g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        render();
        g.dispose();
        int scale = Math.max(1, Math.min(getWidth() / W, getHeight() / H));
        int w = W * scale, h = H * scale;
        screen.setColor(Theme.BORDER);
        screen.fillRect(0, 0, getWidth(), getHeight());
        screen.drawImage(img, (getWidth() - w) / 2, (getHeight() - h) / 2, w, h, null);
    }

    /** Fuer Tests: rendert ein Einzelbild. */
    BufferedImage snapshot() {
        g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        render();
        g.dispose();
        return img;
    }

    private void r(int x, int y, int w, int h, int rgb) {
        g.setColor(new Color(rgb));
        g.fillRect(x, y, w, h);
    }

    private boolean has(String item) {
        return state.items.contains(item);
    }

    private void render() {
        int s = state.stage;
        int[] wall = {0x5c5c68, 0x7a4e3c, 0x8794a8, 0xd9d6cc, 0x2b2b4d};
        int[] wallDark = {0x4e4e59, 0x69412f, 0x76849a, 0xc7c3b6, 0x232340};
        int[] floor = {0x3e3e47, 0x4b3b30, 0x9a6a42, 0x3d5a80, 0x191930};
        int[] floorDark = {0x34343c, 0x40322a, 0x855835, 0x34507a, 0x12122a};

        // Wand und Boden
        r(0, 0, W, 80, wall[s]);
        if (s == 1) {
            for (int y = 0; y < 80; y += 6) {
                r(0, y, W, 1, wallDark[s]);
                for (int x = (y / 6 % 2) * 8; x < W; x += 16) r(x, y, 1, 6, wallDark[s]);
            }
        } else {
            for (int x = 0; x < W; x += 24) r(x, 0, 1, 80, wallDark[s]);
        }
        r(0, 80, W, 40, floor[s]);
        for (int y = 86; y < H; y += 8) r(0, y, W, 1, floorDark[s]);
        if (s == 2) for (int x = 10; x < W; x += 30) r(x, 80, 1, 40, floorDark[s]);
        r(0, 78, W, 2, wallDark[s] - 0x101010);

        drawWindow(s);
        if (s == 0) drawGarageDoor();
        drawSign();
        if (has("whiteboard")) drawWhiteboard(14, 22);

        if (has("plant")) drawPlant(3, 62);
        if (has("server")) drawServer(172, 40);
        if (has("coffee")) drawCoffee(58, 60);
        if (has("intern")) station(18, 52, 0x4fb3a5, 0xd9a441, 7);
        if (has("senior")) station(118, 52, 0xb4508c, 0x2a1a12, 13);
        station(72, 52, 0x4f7dd9, 0x5a3320, 0);
        if (has("monitor")) {
            r(101, 55, 12, 10, 0x1a1a22);
            r(102, 56, 10, 8, 0x0f1b2d);
            for (int i = 0; i < 3; i++) r(103, 57 + i * 2, 3 + (int) ((tick / 6 + i * 5) % 6), 1, 0x6be585);
            r(106, 65, 2, 4, 0x1a1a22);
        }
        if (has("cat")) drawCat();
        if (s == 0) {
            r(150, 96, 16, 12, 0x9b7b4f);
            r(150, 96, 16, 2, 0xb8935f);
            r(157, 96, 2, 12, 0x7a5f3a);
        }

        g.setFont(new Font(Font.MONOSPACED, Font.BOLD, 9));
        for (Pop p : pops) {
            g.setColor(Theme.BORDER);
            g.drawString(p.text(), (int) p.x() + 1, (int) p.y()[0] + 1);
            g.setColor(p.color());
            g.drawString(p.text(), (int) p.x(), (int) p.y()[0]);
        }
    }

    private void drawWindow(int s) {
        if (s == 0) return;
        int[][] box = {null, {136, 14, 26, 14}, {120, 14, 56, 36}, {96, 14, 84, 38}, {58, 14, 126, 40}};
        int x = box[s][0], y = box[s][1], w = box[s][2], h = box[s][3];
        boolean night = s == 4;
        r(x - 2, y - 2, w + 4, h + 4, 0x22222e);
        r(x, y, w, h, night ? 0x0d0d2b : 0x7ec8f0);
        if (!night) r(x, y + h / 2, w, h - h / 2, 0xa6dcf5);
        if (night) {
            for (int i = 0; i < 26; i++) {
                int sx = x + (i * 53) % w, sy = y + (i * 29) % (h / 2);
                if ((tick / 8 + i) % 7 != 0) r(sx, sy, 1, 1, 0xffffff);
            }
            r(x + w - 22, y + 4, 6, 6, 0xf5f0c8);
        } else {
            int cx = (int) ((tick / 6) % (w + 20)) - 14;
            cloud(x, y, w, cx, 4);
            cloud(x, y, w, (cx + w / 2 + 10) % (w + 20) - 14, 10);
        }
        if (s >= 2) {
            for (int i = 0; i * 9 < w; i++) {
                int bh = 8 + (i * 7919) % (h - 16);
                int bx = x + i * 9;
                int bw = Math.min(8, x + w - bx);
                r(bx, y + h - bh, bw, bh, night ? 0x1c1c3c : 0x5b6b85);
                for (int wy = y + h - bh + 2; wy < y + h - 1; wy += 3) {
                    for (int wx = bx + 1; wx < bx + bw - 1; wx += 3) {
                        boolean lit = ((wx * 31 + wy * 17 + (night ? tick / 40 : 0)) % 5) < 2;
                        if (lit) r(wx, wy, 1, 1, night ? 0xf7c948 : 0xcfe6f5);
                    }
                }
            }
        }
        for (int fx = x + 28; fx < x + w - 6; fx += 28) r(fx, y, 2, h, 0x22222e);
    }

    private void cloud(int x, int y, int w, int cx, int cy) {
        for (int i = 0; i < 12; i++) {
            int px = x + cx + i;
            if (px >= x && px < x + w) {
                r(px, y + cy + 1, 1, 2, 0xffffff);
                if (i > 2 && i < 9) r(px, y + cy, 1, 1, 0xffffff);
            }
        }
    }

    private void drawGarageDoor() {
        r(118, 22, 60, 56, 0x2e2e36);
        for (int y = 24; y < 78; y += 6) r(120, y, 56, 5, 0x8a8a96);
        for (int y = 24; y < 78; y += 6) r(120, y + 4, 56, 1, 0x6c6c78);
        r(146, 70, 4, 2, 0x2e2e36);
        // Gluehbirne
        r(60, 14, 1, 8, 0x22222e);
        r(58, 22, 5, 4, (tick / 30) % 9 == 0 ? 0xd9c36a : 0xffe98a);
    }

    private void drawSign() {
        String name = state.company.isBlank() ? "PIXEL SOFT" : state.company.toUpperCase();
        g.setFont(new Font(Font.MONOSPACED, Font.BOLD, 8));
        int tw = g.getFontMetrics().stringWidth(name);
        int x = (W - tw) / 2 - 4;
        r(x, 1, tw + 8, 11, 0x12121f);
        r(x + 1, 2, tw + 6, 9, 0x26264a);
        g.setColor(Theme.GOLD);
        g.drawString(name, x + 4, 9);
    }

    private void drawWhiteboard(int x, int y) {
        r(x, y, 34, 20, 0x8a8a96);
        r(x + 1, y + 1, 32, 18, 0xf2f2f2);
        r(x + 3, y + 4, 12, 1, 0x3366cc);
        r(x + 3, y + 7, 18, 1, 0x3366cc);
        r(x + 3, y + 10, 8, 1, 0xcc3344);
        for (int i = 0; i < 5; i++) r(x + 20 + i * 2, y + 15 - i * 2, 2, 2 + i * 2, 0x33aa55);
    }

    private void drawPlant(int x, int y) {
        int sway = (tick / 12) % 2 == 0 ? 0 : 1;
        r(x + 5, y + 6, 2, 12, 0x2f7a3a);
        r(x + 1 + sway, y + 2, 5, 5, 0x3fa34d);
        r(x + 6 - sway, y, 5, 6, 0x4cc25e);
        r(x + 3, y + 8, 3, 3, 0x3fa34d);
        r(x + 7, y + 9, 4, 3, 0x4cc25e);
        r(x + 2, y + 18, 9, 8, 0xc0623a);
        r(x + 1, y + 18, 11, 2, 0xd97a4a);
    }

    private void drawCoffee(int x, int y) {
        r(x, y + 12, 12, 2, 0x8b5a2b);
        r(x + 1, y + 14, 2, 14, 0x6e4520);
        r(x + 9, y + 14, 2, 14, 0x6e4520);
        r(x + 2, y + 2, 8, 10, 0x33333f);
        r(x + 3, y + 3, 6, 3, 0xcc3344);
        r(x + 4, y + 8, 4, 4, 0xf2f2f2);
        int f = (int) ((tick / 4) % 4);
        r(x + 5, y - f, 1, 1, 0xdddddd);
        r(x + 7, y - (f + 2) % 4, 1, 1, 0xdddddd);
    }

    private void drawServer(int x, int y) {
        r(x, y, 16, 44, 0x1c1c26);
        r(x + 1, y + 1, 14, 42, 0x2d2d3d);
        for (int i = 0; i < 6; i++) {
            int yy = y + 3 + i * 6;
            r(x + 2, yy, 12, 4, 0x1c1c26);
            boolean on = ((tick / 3 + i * 7) % (4 + i)) != 0;
            r(x + 3, yy + 1, 2, 2, on ? 0x6be585 : 0x1f4d2a);
            r(x + 6, yy + 1, 2, 2, ((tick / 5 + i) % 3 == 0) ? 0xf7c948 : 0x5a4a1a);
            r(x + 10, yy + 1, 3, 1, 0x44445a);
        }
    }

    private void drawCat() {
        long period = 520;
        long t = tick % period;
        boolean right = t < period / 2;
        int x = (int) (right ? 10 + t * 150 / (period / 2) : 160 - (t - period / 2) * 150 / (period / 2));
        int y = 104;
        int step = (int) ((tick / 3) % 2);
        int fur = 0xe8913a, dark = 0xb86a22;
        r(x, y, 12, 5, fur);
        r(x + 3, y, 2, 5, dark);
        r(x + 7, y, 2, 5, dark);
        int hx = right ? x + 10 : x - 4;
        r(hx, y - 3, 6, 6, fur);
        r(hx, y - 5, 2, 2, fur);
        r(hx + 4, y - 5, 2, 2, fur);
        r(right ? hx + 4 : hx + 1, y - 1, 1, 1, 0x12121f);
        int tx = right ? x - 3 : x + 12;
        r(tx, y - 2 - step, 3, 2, dark);
        r(right ? x - 1 : x + 11, y, 2, 2, dark);
        r(x + 1 + step, y + 5, 2, 3, fur);
        r(x + 8 - step, y + 5, 2, 3, fur);
    }

    /** Arbeitsplatz von hinten gesehen: Monitor, Schreibtisch, Stuhl und eine tippende Person. */
    private void station(int x, int y, int shirt, int hair, int phase) {
        // Monitor
        r(x + 5, y, 24, 16, 0x1a1a22);
        r(x + 6, y + 1, 22, 13, 0x0f1b2d);
        int[] colors = {0x5ad1e6, 0x6be585, 0xf7c948, 0xb48cf2, 0xff6b6b};
        long prog = (tick / 2 + phase * 9L) % 70;
        for (int row = 0; row < 6; row++) {
            int len = 4 + ((row * 7 + phase * 3) % 13);
            int indent = (row % 3) * 2;
            int shown = (int) Math.max(0, Math.min(len, prog - row * 9));
            r(x + 7 + indent, y + 2 + row * 2, shown, 1, colors[(row + phase) % colors.length]);
        }
        r(x + 15, y + 16, 4, 2, 0x1a1a22);
        // Schreibtisch
        r(x, y + 18, 34, 1, 0xb07a44);
        r(x, y + 19, 34, 3, 0x8b5a2b);
        r(x + 1, y + 22, 2, 20, 0x6e4520);
        r(x + 31, y + 22, 2, 20, 0x6e4520);
        // Stuhl
        r(x + 10, y + 24, 14, 14, 0x2a2a3d);
        r(x + 16, y + 38, 2, 5, 0x1a1a22);
        r(x + 12, y + 43, 10, 1, 0x1a1a22);
        // Person
        r(x + 10, y + 21, 14, 11, shirt);
        int typing = (int) ((tick / 2 + phase) % 2);
        r(x + 8, y + 20 - typing, 3, 5, shirt);
        r(x + 23, y + 19 + typing, 3, 5, shirt);
        r(x + 8, y + 19 - typing, 3, 1, 0xf2c79a);
        r(x + 23, y + 18 + typing, 3, 1, 0xf2c79a);
        r(x + 15, y + 19, 4, 2, 0xf2c79a);
        r(x + 13, y + 11, 8, 8, hair);
        r(x + 12, y + 14, 1, 3, 0xf2c79a);
        r(x + 21, y + 14, 1, 3, 0xf2c79a);
    }
}
