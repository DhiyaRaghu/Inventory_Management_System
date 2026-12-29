package Orders;

import inventory.Inventory;
import product.Product;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private Inventory inventory;
    private List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    public OrderService(Inventory inventory) {
        this.inventory = inventory;
    }

    public Order placeOrder(List<OrderItem> items) {
        Map<Integer, Integer> totalQuantities = new HashMap<>();

        for (OrderItem item : items) {
            Product p = inventory.findById(item.getProductId());

            if (p == null) {
                System.out.println("Product not found: " + item.getProductId());
                return null;
            }

            if (item.getQuantity() <= 0) {
                System.out.println("Invalid quantity for: " + p.name);
                return null;
            }

            totalQuantities.put(
                    item.getProductId(),
                    totalQuantities.getOrDefault(item.getProductId(), 0)
                            + item.getQuantity()
            );
        }

        for (Map.Entry<Integer, Integer> entry : totalQuantities.entrySet()) {
            Product p = inventory.findById(entry.getKey());

            if (entry.getValue() > p.stockQuantity) {
                System.out.println("Insufficient stock for: " + p.name);
                return null;
            }
        }

        for (Map.Entry<Integer, Integer> entry : totalQuantities.entrySet()) {
            Product p = inventory.findById(entry.getKey());
            p.stockQuantity -= entry.getValue();
        }

        Order order = new Order(nextOrderId++, items);
        orders.add(order);

        System.out.println("Order placed successfully!");
        return order;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
        nextOrderId = 1;

        for (Order order : orders) {
            if (order.getOrderId() >= nextOrderId) {
                nextOrderId = order.getOrderId() + 1;
            }
        }
    }

    public void viewOrderHistory() {
        if (orders.isEmpty()) {
            System.out.println("No orders available");
        } else {
            for (Order order : orders) {
                order.displayOrder();
                System.out.println("----------------");
            }
        }
    }
}
