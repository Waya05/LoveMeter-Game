package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    static final Color BG         = new Color(0xA85A5A);
    static final Color DARK_RED   = new Color(0x7A3A3A);
    static final Color BTN_RED    = new Color(0xCC2222);
    static final Color WHITE      = Color.WHITE;
    static final Color LIGHT_GRAY = new Color(0xEEEEEE);
    static final Color TEXT_GRAY  = new Color(0x888888);
    static final Color RESULT_RED = new Color(0xCC2222);
        public static final Color RED_DARK = new Color(
            Math.min(255, BG.getRed() + 40),
            Math.min(255, BG.getGreen() + 40),
            Math.min(255, BG.getBlue() + 40));
        public static final Color TEXT_MUTED = new Color(0xBFAAAA);

    private final CardLayout   cardLayout = new CardLayout();
    private final JPanel       root       = new JPanel(cardLayout);

    private final IntroPanel      introPanel;
    private final InputPanel      inputPanel;
    private final ProcessingPanel processingPanel;
    private final ResultPanel     resultPanel;

    public MainFrame() {
        super("Love Meter");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        root.setBackground(BG);

        introPanel      = new IntroPanel(this);
        inputPanel      = new InputPanel(this);
        processingPanel = new ProcessingPanel(this);
        resultPanel     = new ResultPanel(this);

        root.add(introPanel,      "INTRO");
        root.add(inputPanel,      "INPUT");
        root.add(processingPanel, "PROCESSING");
        root.add(resultPanel,     "RESULT");

        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void showIntro()      { cardLayout.show(root, "INTRO"); }
    public void showInput()      { cardLayout.show(root, "INPUT"); }
    public void showProcessing() { cardLayout.show(root, "PROCESSING"); }
    public void showResult()     { cardLayout.show(root, "RESULT"); }

    public InputPanel      getInputPanel()      { return inputPanel; }
    public ProcessingPanel getProcessingPanel() { return processingPanel; }
    public ResultPanel     getResultPanel()     { return resultPanel; }
}
