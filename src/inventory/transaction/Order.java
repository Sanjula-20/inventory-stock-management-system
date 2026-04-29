 package inventory.transaction;
import inventory.model.Inventory;

public abstract class Order {
    public String orderId;
    public String orderDate;
    public double totalAmount;
    public String paymentStatus;
    public String orderStatus;
    public String createdBy;
    public String approvedBy;
    public String remarks;
    public double taxAmount;
    public double discountAmount;

    public abstract void processOrder();
}