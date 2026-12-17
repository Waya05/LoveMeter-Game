import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.Timer;

/**
 * Love Meter — Single File
 * FLAMES algorithm with conditional statements (no randomization)
 *
 * Compile:  javac LoveMeter.java
 * Run:      java LoveMeter
 */
public class LoveMeter extends JFrame {

    // ── Colors ───────────────────────────────────────────────────────────────
    static final Color BG         = new Color(0xA85A5A);
    static final Color DARK_RED   = new Color(0x7A3A3A);
    static final Color BTN_RED    = new Color(0xCC2222);
    static final Color WHITE      = Color.WHITE;
    static final Color LIGHT_GRAY = new Color(0xEEEEEE);
    static final Color TEXT_GRAY  = new Color(0x888888);
    static final Color RESULT_RED = new Color(0xCC2222);

    // ── Shared state ─────────────────────────────────────────────────────────
    CardLayout   cards;
    JPanel       root;
    JTextField   tf1, tf2;
    JProgressBar progressBar, resultBar;
    JLabel       resultNamesLabel, resultPercentLabel, resultMessageLabel;
    Timer        progressTimer;
    String       pendingN1, pendingN2;

    // ════════════════════════════════════════════════════════════════════════
    //  CONSTRUCTOR
    // ════════════════════════════════════════════════════════════════════════
    public LoveMeter() {
        super("Love Meter");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        cards = new CardLayout();
        root  = new JPanel(cards);
        root.setBackground(BG);

        root.add(buildInputScreen(),      "INPUT");
        root.add(buildProcessingScreen(), "PROCESSING");
        root.add(buildResultScreen(),     "RESULT");

        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ════════════════════════════════════════════════════════════════════════
    //  SCREEN 1 — INPUT
    // ════════════════════════════════════════════════════════════════════════
    JPanel buildInputScreen() {
        JPanel panel = new BgPanel();
        panel.setLayout(new GridBagLayout());
        panel.setPreferredSize(new Dimension(520, 340));

        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));

        JLabel title = pixelLabel("Love Meter", 28);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(title);
        inner.add(Box.createVerticalStrut(32));

        tf1 = roundField("Enter the First Name");
        inner.add(inputRow(tf1));
        inner.add(Box.createVerticalStrut(14));

        tf2 = roundField("Enter the Second Name");
        inner.add(inputRow(tf2));
        inner.add(Box.createVerticalStrut(28));

        RoundButton submit = new RoundButton("Submit");
        submit.setAlignmentX(Component.CENTER_ALIGNMENT);
        submit.addActionListener(e -> startMeter());
        inner.add(submit);

        ActionListener enter = e -> startMeter();
        tf1.addActionListener(enter);
        tf2.addActionListener(enter);

        panel.add(inner);
        return panel;
    }

    JPanel inputRow(JTextField tf) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        row.setOpaque(false);
        row.add(pixelHeartLabel());
        row.add(tf);
        return row;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  SCREEN 2 — PROCESSING
    // ════════════════════════════════════════════════════════════════════════
    JPanel buildProcessingScreen() {
        JPanel panel = new BgPanel();
        panel.setLayout(new GridBagLayout());
        panel.setPreferredSize(new Dimension(520, 340));

        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));

        JLabel title = pixelLabel("Love Meter", 28);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(title);
        inner.add(Box.createVerticalStrut(30));

        JLabel procLabel = new JLabel("Processing...");
        procLabel.setFont(new Font("Arial", Font.ITALIC | Font.BOLD, 13));
        procLabel.setForeground(WHITE);
        procLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(procLabel);
        inner.add(Box.createVerticalStrut(8));

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(false);
        progressBar.setForeground(BTN_RED);
        progressBar.setBackground(DARK_RED);
        progressBar.setBorderPainted(true);
        progressBar.setBorder(BorderFactory.createLineBorder(DARK_RED, 2));
        progressBar.setMaximumSize(new Dimension(380, 18));
        progressBar.setPreferredSize(new Dimension(380, 18));
        progressBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(progressBar);
        inner.add(Box.createVerticalStrut(18));

        JPanel hearts = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        hearts.setOpaque(false);
        for (int i = 0; i < 5; i++) {
            JLabel h = new JLabel("\u2764");
            h.setFont(new Font("Dialog", Font.PLAIN, 26));
            h.setForeground(BTN_RED);
            final int idx = i;
            new Timer(150 * i, null) {{
                addActionListener(e -> h.setForeground(
                        idx % 2 == 0 ? BTN_RED : new Color(0xFF6666)));
                setRepeats(true);
                start();
            }};
            hearts.add(h);
        }
        hearts.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(hearts);

        panel.add(inner);
        return panel;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  SCREEN 3 — RESULT
    // ════════════════════════════════════════════════════════════════════════
    JPanel buildResultScreen() {
        JPanel panel = new BgPanel();
        panel.setLayout(new GridBagLayout());
        panel.setPreferredSize(new Dimension(520, 340));

        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));

        JLabel title = pixelLabel("Love Meter", 28);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(title);
        inner.add(Box.createVerticalStrut(18));

        // White result card
        JPanel card = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 40));
                g2.fillRoundRect(5, 5, getWidth() - 2, getHeight() - 2, 20, 20);
                g2.setColor(WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(DARK_RED);
                g2.setStroke(new BasicStroke(3));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 20, 20);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setMaximumSize(new Dimension(400, 210));
        card.setBorder(BorderFactory.createEmptyBorder(18, 24, 22, 24));

        JPanel cardHeader = new JPanel(new BorderLayout());
        cardHeader.setOpaque(false);
        JLabel rpTitle = new JLabel("Result Percentage");
        rpTitle.setFont(new Font("Arial", Font.BOLD, 16));
        rpTitle.setForeground(RESULT_RED);
        cardHeader.add(rpTitle, BorderLayout.WEST);
        JLabel butterfly = new JLabel("\uD83E\uDD8B");
        butterfly.setFont(new Font("Dialog", Font.PLAIN, 24));
        cardHeader.add(butterfly, BorderLayout.EAST);
        card.add(cardHeader);
        card.add(Box.createVerticalStrut(10));

        resultNamesLabel = new JLabel("\u2014 \u00D7 \u2014");
        resultNamesLabel.setFont(new Font("Arial", Font.BOLD, 13));
        resultNamesLabel.setForeground(TEXT_GRAY);
        resultNamesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(resultNamesLabel);
        card.add(Box.createVerticalStrut(10));

        resultBar = new JProgressBar(0, 100);
        resultBar.setStringPainted(false);
        resultBar.setForeground(BTN_RED);
        resultBar.setBackground(LIGHT_GRAY);
        resultBar.setBorderPainted(true);
        resultBar.setBorder(BorderFactory.createLineBorder(new Color(0xCCCCCC), 2));
        resultBar.setMaximumSize(new Dimension(360, 18));
        resultBar.setPreferredSize(new Dimension(360, 18));
        card.add(resultBar);
        card.add(Box.createVerticalStrut(8));

        resultPercentLabel = new JLabel("0%");
        resultPercentLabel.setFont(new Font("Arial", Font.BOLD, 26));
        resultPercentLabel.setForeground(new Color(0x555555));
        resultPercentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(resultPercentLabel);

        resultMessageLabel = new JLabel(" ");
        resultMessageLabel.setFont(new Font("Courier New", Font.BOLD, 11));
        resultMessageLabel.setForeground(RESULT_RED);
        resultMessageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(resultMessageLabel);

        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(card);
        inner.add(Box.createVerticalStrut(18));

        RoundButton again = new RoundButton("Try Again");
        again.setAlignmentX(Component.CENTER_ALIGNMENT);
        again.addActionListener(e -> tryAgain());
        inner.add(again);

        panel.add(inner);
        return panel;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  FLAMES ALGORITHM — no randomization, conditional statements only
    // ════════════════════════════════════════════════════════════════════════

    String computeFlames(String name1, String name2) {
        char[] a = name1.toLowerCase().replaceAll("\\s+", "").toCharArray();
        char[] b = name2.toLowerCase().replaceAll("\\s+", "").toCharArray();

        boolean[] usedA = new boolean[a.length];
        boolean[] usedB = new boolean[b.length];

        // Step 1: Cross out matching letters
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                if (!usedA[i] && !usedB[j] && a[i] == b[j]) {
                    usedA[i] = true;
                    usedB[j] = true;
                    break;
                }
            }
        }

        // Step 2: Count remaining letters
        int count = 0;
        for (boolean u : usedA) if (!u) count++;
        for (boolean u : usedB) if (!u) count++;

        if (count == 0) return "Love";

        // Step 3: Eliminate FLAMES letters
        String[] flames   = { "F", "L", "A", "M", "E", "S" };
        boolean[] removed = new boolean[6];
        int remaining     = 6;
        int idx           = 0;

        while (remaining > 1) {
            int steps = count;
            while (steps > 0) {
                if (!removed[idx]) steps--;
                if (steps > 0) idx = (idx + 1) % 6;
            }
            removed[idx] = true;
            remaining--;
            idx = (idx + 1) % 6;
            while (removed[idx]) idx = (idx + 1) % 6;
        }

        // Step 4: Return survivor — conditional statements
        if      (!removed[0]) return "Friends";
        else if (!removed[1]) return "Love";
        else if (!removed[2]) return "Affection";
        else if (!removed[3]) return "Marriage";
        else if (!removed[4]) return "Enemy";
        else                  return "Siblings";
    }

    int getPercentage(String result) {
        if      (result.equals("Marriage"))  return 95;
        else if (result.equals("Love"))      return 85;
        else if (result.equals("Affection")) return 70;
        else if (result.equals("Friends"))   return 55;
        else if (result.equals("Siblings"))  return 40;
        else /* Enemy */                     return 10;
    }

    String getMessage(String result) {
        if      (result.equals("Marriage"))  return "PERFECT MATCH !";
        else if (result.equals("Love"))      return "TRUE LOVE !";
        else if (result.equals("Affection")) return "GOOD MATCH !";
        else if (result.equals("Friends"))   return "GREAT FRIENDS !";
        else if (result.equals("Siblings"))  return "JUST LIKE SIBLINGS !";
        else /* Enemy */                     return "BETTER BE FRIENDS.";
    }

    // ════════════════════════════════════════════════════════════════════════
    //  LOGIC
    // ════════════════════════════════════════════════════════════════════════
    void startMeter() {
        pendingN1 = tf1.getText().trim();
        pendingN2 = tf2.getText().trim();

        if (pendingN1.isEmpty() || pendingN2.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter both names!", "Missing Input",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        progressBar.setValue(0);
        cards.show(root, "PROCESSING");

        int[] prog = {0};
        progressTimer = new Timer(40, null);
        progressTimer.addActionListener(e -> {
            prog[0] += 2;
            progressBar.setValue(Math.min(prog[0], 100));
            if (prog[0] >= 100) {
                progressTimer.stop();
                showResult(pendingN1, pendingN2);
            }
        });
        progressTimer.start();
    }

    void showResult(String n1, String n2) {
        String flamesResult = computeFlames(n1, n2);
        int    pct          = getPercentage(flamesResult);
        String msg          = getMessage(flamesResult);

        resultNamesLabel.setText(n1 + " \u00D7 " + n2);
        resultPercentLabel.setText(pct + "%");
        resultMessageLabel.setText(msg);
        resultBar.setValue(0);
        cards.show(root, "RESULT");

        int[] v = {0};
        Timer anim = new Timer(12, null);
        anim.addActionListener(e -> {
            v[0]++;
            resultBar.setValue(Math.min(v[0], pct));
            if (v[0] >= pct) ((Timer) e.getSource()).stop();
        });
        anim.start();
    }

    void tryAgain() {
        tf1.setText("");
        tf2.setText("");
        resultBar.setValue(0);
        cards.show(root, "INPUT");
    }

    // ════════════════════════════════════════════════════════════════════════
    //  CUSTOM COMPONENTS
    // ════════════════════════════════════════════════════════════════════════

    /** Animated floating-hearts background */
    static class BgPanel extends JPanel {
        float[] hx, hy, hspeed, halpha, hsize;
        Timer anim;

        BgPanel() {
            setBackground(BG);
            int N = 16;
            hx = new float[N]; hy = new float[N];
            hspeed = new float[N]; halpha = new float[N]; hsize = new float[N];
            Random rng = new Random();
            for (int i = 0; i < N; i++) {
                hx[i]     = rng.nextFloat();
                hy[i]     = rng.nextFloat();
                hspeed[i] = 0.002f + rng.nextFloat() * 0.003f;
                halpha[i] = 0.06f  + rng.nextFloat() * 0.08f;
                hsize[i]  = 14 + rng.nextFloat() * 14;
            }
            anim = new Timer(50, e -> repaint());
            anim.start();
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            for (int i = 0; i < hx.length; i++) {
                hy[i] -= hspeed[i];
                if (hy[i] < -0.05f) hy[i] = 1.05f;
                g2.setFont(new Font("Dialog", Font.PLAIN, (int) hsize[i]));
                g2.setColor(new Color(1f, 1f, 1f, halpha[i]));
                g2.drawString("\u2764", (int)(hx[i] * getWidth()), (int)(hy[i] * getHeight()));
            }
            g2.dispose();
        }
    }

    JLabel pixelLabel(String text, int size) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Courier New", Font.BOLD, size));
        l.setForeground(WHITE);
        l.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        return l;
    }

    /** Pixel-art heart drawn with a grid of filled rectangles */
    JLabel pixelHeartLabel() {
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
                            g2.setColor(hi ? new Color(0xFF6666) : BTN_RED);
                            g2.fillRect(c * u, r * u, u, u);
                        }
                g2.dispose();
            }
            public Dimension getPreferredSize() { return new Dimension(44, 44); }
        };
    }

    JTextField roundField(String placeholder) {
        JTextField tf = new JTextField(18) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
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
        tf.setBackground(WHITE);
        tf.setPreferredSize(new Dimension(320, 42));
        return tf;
    }

    /** Rounded pill button with hover + shadow */
    static class RoundButton extends JButton {
        boolean hovered = false;

        RoundButton(String text) {
            super(text);
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setFont(new Font("Courier New", Font.BOLD, 13));
            setForeground(WHITE);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                public void mouseExited (MouseEvent e) { hovered = false; repaint(); }
            });
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0x660000));
            g2.fillRoundRect(4, 5, getWidth() - 4, getHeight() - 4, 30, 30);
            g2.setColor(hovered ? new Color(0xE02222) : BTN_RED);
            g2.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 30, 30);
            g2.setColor(new Color(0x660000));
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(1, 1, getWidth() - 6, getHeight() - 5, 30, 30);
            super.paintComponent(g);
            g2.dispose();
        }

        public Dimension getPreferredSize() {
            Dimension d = super.getPreferredSize();
            return new Dimension(d.width + 50, d.height + 14);
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MAIN
    // ════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(LoveMeter::new);
    }
}
