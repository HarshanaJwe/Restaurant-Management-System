import javax.swing.*; // For GUI components
import java.awt.*; // For layouts and UI utilities
import java.awt.event.ActionEvent; // For ActionEvent
import java.awt.event.ActionListener; // For ActionListener
import java.util.ArrayList; // For ArrayList to store food items

// FoodItem Class to Represent Each Item
class FoodItem {
    private String name;
    private double price;
    private int quantity;

    public FoodItem(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotal() {
        return price * quantity;
    }

    public String getDetails() {
        return String.format("%s - $%.2f x %d = $%.2f", name, price, quantity, calculateTotal());
    }
}

// Main Class for the Application
public class RestaurantManagementSystemA {
    public static void main(String[] args) {
        ArrayList<FoodItem> orderList = new ArrayList<>();

        // Set Look and Feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // JFrame Setup
        JFrame frame = new JFrame("Restaurant Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLayout(new BorderLayout(10, 10));

        // Input Panel (Top Section)
        JPanel inputPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Item to Order"));

        JLabel menuLabel = new JLabel("Menu:");
        JComboBox<String> menuDropdown = new JComboBox<>(new String[] {
            "Burger - $5.99",
            "Pizza - $8.99",
            "Pasta - $6.99",
            "Salad - $4.99",
            "Soda - $1.99"
        });

        JLabel quantityLabel = new JLabel("Quantity:");
        JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));

        JLabel totalLabel = new JLabel("Total for Item:");
        JTextField totalField = new JTextField();
        totalField.setEditable(false);

        inputPanel.add(menuLabel);
        inputPanel.add(menuDropdown);
        inputPanel.add(quantityLabel);
        inputPanel.add(quantitySpinner);
        inputPanel.add(totalLabel);
        inputPanel.add(totalField);

        // Button Panel (Middle Section)
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add to Order");
        JButton resetButton = new JButton("Reset");
        JButton clearOrderButton = new JButton("Clear Order");

        buttonPanel.add(addButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(clearOrderButton);

        // Summary Panel (Bottom Section)
        JPanel summaryPanel = new JPanel(new BorderLayout());
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Order Summary"));

        JTextArea orderSummary = new JTextArea();
        orderSummary.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(orderSummary);

        JLabel grandTotalLabel = new JLabel("Grand Total: $0.00");
        grandTotalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        grandTotalLabel.setForeground(Color.BLUE);

        summaryPanel.add(scrollPane, BorderLayout.CENTER);
        summaryPanel.add(grandTotalLabel, BorderLayout.SOUTH);

        // Action Listeners
        menuDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String selectedMenu = (String) menuDropdown.getSelectedItem();
                    int quantity = (int) quantitySpinner.getValue();
                    double price = Double.parseDouble(selectedMenu.split("\\$")[1]);
                    totalField.setText("$" + String.format("%.2f", price * quantity));
                } catch (Exception ex) {
                    totalField.setText("");
                }
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String selectedMenu = (String) menuDropdown.getSelectedItem();
                    int quantity = (int) quantitySpinner.getValue();

                    // Intentional runtime error: accessing an invalid array index
                    double price = Double.parseDouble(selectedMenu.split("\\$")[2]); // Error here
                    String name = selectedMenu.split(" - ")[0];

                    FoodItem item = new FoodItem(name, price, quantity);
                    orderList.add(item);

                    orderSummary.append(item.getDetails() + "\n");
                    double grandTotal = orderList.stream().mapToDouble(FoodItem::calculateTotal).sum();
                    grandTotalLabel.setText("Grand Total: $" + String.format("%.2f", grandTotal));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Error adding item.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quantitySpinner.setValue(1);
                totalField.setText("");
            }
        });

        clearOrderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                orderList.clear();
                orderSummary.setText("");
                grandTotalLabel.setText("Grand Total: $0.00");
            }
        });

        // Add Panels to Frame
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.add(summaryPanel, BorderLayout.SOUTH);

        // Show Frame
        frame.setVisible(true);
    }
}
