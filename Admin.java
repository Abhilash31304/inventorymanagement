package inventorymanagement;

import java.util.ArrayList;
import java.util.List;

class Admin {
    private List<Employee> employees;
    private List<Warehouse> warehouses;

    // Default constructor
    public Admin() {
        this.employees = new ArrayList<>();
        this.warehouses = new ArrayList<>();
    }

    // Constructor with parameters (if needed)
    public Admin(List<Employee> employees, List<Warehouse> warehouses) {
        this.employees = new ArrayList<>(employees);
        this.warehouses = new ArrayList<>(warehouses);
    }

    // Add employee
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    // Remove employee by ID
    public void removeEmployee(int employeeID) {
        employees.removeIf(emp -> emp.getEmployeeID() == employeeID);
    }

    // Get all employees
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees); // Return a copy to maintain encapsulation
    }

    // Display all employees (returns a string for flexibility)
    public String displayEmployeeDetails() {
        if (employees.isEmpty()) {
            return "No employees to display.";
        }
        StringBuilder details = new StringBuilder("Employee Details:\n");
        for (Employee emp : employees) {
            details.append(emp.getEmployeeDetails()).append("\n");
        }
        return details.toString();
    }

    // Add warehouse
    public void addWarehouse(Warehouse warehouse) {
        warehouses.add(warehouse);
    }

    // Remove warehouse by ID
    public void removeWarehouse(int warehouseId) {
        warehouses.removeIf(warehouse -> warehouse.getWarehouseId() == warehouseId);
    }

    // Get all warehouses
    public List<Warehouse> getWarehouses() {
        return new ArrayList<>(warehouses); // Return a copy to maintain encapsulation
    }

    // Display all warehouses (returns a string for flexibility)
    public String displayWarehouseDetails() {
        if (warehouses.isEmpty()) {
            return "No warehouses to display.";
        }
        StringBuilder details = new StringBuilder("Warehouse Details:\n");
        for (Warehouse warehouse : warehouses) {
            details.append(warehouse).append("\n");
        }
        return details.toString();
    }
}
