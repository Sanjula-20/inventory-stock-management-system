package inventory.model;

public class Inventory {

    public String inventoryId;
    public Product product;
    public int availableStock;
    public int reservedStock;
    public int damagedStock;
    public String location;
    public double stockValue;
    public String lastUpdated;
    public String status;
    public String remarks;

    public Inventory() {
        this.availableStock = 0;
    }

    public void addStock(int qty) {
        availableStock += qty;
    }

    public void reduceStock(int qty) {
        if (qty <= availableStock) {
            availableStock -= qty;
        } else {
            System.out.println("Insufficient stock!");
        }
    }
}