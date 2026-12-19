package inventory;

import product.Product;
import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {

        if (findById(p.id) != null) {
            System.out.println("Product ID already exists");
        } else {
            products.add(p);
            System.out.println("Product added successfully");
        }
    }

    public Product findById(int id) {

        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }

        return null;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void listProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available");
        } else {
            for (Product p : products) {
                p.Display();
                System.out.println("----------------");
            }
        }
    }
}