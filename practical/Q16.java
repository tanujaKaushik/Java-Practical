import javax.swing.*;
import java.awt.*;

public class Q16 {
// public class LayoutDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Layout Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Top panel with FlowLayout
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Control Panel"));
        topPanel.add(new JButton("Start"));
        topPanel.add(new JButton("Stop"));

        // Center panel with GridLayout
        JPanel centerPanel = new JPanel(new GridLayout(2, 2));
        centerPanel.add(new JLabel("Option A"));
        centerPanel.add(new JCheckBox());
        centerPanel.add(new JLabel("Option B"));
        centerPanel.add(new JCheckBox());

        // Bottom panel with BorderLayout
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(new JButton("Apply"), BorderLayout.WEST);
        bottomPanel.add(new JButton("Cancel"), BorderLayout.EAST);

        // Add panels to frame
        frame.setLayout(new BorderLayout());
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
