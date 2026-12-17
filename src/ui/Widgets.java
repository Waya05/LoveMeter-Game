package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class Widgets {

    //Animated floating hearts background panel
    public static class BgPanel extends JPanel {
        float[] hx, hy, hspeed, halpha, hsize;
        javax.swing.Timer anim;

        public BgPanel() {
            setBackground(MainFrame.BG);
            int N = 18;
            hx = new float[N]; hy = new float[N];
            hspeed = new float[N]; halpha = new float[N]; hsize = new float[N];
            java.util.Random rng = new java.util.Random();
            for (int i = 0; i < N; i++) {
                hx[i]     = rng.nextFloat();
                hy[i]     = rng.nextFloat();
                hspeed[i] = 0.0015f + rng.nextFloat() * 0.0025f;
                halpha[i] = 0.08f   + rng.nextFloat() * 0.10f;
                hsize[i]  = 12 + rng.nextFloat() * 16;
            }
            anim = new javax.swing.Timer(50, e -> repaint());
            anim.start();
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            String[] emojiHearts = {"\u2764", "\u2665", "\u2764"};
            for (int i = 0; i < hx.length; i++) {
                hy[i] -= hspeed[i];
                if (hy[i] < -0.05f) hy[i] = 1.05f;
                g2.setFont(new Font("Dialog", Font.PLAIN, (int) hsize[i]));
                g2.setColor(new Color(1f, 1f, 1f, halpha[i]));
                g2.drawString(emojiHearts[i % emojiHearts.length],
                        (int)(hx[i] * getWidth()), (int)(hy[i] * getHeight()));
            }
            g2.dispose();
        }
    }

    //Pixel-art title label
    public static JLabel pixelLabel(String text, int size) {
        JLabel l = new JLabel(text, SwingConstants.CENTER) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int tx = (getWidth() - fm.stringWidth(getText())) / 2;
                int ty = fm.getAscent() + 2;
                g2.setColor(new Color(0x5A1A1A));
                g2.drawString(getText(), tx + 3, ty + 3);
                g2.setColor(getForeground());
                g2.drawString(getText(), tx, ty);
                g2.dispose();
            }
        };
        l.setOpaque(false);
        l.setFont(new Font("Comic Sans MS", Font.BOLD, size));
        l.setForeground(MainFrame.WHITE);
        l.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        return l;
    }

    // Pixel-art heart 
    public static JLabel pixelHeartLabel() {
        return new JLabel() {
            final int[][] grid = {
                {0,1,1,0,0,1,1,0},
                {1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1},
                {0,1,1,1,1,1,1,0},
                {0,0,1,1,1,1,0,0},
                {0,0,0,1,1,0,0,0},
                {0,0,0,0,0,0,0,0},
            };
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                int u = 5;
                for (int r = 0; r < grid.length; r++)
                    for (int c = 0; c < grid[r].length; c++)
                        if (grid[r][c] == 1) {
                            boolean hi = (r == 0 && c <= 1) || (r == 1 && c == 0);
                            g2.setColor(hi ? new Color(0xFF6666) : MainFrame.BTN_RED);
                            g2.fillRect(c * u, r * u, u, u);
                        }
                g2.dispose();
            }
            public Dimension getPreferredSize() { return new Dimension(44, 44); }
        };
    }

    // ── Rounded text field na may placeholder
    public static JTextField roundField(String placeholder) {
        JTextField tf = new JTextField(18) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(MainFrame.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner()) {
                    g2.setFont(new Font("Arial", Font.ITALIC, 13));
                    g2.setColor(new Color(0xAAAAAA));
                    FontMetrics fm = g2.getFontMetrics();
                    int ty = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g2.drawString(placeholder, 16, ty);
                }
                g2.dispose();
            }
        };
        tf.setOpaque(false);
        tf.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        tf.setFont(new Font("Arial", Font.BOLD, 13));
        tf.setForeground(new Color(0x444444));
        tf.setBackground(MainFrame.WHITE);
        tf.setPreferredSize(new Dimension(320, 42));
        return tf;
    }

    public static class CuteButton extends JButton {
        boolean hovered = false;
        boolean pressed = false;
        private final Color fillColor;
        private final Color shadowColor;

        public CuteButton(String text) {
            this(text, new Color(0xE8305A), new Color(0xA01535));
        }

        public CuteButton(String text, Color fill, Color shadow) {
            super(text);
            this.fillColor   = fill;
            this.shadowColor = shadow;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setFont(new Font("Arial", Font.BOLD, 14));
            setForeground(MainFrame.WHITE);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                public void mouseExited (MouseEvent e) { hovered = false; repaint(); }
                public void mousePressed(MouseEvent e) { pressed = true;  repaint(); }
                public void mouseReleased(MouseEvent e){ pressed = false; repaint(); }
            });
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            int shadowOffset = pressed ? 1 : 4;
            int yOff = pressed ? 3 : 0;

            // shadow / bottom layer
            g2.setColor(shadowColor);
            g2.fillRoundRect(2, shadowOffset + yOff, w - 4, h - shadowOffset - 1, 40, 40);

            // main body
            Color body = hovered ? fillColor.brighter() : fillColor;
            g2.setColor(body);
            g2.fillRoundRect(2, yOff, w - 4, h - shadowOffset - 1, 40, 40);

            // subtle white shine sa taas
            g2.setColor(new Color(255, 255, 255, 50));
            g2.fillRoundRect(6, yOff + 2, w - 12, (h - shadowOffset) / 2, 30, 30);

            super.paintComponent(g);
            g2.dispose();
        }

        public Dimension getPreferredSize() {
            Dimension d = super.getPreferredSize();
            return new Dimension(Math.max(d.width + 60, 160), d.height + 18);
        }
    }

    //rounded progress bar
    public static class CuteProgressBar extends JPanel {
        private int value = 0;
        private int max   = 100;
        private Color barColor = new Color(0xE8305A);

        public CuteProgressBar() {
            setOpaque(false);
            setPreferredSize(new Dimension(380, 22));
            setMaximumSize(new Dimension(380, 22));
        }

        public void setValue(int v) { this.value = v; repaint(); }
        public int  getValue()      { return value; }
        public void setBarColor(Color c) { this.barColor = c; repaint(); }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();

            // track ng bar
            g2.setColor(new Color(0x7A3A3A));
            g2.fillRoundRect(0, 0, w, h, h, h);

            // fill ng bar
            int fillW = (int)((value / (float) max) * (w - 4));
            if (fillW > 0) {
                g2.setColor(barColor);
                g2.fillRoundRect(2, 2, fillW, h - 4, h - 4, h - 4);
                // shine
                g2.setColor(new Color(255, 255, 255, 60));
                g2.fillRoundRect(4, 3, Math.max(fillW - 6, 0), (h - 4) / 2, 6, 6);
            }

            // border
            g2.setColor(new Color(0x5A2020));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, w - 1, h - 1, h, h);

            g2.dispose();
        }
    }
}
