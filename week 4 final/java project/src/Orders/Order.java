package Orders;

import java.util.ArrayList;
import java.util.List;

public class Order {

    public enum Status {
        PENDING,
        COMPLETED,
        CANCELLED
    }

    private int orderId;

    private Status status;

    private List<OrderItem> items;

    public Order(int orderId, List<OrderItem> items) {

        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.status = Status.COMPLETED;
    }

    public int getOrderId() {
        return orderId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void displayOrder() {

        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Status: " + status);

        for (OrderItem item : items) {

            System.out.println("Product ID: " + item.getProductId());

            System.out.println("Quantity: " + item.getQuantity());

            System.out.println("Price: Rs." + item.getPriceAtPurchase());

            System.out.println("Total: Rs." + item.getTotalPrice());
        }
    }
}