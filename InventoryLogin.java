package inventorymanagement;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

// Main Login Class
public class InventoryLogin {
    private static final Map<String, String> adminCredentials = new HashMap<>();
    private static final Map<String, String> staffCredentials = new HashMap<>();

    static {
        // Predefined credentials (replace with database or external storage later)
        adminCredentials.put("admin", "admin123");
        staffCredentials.put("staff", "staff123");
    }

    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("Inventory Management Login");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Title
        JLabel titleLabel = new JLabel("Login to Inventory Management System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Login Panel
        JPanel loginPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JLabel userLabel = new JLabel("Username:");
        JTextField userText = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passText = new JPasswordField();
        loginPanel.add(userLabel);
        loginPanel.add(userText);
        loginPanel.add(passLabel);
        loginPanel.add(passText);
        frame.add(loginPanel, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton adminLoginButton = new JButton("Admin Login");
        JButton staffLoginButton = new JButton("Staff Login");
        buttonPanel.add(adminLoginButton);
        buttonPanel.add(staffLoginButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Add Tooltips for better UX
        userText.setToolTipText("Enter your username.");
        passText.setToolTipText("Enter your password.");
        adminLoginButton.setToolTipText("Login as Admin.");
        staffLoginButton.setToolTipText("Login as Staff.");

        // Login Action Listeners
        adminLoginButton.addActionListener(e -> {
            String username = userText.getText().trim();
            String password = new String(passText.getPassword());

            if (validateCredentials(username, password, "admin")) {
                JOptionPane.showMessageDialog(frame, "Admin Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                frame.dispose();
                InventoryManagementUI.main(null); // Launch Admin UI
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Admin Credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        staffLoginButton.addActionListener(e -> {
            String username = userText.getText().trim();
            String password = new String(passText.getPassword());

            if (validateCredentials(username, password, "staff")) {
                JOptionPane.showMessageDialog(frame, "Staff Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                frame.dispose();
                InventoryManagementStaff.main(null); // Launch Staff UI
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Staff Credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Set initial focus
        userText.requestFocusInWindow();
        frame.setVisible(true);
    }

    // Validate Credentials (Generic Method)
    private static boolean validateCredentials(String username, String password, String userType) {
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Username and Password cannot be empty.", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if ("admin".equalsIgnoreCase(userType)) {
            return adminCredentials.containsKey(username) && adminCredentials.get(username).equals(password);
        } else if ("staff".equalsIgnoreCase(userType)) {
            return staffCredentials.containsKey(username) && staffCredentials.get(username).equals(password);
        }
        return false;
    }
}
