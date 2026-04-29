package inventory.model;

import java.time.LocalDateTime;

public class Product {

    private static int idCounter = 1;

    public String productId;
    public String name;
    public String category;
    public double price;
    public int quantity;

    public String status;

    public String createdBy;
    public String updatedBy;

    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;

    public Product(String name, String category, double price, int quantity, String user) {

        this.productId = "P" + idCounter++;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;

        this.status = "ACTIVE";

        this.createdBy = user;
        this.updatedBy = user;

        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void addStock(int qty, String user) {

        this.quantity += qty;
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    public void reduceStock(int qty, String user) {

        this.quantity -= qty;
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    public void updatePrice(double newPrice, String user) {

        this.price = newPrice;
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate(String user) {

        this.status = "INACTIVE";
        this.updatedBy = user;
        this.updatedAt = LocalDateTime.now();
    }

    public String toString() {

        return productId + "  |  " +
                name + "  |  " +
                category + "  |  Price: " +
                price + "  |  Qty: " +
                quantity + "  |  Status: " +
                status;
    }
}