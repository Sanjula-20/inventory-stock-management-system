package inventory.transaction;

public class StockTransaction {

    public String type;
    public String productName;
    public int quantity;

    public StockTransaction(String type, String productName, int quantity) {

        this.type = type;
        this.productName = productName;
        this.quantity = quantity;
    }

    public String toString() {

        return type + " | " + productName + " | Qty: " + quantity;
    }
}