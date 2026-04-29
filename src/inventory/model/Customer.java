package inventory.model;

public class Customer {

    public String name;

    public Customer(String name) {
        this.name = name;
    }

    public String toString() {
        return "Customer: " + name;
    }
}