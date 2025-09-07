package inventorymanagement;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> products;

    public Inventory() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(int productId) {
        products.removeIf(product -> product.getId() == productId);
    }

    public void updateProductStock(int productId, int quantityChange) {
        for (Product product : products) {
            if (product.getId() == productId) {
                product.setQuantity(product.getQuantity() + quantityChange);
                return;
            }
        }
    }

    public Product findProductById(int productId) {
        for (Product product : products) {
            if (product.getId() == productId) {
                return product;
            }
        }
        return null;
    }

    public List<Product> searchProductsByName(String name) {
        List<Product> matchingProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                matchingProducts.add(product);
            }
        }
        return matchingProducts;
    }

    public double calculateTotalValue() {
        double totalValue = 0.0;
        for (Product product : products) {
            totalValue += product.getPrice() * product.getQuantity();
        }
        return totalValue;
    }
    

    public List<Product> getProducts() {
        return products;
    }
}
