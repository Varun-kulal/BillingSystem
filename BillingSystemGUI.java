import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BillingSystemGUI extends JFrame {
    private JTextField nameField, quantityField, priceField, discountField;
    private JTextArea billArea;

    public BillingSystemGUI() {
        setTitle("Billing System");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Use GridBagLayout for proper alignment
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Padding
        
        // Item Name
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        add(new JLabel("Item Name:"), gbc);
        nameField = new JTextField(15);
        gbc.gridx = 1;
        add(nameField, gbc);

        // Quantity
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Quantity:"), gbc);
        quantityField = new JTextField(5);
        gbc.gridx = 1;
        add(quantityField, gbc);

        // Price
        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Price:"), gbc);
        priceField = new JTextField(7);
        gbc.gridx = 1;
        add(priceField, gbc);

        // Add Item Button
        JButton addButton = new JButton("Add Item");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(addButton, gbc);

        // Bill Area
        billArea = new JTextArea(10, 30);
        billArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(billArea);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(scrollPane, gbc);

        // Discount Field
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1;
        add(new JLabel("Discount %:"), gbc);
        discountField = new JTextField(5);
        gbc.gridx = 1;
        add(discountField, gbc);

        // Buttons
        JButton totalButton = new JButton("Calculate Total");
        JButton clearButton = new JButton("Clear Bill");
        JButton printButton = new JButton("Print Bill");

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        add(totalButton, gbc);

        gbc.gridy = 7;
        add(clearButton, gbc);

        gbc.gridy = 8;
        add(printButton, gbc);

        setVisible(true);
    }

    public static void main(String[] args) {
        new BillingSystemGUI();
    }
}
