import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Q17 {
// public class ExpenseTracker {
    private static double total = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Expense Tracker");
        frame.setSize(350, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nameField = new JTextField(10);
        JTextField amountField = new JTextField(5);
        JLabel totalLabel = new JLabel("Total: ₹0.0");
        JButton addButton = new JButton("Add Expense");

        DefaultListModel<String> expenseListModel = new DefaultListModel<>();
        JList<String> expenseList = new JList<>(expenseListModel);
        JScrollPane scrollPane = new JScrollPane(expenseList);

        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.add(new JLabel("Expense Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);
        inputPanel.add(addButton);
        inputPanel.add(totalLabel);

        frame.setLayout(new BorderLayout());
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String amtText = amountField.getText().trim();
            try {
                double amt = Double.parseDouble(amtText);
                total += amt;
                totalLabel.setText("Total: ₹" + total);
                expenseListModel.addElement(name + " - ₹" + amt);
                nameField.setText("");
                amountField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid amount.");
            }
        });

        frame.setVisible(true);
    }
}
