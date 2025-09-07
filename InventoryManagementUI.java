package inventorymanagement;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class InventoryManagementUI {
    private static Inventory inventory = new Inventory();
    private static Admin admin = new Admin(); // Single instance for Admin

    public static void main(String[] args) {
        JFrame frame = new JFrame("Inventory Management System - Admin");
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Inventory Management System - Admin", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Menu Panel
        JPanel menuPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        JButton addProductButton = new JButton("Add Product to Inventory");
        JButton removeProductButton = new JButton("Remove Product from Inventory");
        JButton viewInventoryButton = new JButton("View Inventory");
        JButton updateStockButton = new JButton("Update Product Stock");
        JButton searchProductButton = new JButton("Search Product by Name");
        JButton calculateValueButton = new JButton("Calculate Inventory Value");
        JButton manageWarehouseButton = new JButton("Manage Warehouse");
        JButton removeWarehouseButton = new JButton("Remove Warehouse");
        JButton displayWarehousesButton = new JButton("Display Warehouses");
        JButton addEmployeeButton = new JButton("Add Employee");
        JButton removeEmployeeButton = new JButton("Remove Employee");
        JButton displayEmployeesButton = new JButton("Display Employees");
        JButton addSupplierButton = new JButton("Add Supplier Details");
        JButton supplierOrdersButton = new JButton("Supplier Orders");
        JButton displaySuppliersButton = new JButton("Display Suppliers");
        JButton exitButton = new JButton("Exit");

        menuPanel.add(addProductButton);
        menuPanel.add(removeProductButton);
        menuPanel.add(viewInventoryButton);
        menuPanel.add(updateStockButton);
        menuPanel.add(searchProductButton);
        menuPanel.add(calculateValueButton);
        menuPanel.add(manageWarehouseButton);
        menuPanel.add(removeWarehouseButton);
        menuPanel.add(displayWarehousesButton);
        menuPanel.add(addEmployeeButton);
        menuPanel.add(removeEmployeeButton);
        menuPanel.add(displayEmployeesButton);
        menuPanel.add(addSupplierButton);
        menuPanel.add(supplierOrdersButton);
        menuPanel.add(displaySuppliersButton);
        menuPanel.add(exitButton);
        frame.add(menuPanel, BorderLayout.CENTER);

        // Action Listeners
        addProductButton.addActionListener(e -> {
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
                    int productId = Integer.parseInt(productIdField.getText());
                    String productName = productNameField.getText();
                    int quantity = Integer.parseInt(quantityField.getText());
                    double price = Double.parseDouble(priceField.getText());

                    Product product = new Product(productId, productName, quantity, price);
                    inventory.addProduct(product);

                    JOptionPane.showMessageDialog(addProductFrame, "Product added successfully!");
                    addProductFrame.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addProductFrame, "Invalid input. Please enter correct values.");
                }
            });

            addProductFrame.setVisible(true);
        });

        removeProductButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter Product ID to remove:");
            if (input != null && !input.isEmpty()) {
                try {
                    int productId = Integer.parseInt(input);
                    inventory.removeProduct(productId);
                    JOptionPane.showMessageDialog(frame, "Product removed successfully.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid Product ID.");
                }
            }
        });

        updateStockButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter Product ID to update stock:");
            if (input != null && !input.isEmpty()) {
                try {
                    int productId = Integer.parseInt(input);
                    String quantityInput = JOptionPane.showInputDialog("Enter quantity change:");
                    if (quantityInput != null && !quantityInput.isEmpty()) {
                        int quantityChange = Integer.parseInt(quantityInput);
                        inventory.updateProductStock(productId, quantityChange);
                        JOptionPane.showMessageDialog(frame, "Stock updated successfully.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid input.");
                }
            }
        });

        viewInventoryButton.addActionListener(e -> {
            StringBuilder inventoryList = new StringBuilder("Inventory:\n");
            for (Product product : inventory.getProducts()) {
                inventoryList.append(product).append("\n");
            }
            JOptionPane.showMessageDialog(frame, inventoryList.toString());
        });

        searchProductButton.addActionListener(e -> {
            String productName = JOptionPane.showInputDialog("Enter Product Name to search:");
            if (productName != null && !productName.trim().isEmpty()) {
                List<Product> matchingProducts = new ArrayList<>();
                for (Product product : inventory.getProducts()) {
                    if (product.getName().toLowerCase().contains(productName.toLowerCase())) {
                        matchingProducts.add(product);
                    }
                }
                if (matchingProducts.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "No matching products found.");
                } else {
                    StringBuilder productList = new StringBuilder("Matching Products:\n");
                    for (Product product : matchingProducts) {
                        productList.append(product).append("\n");
                    }
                    JOptionPane.showMessageDialog(frame, productList.toString());
                }
            }
        });

        calculateValueButton.addActionListener(e -> {
            double totalValue = 0.0;
            for (Product product : inventory.getProducts()) {
                totalValue += product.getPrice() * product.getQuantity();
            }
            JOptionPane.showMessageDialog(frame, "Total Inventory Value: ₹" + totalValue);
        });

        manageWarehouseButton.addActionListener(e -> {
            JFrame addWarehouseFrame = new JFrame("Add Warehouse");
            addWarehouseFrame.setSize(400, 300);
            addWarehouseFrame.setLayout(new GridLayout(4, 2, 10, 10));

            JTextField warehouseIdField = new JTextField();
            JTextField warehouseNameField = new JTextField();
            JTextField locationField = new JTextField();
            JButton addButton = new JButton("Add Warehouse");

            addWarehouseFrame.add(new JLabel("Warehouse ID:"));
            addWarehouseFrame.add(warehouseIdField);
            addWarehouseFrame.add(new JLabel("Warehouse Name:"));
            addWarehouseFrame.add(warehouseNameField);
            addWarehouseFrame.add(new JLabel("Location:"));
            addWarehouseFrame.add(locationField);
            addWarehouseFrame.add(new JLabel());
            addWarehouseFrame.add(addButton);

            addButton.addActionListener(event -> {
                try {
                    int warehouseId = Integer.parseInt(warehouseIdField.getText());
                    String name = warehouseNameField.getText();
                    String location = locationField.getText();

                    Warehouse warehouse = new Warehouse(warehouseId, name, location);
                    admin.addWarehouse(warehouse);

                    JOptionPane.showMessageDialog(addWarehouseFrame, "Warehouse added successfully!");
                    addWarehouseFrame.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addWarehouseFrame, "Invalid input. Please enter correct values.");
                }
            });

            addWarehouseFrame.setVisible(true);
        });

        removeWarehouseButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter Warehouse ID to remove:");
            if (input != null && !input.isEmpty()) {
                try {
                    int warehouseId = Integer.parseInt(input);
                    admin.removeWarehouse(warehouseId);
                    JOptionPane.showMessageDialog(frame, "Warehouse removed successfully.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid Warehouse ID.");
                }
            }
        });

        addEmployeeButton.addActionListener(e -> {
            JFrame addEmployeeFrame = new JFrame("Add Employee");
            addEmployeeFrame.setSize(400, 300);
            addEmployeeFrame.setLayout(new GridLayout(5, 2, 10, 10));

            JTextField employeeIdField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField contactField = new JTextField();
            JTextField emailField = new JTextField();
            JButton addButton = new JButton("Add Employee");

            addEmployeeFrame.add(new JLabel("Employee ID:"));
            addEmployeeFrame.add(employeeIdField);
            addEmployeeFrame.add(new JLabel("Name:"));
            addEmployeeFrame.add(nameField);
            addEmployeeFrame.add(new JLabel("Contact:"));
            addEmployeeFrame.add(contactField);
            addEmployeeFrame.add(new JLabel("Email:"));
            addEmployeeFrame.add(emailField);
            addEmployeeFrame.add(new JLabel());
            addEmployeeFrame.add(addButton);

            addButton.addActionListener(event -> {
                try {
                    int employeeId = Integer.parseInt(employeeIdField.getText());
                    String name = nameField.getText();
                    String contact = contactField.getText();
                    String email = emailField.getText();

                    Employee employee = new Employee(employeeId, name, contact, email);
                    admin.addEmployee(employee);

                    JOptionPane.showMessageDialog(addEmployeeFrame, "Employee added successfully!");
                    addEmployeeFrame.dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addEmployeeFrame, "Invalid input. Please enter correct values.");
                }
            });

            addEmployeeFrame.setVisible(true);
        });

        displayWarehousesButton.addActionListener(e -> {
            StringBuilder warehouseList = new StringBuilder("Warehouses:\n");
            for (Warehouse warehouse : admin.getWarehouses()) {
                warehouseList.append(warehouse).append("\n");
            }
            JOptionPane.showMessageDialog(frame, warehouseList.toString());
        });

        displayEmployeesButton.addActionListener(e -> {
            StringBuilder employeeList = new StringBuilder("Employees:\n");
            for (Employee employee : admin.getEmployees()) {
                employeeList.append(employee).append("\n");
            }
            JOptionPane.showMessageDialog(frame, employeeList.toString());
        });

        exitButton.addActionListener(e -> {
            System.exit(0);
        });

        frame.setVisible(true);
    }
}
