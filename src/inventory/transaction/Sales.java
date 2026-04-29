package inventory.transaction;
import inventory.model.Inventory;

public class Sales extends Order {
    public String salesId;
    public String customerId;
    public String saleDate;
    public String paymentMode;
    public String invoiceNumber;

    @Override
    public void processOrder() {
        System.out.println("Processing Sales Order: " + salesId);
    }
}