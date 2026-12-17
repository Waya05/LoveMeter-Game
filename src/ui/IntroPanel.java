package ui;

import javax.swing.*;
import java.awt.*;

public class IntroPanel extends JPanel {

    private final MainFrame frame;

    public IntroPanel(MainFrame frame) {
        this.frame = frame;
        setOpaque(false);
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(520, 340));
        buildUI();
    }

    private void buildUI() {
        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));

        // Pixel-art title — center
        JLabel title = new JLabel("Love Meter") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                // subtle shadow
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int tx = (getWidth() - fm.stringWidth(getText())) / 2;
                int ty = fm.getAscent() + 2;
                g2.setColor(new Color(0x5A1A1A));
                g2.drawString(getText(), tx + 3, ty + 3);
                g2.setColor(Color.WHITE);
                g2.drawString(getText(), tx, ty);
                g2.dispose();
            }
        };
        title.setFont(new Font("Comic Sans MS", Font.BOLD, 42));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setPreferredSize(new Dimension(500, 60));
        title.setMaximumSize(new Dimension(500, 60));
        inner.add(title);
        inner.add(Box.createVerticalStrut(28));

        // Get Started button
        Widgets.CuteButton btn = new Widgets.CuteButton("Get Started");
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setPreferredSize(new Dimension(220, 52));
        btn.setMaximumSize(new Dimension(220, 52));
        btn.addActionListener(e -> frame.showInput());
        inner.add(btn);

        inner.add(Box.createVerticalStrut(22));

        // Footer
        JLabel footer = new JLabel("© 2026 Love Meter | All Rights Reserved");
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(new Color(255, 255, 255, 140));
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        inner.add(footer);

        add(inner);
    }
}
