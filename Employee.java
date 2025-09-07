package inventorymanagement;

class Employee {
    private int employeeID;
    private String name;
    private String contactNumber;
    private String email;

    // Constructor with basic validation
    public Employee(int employeeID, String name, String contactNumber, String email) {
        if (employeeID < 0) {
            throw new IllegalArgumentException("Employee ID cannot be negative.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        this.employeeID = employeeID;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    // Getters
    public int getEmployeeID() {
        return employeeID;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    // Helper to check email validity
    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    // Method to get employee details
    public String getEmployeeDetails() {
        return "Employee ID: " + employeeID + ", Name: " + name +
               ", Contact: " + contactNumber + ", Email: " + email;
    }

    @Override
    public String toString() {
        return getEmployeeDetails();
    }
}
