package main;

import product.Product;
import inventory.Inventory;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Inventory inv = new Inventory();

        int choice;

        do {
            System.out.println("\n1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Increase Stock");
            System.out.println("4. Decrease Stock");
            System.out.println("5. Exit");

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
                    }
                    else {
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
                    }
                    else {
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
                    }
                    else {
                        System.out.println("Product not found");
                    }

                    break;

                case 5:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        sc.close();
    }
}