import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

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
        return String.format("%s - %.2f x %d = %.2f", name, price, quantity, calculateTotal());
    }
}

public class RestaurantManagementSystem {
    public static void main(String[] args) {
        // List to store all ordered items
        ArrayList<FoodItem> orderList = new ArrayList<>();

        // Create JFrame
        JFrame frame = new JFrame("Restaurant Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout(10, 10));

        // Top Panel for Inputs
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        JLabel menuLabel = new JLabel("Menu:");
        JComboBox<String> menuDropdown = new JComboBox<>(new String[] {
            "Burger - $5.99",
            "Pizza - $8.99",
            "Pasta - $6.99",
            "Salad - $4.99",
            "Soda - $1.99"
        });

        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityField = new JTextField();

        JLabel totalLabel = new JLabel("Total for Item:");
        JTextField totalField = new JTextField();
        totalField.setEditable(false);

        inputPanel.add(menuLabel);
        inputPanel.add(menuDropdown);
        inputPanel.add(quantityLabel);
        inputPanel.add(quantityField);
        inputPanel.add(totalLabel);
        inputPanel.add(totalField);

        // Middle Panel for Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add to Order");
        JButton resetButton = new JButton("Reset Fields");
        JButton clearOrderButton = new JButton("Clear Order");

        buttonPanel.add(addButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(clearOrderButton);

        // Bottom Panel for Order Summary
        JPanel summaryPanel = new JPanel(new BorderLayout());
        JTextArea orderSummary = new JTextArea();
        orderSummary.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(orderSummary);
        JLabel grandTotalLabel = new JLabel("Grand Total: $0.00");

        summaryPanel.add(new JLabel("Order Summary:"), BorderLayout.NORTH);
        summaryPanel.add(scrollPane, BorderLayout.CENTER);
        summaryPanel.add(grandTotalLabel, BorderLayout.SOUTH);

        // Add Action Listeners
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String selectedMenu = (String) menuDropdown.getSelectedItem();
                    int quantity = Integer.parseInt(quantityField.getText());

                    if (quantity <= 0) {
                        throw new IllegalArgumentException("Quantity must be greater than 0.");
                    }

                    String itemName = selectedMenu.split(" - ")[0];
                    double itemPrice = Double.parseDouble(selectedMenu.split("\\$")[1]);

                    FoodItem foodItem = new FoodItem(itemName, itemPrice, quantity);
                    orderList.add(foodItem);

                    // Update Order Summary
                    orderSummary.append(foodItem.getDetails() + "\n");

                    // Update Grand Total
                    double grandTotal = orderList.stream().mapToDouble(FoodItem::calculateTotal).sum();
                    grandTotalLabel.setText("Grand Total: $" + String.format("%.2f", grandTotal));

                    // Reset Fields
                    quantityField.setText("");
                    totalField.setText("");

                    JOptionPane.showMessageDialog(frame,
                            "Item Added to Order!",
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid Input. Please enter a valid quantity.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(frame,
                            ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                quantityField.setText("");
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

        // Menu Dropdown Listener for Total Calculation
        menuDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String selectedMenu = (String) menuDropdown.getSelectedItem();
                    int quantity = Integer.parseInt(quantityField.getText());
                    double itemPrice = Double.parseDouble(selectedMenu.split("\\$")[1]);
                    totalField.setText("$" + String.format("%.2f", itemPrice * quantity));
                } catch (NumberFormatException ex) {
                    totalField.setText("");
                }
            }
        });

        // Adding components to the frame
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.add(summaryPanel, BorderLayout.SOUTH);

        // Make frame visible
        frame.setVisible(true);
    }
}
