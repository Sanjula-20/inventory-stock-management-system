package inventory.transaction;
import inventory.model.Inventory;

public class PurchaseOrderDetails {
    public String purchaseOrderDetailId;
    public String purchaseOrderId;
    public String productId;
    public int quantityOrdered;
    public double unitPrice;
    public double discount;
    public double tax;
    public double totalPrice;
    public int receivedQuantity;
    public String remarks;

    public void calculateTotal() {
        totalPrice = (quantityOrdered * unitPrice) - discount + tax;
        System.out.println("Purchase Order Item Total = " + totalPrice);
    }
}