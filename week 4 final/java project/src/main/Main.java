package main;

import product.Product;
import inventory.Inventory;
import Orders.Order;
import Orders.OrderItem;
import Orders.OrderService;
import storage.FileStorage;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inv = new Inventory();

        List<Product> savedProducts = FileStorage.loadProducts();
        for (Product p : savedProducts) {
            inv.addProduct(p);
        }

        OrderService orderService = new OrderService(inv);
        orderService.setOrders(FileStorage.loadOrders());

        System.out.println("Inventory Management System Started");
        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Place Order");
            System.out.println("6. View Order History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Product p = new Product();
                    System.out.print("Enter ID: ");
                    p.id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    p.name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    p.price = sc.nextInt();
                    System.out.print("Enter Stock Quantity: ");
                    p.stockQuantity = sc.nextInt();

                    if (p.price <= 0 || p.stockQuantity < 0) {
                        System.out.println("Invalid product details");
                    } else {
                        inv.addProduct(p);
                    }
                    break;

                case 2:
                    inv.listProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    Product p1 = inv.findById(id);

                    if (p1 != null) {
                        System.out.print("Enter amount: ");
                        int amount = sc.nextInt();
                        p1.increaseStock(amount);
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    id = sc.nextInt();
                    Product p2 = inv.findById(id);

                    if (p2 != null) {
                        System.out.print("Enter amount: ");
                        int amount = sc.nextInt();
                        p2.decreaseStock(amount);
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 5:
                    List<OrderItem> items = new ArrayList<>();
                    String more;

                    do {
                        System.out.print("Enter Product ID: ");
                        int productId = sc.nextInt();
                        Product product = inv.findById(productId);

                        if (product == null) {
                            System.out.println("Product not found");
                        } else {
                            System.out.print("Enter Quantity: ");
                            int quantity = sc.nextInt();

                            if (quantity <= 0) {
                                System.out.println("Invalid quantity");
                            } else {
                                OrderItem item = new OrderItem(
                                        productId,
                                        quantity,
                                        product.price
                                );
                                items.add(item);
                            }
                        }

                        System.out.print("Add another item? (yes/no): ");
                        more = sc.next();
                    } while (more.equalsIgnoreCase("yes"));

                    if (!items.isEmpty()) {
                        orderService.placeOrder(items);
                    }
                    break;

                case 6:
                    orderService.viewOrderHistory();
                    break;

                case 7:
                    FileStorage.saveProducts(inv.getProducts());
                    FileStorage.saveOrders(orderService.getOrders());
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 7);

        sc.close();
    }
}
