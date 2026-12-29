package Orders;

public class OrderItem {

    private int productId;
    private int quantity;
    private int priceAtPurchase;

    public OrderItem(int productId, int quantity, int priceAtPurchase) {

        this.productId = productId;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPriceAtPurchase() {
        return priceAtPurchase;
    }

    public double getTotalPrice() {
        return quantity * priceAtPurchase;
    }
}