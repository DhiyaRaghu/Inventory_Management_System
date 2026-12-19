package storage;

import product.Product;
import Orders.Order;
import Orders.OrderItem;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    private static final String PRODUCT_FILE = "data/products.txt";

    private static final String ORDER_FILE = "data/orders.txt";

    // Save Products

    public static void saveProducts(List<Product> products) {

        new File("data").mkdirs();

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(PRODUCT_FILE))) {

            for (Product p : products) {

                bw.write(p.id + "," + p.name + "," +
                        p.price + "," + p.stockQuantity);

                bw.newLine();
            }

            System.out.println("Products saved successfully");

        } catch (IOException e) {

            System.out.println("Error saving products: " + e.getMessage());
        }
    }

    // Load Products

    public static List<Product> loadProducts() {

        List<Product> products = new ArrayList<>();

        File file = new File(PRODUCT_FILE);

        if (!file.exists()) {
            return products;
        }

        try (BufferedReader br =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    throw new IOException("Invalid product record");
                }

                Product p = new Product(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        Integer.parseInt(data[3])
                );

                if (p.price <= 0 || p.stockQuantity < 0) {
                    throw new IOException("Invalid product values");
                }

                products.add(p);
            }

        } catch (Exception e) {

            System.out.println("Error loading products: " + e.getMessage());

            products.clear();
        }

        return products;
    }

    // Save Orders

    public static void saveOrders(List<Order> orders) {

        new File("data").mkdirs();

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(ORDER_FILE))) {

            for (Order order : orders) {

                StringBuilder line = new StringBuilder();

                line.append(order.getOrderId())
                        .append(",")
                        .append(order.getStatus());

                for (OrderItem item : order.getItems()) {

                    line.append(",")
                            .append(item.getProductId())
                            .append(":")
                            .append(item.getQuantity())
                            .append(":")
                            .append(item.getPriceAtPurchase());
                }

                bw.write(line.toString());

                bw.newLine();
            }

            System.out.println("Orders saved successfully");

        } catch (IOException e) {

            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    // Load Orders

    public static List<Order> loadOrders() {

        List<Order> orders = new ArrayList<>();

        File file = new File(ORDER_FILE);

        if (!file.exists()) {
            return orders;
        }

        try (BufferedReader br =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length < 3) {
                    throw new IOException("Invalid order record");
                }

                int orderId = Integer.parseInt(data[0]);

                Order.Status status =
                        Order.Status.valueOf(data[1]);

                List<OrderItem> items = new ArrayList<>();

                for (int i = 2; i < data.length; i++) {

                    String[] itemData = data[i].split(":");

                    if (itemData.length != 3) {
                        throw new IOException("Invalid order item");
                    }

                    OrderItem item = new OrderItem(
                            Integer.parseInt(itemData[0]),
                            Integer.parseInt(itemData[1]),
                            Integer.parseInt(itemData[2])
                    );

                    items.add(item);
                }

                Order order = new Order(orderId, items);

                order.setStatus(status);

                orders.add(order);
            }

        } catch (Exception e) {

            System.out.println("Error loading orders: " + e.getMessage());

            orders.clear();
        }

        return orders;
    }
}