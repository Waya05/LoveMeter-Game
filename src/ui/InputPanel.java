package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InputPanel extends JPanel {

    private final MainFrame frame;
    JTextField tf1, tf2;

    public InputPanel(MainFrame frame) {
        this.frame = frame;
        setOpaque(false);
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(200, 100));
        buildUI();
    }

    private void buildUI() {
        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));

        JLabel title = Widgets.pixelLabel("Love Meter", 42);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        inner.add(title);
        inner.add(Box.createVerticalStrut(28));

        tf1 = Widgets.roundField("Enter the First Name");
        inner.add(inputRow(tf1));
        inner.add(Box.createVerticalStrut(12));

        tf2 = Widgets.roundField("Enter the Second Name");
        inner.add(inputRow(tf2));
        inner.add(Box.createVerticalStrut(24));

        Widgets.CuteButton submit = new Widgets.CuteButton("Submit");
        submit.setAlignmentX(Component.CENTER_ALIGNMENT);
        submit.setPreferredSize(new Dimension(100, 20));
        submit.setMaximumSize(new Dimension(100, 20));
        submit.addActionListener(e -> onSubmit());
        inner.add(submit);

        ActionListener enter = e -> onSubmit();
        tf1.addActionListener(enter);
        tf2.addActionListener(enter);

        add(inner);
    }

    private JPanel inputRow(JTextField tf) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        row.setOpaque(false);
        row.add(Widgets.pixelHeartLabel());
        row.add(tf);
        return row;
    }

    private void onSubmit() {
        String n1 = tf1.getText().trim();
        String n2 = tf2.getText().trim();
        if (n1.isEmpty() || n2.isEmpty()) {
            JOptionPane.showMessageDialog(frame,
                    "Please enter both names!", "Missing Input",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        frame.getProcessingPanel().start(n1, n2);
        frame.showProcessing();
    }
}
