package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * BasePanel
 * Abstract base for all Love Meter screens.
 * Provides shared factory methods for styled widgets.
 */
public abstract class BasePanel extends JPanel {

    protected BasePanel(Color bg) {
        setBackground(bg);
        setOpaque(true);
    }

    // ── Widget factories ───────────────────────────────────────────

    protected JLabel pixelTitle(String text) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER);
        lbl.setFont(new Font("Comic Sans MS", Font.BOLD, 42));
        lbl.setForeground(MainFrame.WHITE);
        return lbl;
    }

    protected JLabel heartLabel() {
        JLabel lbl = new JLabel("\u2764");
        lbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        lbl.setForeground(MainFrame.RED_DARK);
        return lbl;
    }

    protected JTextField styledField(String placeholder) {
        JTextField field = new JTextField(22) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                super.paintComponent(g);
                g2.dispose();
            }
        };
        field.setOpaque(false);
        field.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setPreferredSize(new Dimension(310, 44));

        // Placeholder na behavior
        field.setText(placeholder);
        field.setForeground(MainFrame.TEXT_MUTED);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(new Color(60, 20, 20));
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(MainFrame.TEXT_MUTED);
                }
            }
        });
        return field;
    }

    protected JButton styledButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed()
                        ? new Color(140, 20, 20)
                        : MainFrame.RED_DARK);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setPreferredSize(new Dimension(160, 44));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ── Inner helper: rounded background panel ─────────────────────

    protected static class RoundedPanel extends JPanel {
        private final Color bg;
        private final int   radius;

        public RoundedPanel(Color bg, int radius) {
            this.bg     = bg;
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
