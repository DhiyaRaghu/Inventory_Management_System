package product;

public class Product {

    public int id;
    public String name;
    public int price;
    public int stockQuantity;

    public Product() {
    }

    public Product(int id, String name, int price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void increaseStock(int amount) {
        if (amount > 0) {
            stockQuantity += amount;
            System.out.println("Stock increased");
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void decreaseStock(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > stockQuantity) {
            System.out.println("Error: Insufficient stock");
        } else {
            stockQuantity -= amount;
            System.out.println("Stock decreased");
        }
    }

    public void Display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: Rs." + price);
        System.out.println("Stock Quantity: " + stockQuantity);
    }
}