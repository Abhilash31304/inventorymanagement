package inventorymanagement;

public class Warehouse {
    private int warehouseId;
    private String name;
    private String location;

    public Warehouse(int warehouseId, String name, String location) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Warehouse name cannot be null or empty.");
        }
        if (location == null || location.isEmpty()) {
            throw new IllegalArgumentException("Warehouse location cannot be null or empty.");
        }
        this.warehouseId = warehouseId;
        this.name = name;
        this.location = location;
    }

    public int getWarehouseId() {
        return warehouseId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Warehouse ID: " + warehouseId + ", Name: " + name + ", Location: " + location;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Warehouse warehouse = (Warehouse) obj;
        return warehouseId == warehouse.warehouseId &&
               name.equals(warehouse.name) &&
               location.equals(warehouse.location);
    }

    @Override
    public int hashCode() {
        int result = Integer.hashCode(warehouseId);
        result = 31 * result + name.hashCode();
        result = 31 * result + location.hashCode();
        return result;
    }
}
