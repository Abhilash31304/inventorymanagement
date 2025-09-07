package inventorymanagement;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryManagementStaff {
    private static Inventory inventory = new Inventory();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Inventory Management System - Staff");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Inventory Management System - Staff", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(titleLabel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        JButton addProductButton = new JButton("Add Product to Inventory");
        JButton viewInventoryButton = new JButton("View Inventory");
        JButton removeProductButton = new JButton("Remove Product from Inventory");
        JButton updateStockButton = new JButton("Update Product Stock");
        JButton searchProductButton = new JButton("Search Product by Name");
        JButton calculateValueButton = new JButton("Calculate Inventory Value");
        JButton exitButton = new JButton("Exit");

        menuPanel.add(addProductButton);
        menuPanel.add(viewInventoryButton);
        menuPanel.add(removeProductButton);
        menuPanel.add(updateStockButton);
        menuPanel.add(searchProductButton);
        menuPanel.add(calculateValueButton);
        menuPanel.add(exitButton);
        frame.add(menuPanel, BorderLayout.CENTER);

        // Action Listeners
        addProductButton.addActionListener(e -> openAddProductDialog());
        viewInventoryButton.addActionListener(e -> displayInventory(frame));
        removeProductButton.addActionListener(e -> openRemoveProductDialog(frame));
        updateStockButton.addActionListener(e -> openUpdateStockDialog(frame));
        searchProductButton.addActionListener(e -> openSearchProductDialog(frame));
        calculateValueButton.addActionListener(e -> calculateInventoryValue(frame));
        exitButton.addActionListener(e -> frame.dispose());

        frame.setVisible(true);
    }

    // Open Add Product Dialog
    private static void openAddProductDialog() {
        JFrame addProductFrame = new JFrame("Add Product");
        addProductFrame.setSize(400, 300);
        addProductFrame.setLayout(new GridLayout(5, 2, 10, 10));

        JTextField productIdField = new JTextField();
        JTextField productNameField = new JTextField();
        JTextField quantityField = new JTextField();
        JTextField priceField = new JTextField();
        JButton addButton = new JButton("Add Product");

        addProductFrame.add(new JLabel("Product ID:"));
        addProductFrame.add(productIdField);
        addProductFrame.add(new JLabel("Product Name:"));
        addProductFrame.add(productNameField);
        addProductFrame.add(new JLabel("Quantity:"));
        addProductFrame.add(quantityField);
        addProductFrame.add(new JLabel("Price:"));
        addProductFrame.add(priceField);
        addProductFrame.add(new JLabel());
        addProductFrame.add(addButton);

        addButton.addActionListener(event -> {
            try {
                int productId = Integer.parseInt(productIdField.getText().trim());
                String productName = productNameField.getText().trim();
                int quantity = Integer.parseInt(quantityField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());

                if (quantity < 0 || price < 0) {
                    throw new IllegalArgumentException("Quantity and Price must be non-negative.");
                }

                Product product = new Product(productId, productName, quantity, price);
                inventory.addProduct(product);

                JOptionPane.showMessageDialog(addProductFrame, "Product added successfully!");
                addProductFrame.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(addProductFrame, "Invalid input. Please enter numeric values for ID, Quantity, and Price.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(addProductFrame, ex.getMessage());
            }
        });

        addProductFrame.setVisible(true);
    }

    // Display Inventory
    private static void displayInventory(JFrame parentFrame) {
        if (inventory.getProducts().isEmpty()) {
            JOptionPane.showMessageDialog(parentFrame, "No products in inventory.");
        } else {
            StringBuilder inventoryList = new StringBuilder("Inventory:\n");
            for (Product product : inventory.getProducts()) {
                inventoryList.append(product).append("\n");
            }
            JOptionPane.showMessageDialog(parentFrame, inventoryList.toString());
        }
    }

    // Open Remove Product Dialog
    private static void openRemoveProductDialog(JFrame parentFrame) {
        String input = JOptionPane.showInputDialog("Enter Product ID to remove:");
        if (input != null && !input.isEmpty()) {
            try {
                int productId = Integer.parseInt(input.trim());
                Product product = inventory.findProductById(productId);
                if (product != null) {
                    inventory.removeProduct(productId);
                    JOptionPane.showMessageDialog(parentFrame, "Product removed successfully.");
                } else {
                    JOptionPane.showMessageDialog(parentFrame, "Product ID not found.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(parentFrame, "Invalid Product ID.");
            }
        }
    }

    // Open Update Stock Dialog
    private static void openUpdateStockDialog(JFrame parentFrame) {
        String input = JOptionPane.showInputDialog("Enter Product ID to update stock:");
        if (input != null && !input.isEmpty()) {
            try {
                int productId = Integer.parseInt(input.trim());
                Product product = inventory.findProductById(productId);
                if (product != null) {
                    String quantityInput = JOptionPane.showInputDialog("Enter quantity change:");
                    if (quantityInput != null && !quantityInput.isEmpty()) {
                        int quantityChange = Integer.parseInt(quantityInput.trim());
                        inventory.updateProductStock(productId, quantityChange);
                        JOptionPane.showMessageDialog(parentFrame, "Stock updated successfully.");
                    }
                } else {
                    JOptionPane.showMessageDialog(parentFrame, "Product ID not found.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(parentFrame, "Invalid input.");
            }
        }
    }

    // Open Search Product Dialog
    private static void openSearchProductDialog(JFrame parentFrame) {
        String productName = JOptionPane.showInputDialog("Enter Product Name to search:");
        if (productName != null && !productName.trim().isEmpty()) {
            List<Product> matchingProducts = inventory.searchProductsByName(productName);
            if (matchingProducts.isEmpty()) {
                JOptionPane.showMessageDialog(parentFrame, "No matching products found.");
            } else {
                StringBuilder productList = new StringBuilder("Matching Products:\n");
                for (Product product : matchingProducts) {
                    productList.append(product).append("\n");
                }
                JOptionPane.showMessageDialog(parentFrame, productList.toString());
            }
        }
    }

    // Calculate Inventory Value
    private static void calculateInventoryValue(JFrame parentFrame) {
        double totalValue = inventory.calculateTotalValue();
        JOptionPane.showMessageDialog(parentFrame, "Total Inventory Value: ₹" + totalValue);
    }
}
