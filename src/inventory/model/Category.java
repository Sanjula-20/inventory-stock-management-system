package inventory.model;

public class Category {

    public String name;

    public Category(String name) {
        this.name = name;
    }

    public String toString() {
        return "Category: " + name;
    }
}