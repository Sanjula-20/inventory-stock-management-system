package inventory.transaction;
import inventory.model.Inventory;

public class PurchaseOrder extends Order {
    public String purchaseOrderId;
    public String supplierId;
    public String expectedDeliveryDate;
    public String invoiceNumber;
    public String receivedStatus;

    @Override
    public void processOrder() {
        System.out.println("Processing Purchase Order: " + purchaseOrderId);
    }
}