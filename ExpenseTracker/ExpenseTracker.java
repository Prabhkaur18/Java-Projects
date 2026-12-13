import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ExpenseTracker extends JFrame {
    private DefaultTableModel model;
    private JTable table;
    private JTextField dateField, categoryField, amountField;
    private final String FILE_NAME = "expenses.csv";

    public ExpenseTracker() {
        setTitle("Expense Tracker");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"Date", "Category", "Amount"}, 0);
        table = new JTable(model);
        loadData();

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        inputPanel.add(dateField);
        inputPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);

        JButton addBtn = new JButton("Add");
        JButton totalBtn = new JButton("Total");
        JButton saveBtn = new JButton("Save");
        inputPanel.add(addBtn);
        inputPanel.add(totalBtn);
        inputPanel.add(saveBtn);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addExpense());
        totalBtn.addActionListener(e -> showTotal());
        saveBtn.addActionListener(e -> saveData());
    }

    void addExpense() {
        String date = dateField.getText();
        String cat = categoryField.getText();
        String amt = amountField.getText();
        if (date.isEmpty() || cat.isEmpty() || amt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields required!");
            return;
        }
        try {
            Double.parseDouble(amt);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a number!");
            return;
        }
        model.addRow(new Object[]{date, cat, amt});
        dateField.setText("");
        categoryField.setText("");
        amountField.setText("");
    }

    void showTotal() {
        double total = 0;
        for (int i = 0; i < model.getRowCount(); i++) {
            total += Double.parseDouble(model.getValueAt(i, 2).toString());
        }
        JOptionPane.showMessageDialog(this, "Total Expense: ₹" + total);
    }

    void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(model.getValueAt(i, 0) + "," +
                           model.getValueAt(i, 1) + "," +
                           model.getValueAt(i, 2));
            }
            JOptionPane.showMessageDialog(this, "Data saved!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file!");
        }
    }

    void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 3) continue;
                model.addRow(new Object[]{parts[0], parts[1], parts[2]});
            }
        } catch (IOException ignored) {}
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTracker().setVisible(true));
    }
}
