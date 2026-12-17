package ui;

import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;

public class ResultPanel extends JPanel {

    private final MainFrame frame;
    private JLabel       resultNamesLabel, resultPercentLabel, resultMessageLabel;
    private Widgets.CuteProgressBar resultBar;

    public ResultPanel(MainFrame frame) {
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

        JLabel title = Widgets.pixelLabel("Love Meter", 42);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(title);
        inner.add(Box.createVerticalStrut(14));

        // White result card na may pink border
        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                // soft shadow
                g2.setColor(new Color(0, 0, 0, 30));
                g2.fillRoundRect(4, 5, getWidth() - 2, getHeight() - 2, 22, 22);
                // white card
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 2, 22, 22);
                // pink border
                g2.setColor(new Color(0xFFB8C8));
                g2.setStroke(new BasicStroke(2.5f));
                g2.drawRoundRect(1, 1, getWidth() - 4, getHeight() - 4, 22, 22);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setMaximumSize(new Dimension(410, 180));
        card.setBorder(BorderFactory.createEmptyBorder(14, 22, 16, 22));

        // Card header row
        JPanel cardHeader = new JPanel(new BorderLayout(8, 0));
        cardHeader.setOpaque(false);

        JLabel rpTitle = new JLabel("Result Percentage");
        rpTitle.setFont(new Font("Arial", Font.BOLD, 15));
        rpTitle.setForeground(new Color(0xD0305A));
        cardHeader.add(rpTitle, BorderLayout.WEST);
        card.add(cardHeader);
        card.add(Box.createVerticalStrut(8));

        // Names
        resultNamesLabel = new JLabel("\u2014 \u00D7 \u2014");
        resultNamesLabel.setFont(new Font("Arial", Font.BOLD, 13));
        resultNamesLabel.setForeground(new Color(0xAAAAAA));
        resultNamesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(resultNamesLabel);
        card.add(Box.createVerticalStrut(10));

        // Cute progress bar
        resultBar = new Widgets.CuteProgressBar();
        resultBar.setMaximumSize(new Dimension(370, 22));
        resultBar.setPreferredSize(new Dimension(370, 22));
        resultBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(resultBar);
        card.add(Box.createVerticalStrut(8));

        // Percentage label na cute
        resultPercentLabel = new JLabel("0%");
        resultPercentLabel.setFont(new Font("Courier New", Font.BOLD, 26));
        resultPercentLabel.setForeground(new Color(0xE8305A));
        resultPercentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(resultPercentLabel);
        card.add(Box.createVerticalStrut(3));

        // Message label
        resultMessageLabel = new JLabel(" ");
        resultMessageLabel.setFont(new Font("Arial", Font.BOLD, 13));
        resultMessageLabel.setForeground(new Color(0xD0305A));
        resultMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(resultMessageLabel);

        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(card);
        inner.add(Box.createVerticalStrut(14));

        Widgets.CuteButton again = new Widgets.CuteButton("Try Again");
        again.setAlignmentX(Component.CENTER_ALIGNMENT);
        again.setPreferredSize(new Dimension(220, 48));
        again.setMaximumSize(new Dimension(220, 48));
        again.addActionListener(e -> {
            frame.getInputPanel().tf1.setText("");
            frame.getInputPanel().tf2.setText("");
            resultBar.setValue(0);
            frame.showInput();
        });
        inner.add(again);

        add(inner);
    }

    public void display(String n1, String n2, int pct, String msg) {
        resultNamesLabel.setText(n1 + " \u00D7 " + n2);
        resultPercentLabel.setText("0%");
        resultMessageLabel.setText(msg);
        resultBar.setValue(0);

        // Set bar color based on result percentage
        Color barColor;
        if      (pct >= 90) { barColor = new Color(0xE8305A); }
        else if (pct >= 80) { barColor = new Color(0xFF5580); }
        else if (pct >= 65) { barColor = new Color(0xFF9BB5); }
        else if (pct >= 50) { barColor = new Color(0xFFB347); }
        else if (pct >= 30) { barColor = new Color(0xAAAAAA); }
        else                { barColor = new Color(0x888888); }

        resultBar.setBarColor(barColor);

        int[] v = {0};
        Timer anim = new Timer(12, null);
        anim.addActionListener(e -> {
            v[0]++;
            resultBar.setValue(Math.min(v[0], pct));
            resultPercentLabel.setText(Math.min(v[0], pct) + "%");
            if (v[0] >= pct) ((Timer) e.getSource()).stop();
        });
        anim.start();
    }
}
