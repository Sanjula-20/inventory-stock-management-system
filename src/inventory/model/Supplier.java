package inventory.model;

public class Supplier {

    public String name;

    public Supplier(String name) {
        this.name = name;
    }

    public String toString() {
        return "Supplier: " + name;
    }
}