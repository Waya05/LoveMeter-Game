package ui;
import javax.swing.*;
import java.awt.*;

public class LoveFrame extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel     root       = new JPanel(cardLayout);
    private final LovePanel  lovePanel;

    public LoveFrame() {
        super("Love Meter");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        lovePanel = new LovePanel(this);

        root.setBackground(LovePanel.BG);
        root.add(lovePanel.buildInputScreen(),      "INPUT");
        root.add(lovePanel.buildProcessingScreen(), "PROCESSING");
        root.add(lovePanel.buildResultScreen(),     "RESULT");

        setContentPane(root);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void showInput()      { cardLayout.show(root, "INPUT"); }
    public void showProcessing() { cardLayout.show(root, "PROCESSING"); }
    public void showResult()     { cardLayout.show(root, "RESULT"); }
}
