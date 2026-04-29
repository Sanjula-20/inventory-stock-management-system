package inventory.transaction;
import inventory.model.Inventory;

public class SalesDetails {
    public String salesDetailId;
    public String salesId;
    public String productId;
    public int quantitySold;
    public double unitPrice;
    public double discount;
    public double tax;
    public double totalPrice;
    public String returnStatus;
    public String remarks;

    public void calculateTotal() {
        totalPrice = (quantitySold * unitPrice) - discount + tax;
        System.out.println("Sales Item Total = " + totalPrice);
    }
}