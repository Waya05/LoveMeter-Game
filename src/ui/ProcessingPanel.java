package ui;

import service.FlamesService;
import javax.swing.*;
import javax.swing.Timer;
import java.awt.*;

public class ProcessingPanel extends JPanel {

    private final MainFrame     frame;
    private final FlamesService flames = new FlamesService();
    private Widgets.CuteProgressBar progressBar;
    private JLabel[]            heartLabels;
    private String pendingN1, pendingN2;
    private Timer  heartTimer;

    public ProcessingPanel(MainFrame frame) {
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
        inner.add(Box.createVerticalStrut(26));

        // Processing label na cute italic font
        JLabel procLabel = new JLabel("Processing...");
        procLabel.setFont(new Font("Arial", Font.ITALIC | Font.BOLD, 13));
        procLabel.setForeground(new Color(255, 220, 220));
        procLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(procLabel);
        inner.add(Box.createVerticalStrut(10));

        // Cute rounded progress bar
        progressBar = new Widgets.CuteProgressBar();
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(progressBar);
        inner.add(Box.createVerticalStrut(18));

        // 5 animated hearts na nag-iilaw habang tumataas ang progress
        JPanel hearts = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        hearts.setOpaque(false);
        heartLabels = new JLabel[5];
        String[] heartChars = {"\u2764", "\u2665", "\u2764", "\u2665", "\u2764"};
        for (int i = 0; i < 5; i++) {
            JLabel h = new JLabel(heartChars[i]);
            h.setFont(new Font("Dialog", Font.PLAIN, 28));
            h.setForeground(new Color(0x7A3A3A));  // dim na by default
            heartLabels[i] = h;
            hearts.add(h);
        }
        hearts.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(hearts);

        add(inner);
    }

    public void start(String n1, String n2) {
        pendingN1 = n1;
        pendingN2 = n2;
        progressBar.setValue(0);

        // Reset hearts para maging dim
        for (JLabel h : heartLabels) h.setForeground(new Color(0x7A3A3A));

        String normalizedN1 = n1.toLowerCase().replaceAll("\\s+", "");
        String normalizedN2 = n2.toLowerCase().replaceAll("\\s+", "");
        int    pct;
        String msg;
        if (!normalizedN1.isEmpty() && normalizedN1.equals(normalizedN2)) {
            pct = 100;
            msg = "PERFECT MATCH !";
        } else {
            String flamesResult = flames.computeFlames(n1, n2);
            pct = flames.getPercentage(flamesResult);
            msg = flames.getMessage(flamesResult);
        }

        // I-animate the heart lighting base sa progress
        if (heartTimer != null) heartTimer.stop();
        heartTimer = new Timer(60, null);
        final int[] heartAnim = {0};
        heartTimer.addActionListener(e -> {
            int lit = (int)((progressBar.getValue() / 100f) * 5);
            for (int i = 0; i < heartLabels.length; i++) {
                if (i < lit) {
                    // palit-palit na pink shades
                    heartLabels[i].setForeground(i % 2 == 0
                            ? new Color(0xFF6B8A) : new Color(0xFFAEC0));
                } else {
                    heartLabels[i].setForeground(new Color(0x7A3A3A));
                }
            }
        });
        heartTimer.start();

        int[] prog = {0};
        Timer timer = new Timer(35, null);
        timer.addActionListener(e -> {
            prog[0] += 2;
            progressBar.setValue(Math.min(prog[0], 100));
            if (prog[0] >= 100) {
                timer.stop();
                heartTimer.stop();
                // All hearts lit na
                for (JLabel h : heartLabels) h.setForeground(new Color(0xFF6B8A));
                javax.swing.Timer delay = new javax.swing.Timer(300, ev -> {
                    frame.getResultPanel().display(pendingN1, pendingN2, pct, msg);
                    frame.showResult();
                });
                delay.setRepeats(false);
                delay.start();
            }
        });
        timer.start();
    }
}
