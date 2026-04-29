package inventory.main;

import java.util.*;
import inventory.model.*;
import inventory.transaction.*;

public class MainApp {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<Category> categories = new ArrayList<>();
    static ArrayList<StockTransaction> transactions = new ArrayList<>();

    static String currentUser = "admin";

    public static void main(String[] args) {

        products = ProductFileHandler.loadProducts();

        int choice;

        do {

            System.out.println("\n==== Inventory & Stock Management System ====");

            System.out.println("1 Add Category");
            System.out.println("2 Display Categories");

            System.out.println("3 Add Product");
            System.out.println("4 Display Products");

            System.out.println("5 Purchase Stock");
            System.out.println("6 Sell Product");

            System.out.println("7 View Transactions");

            System.out.println("8 Search Product");

            System.out.println("9 Update Product Price");

            System.out.println("10 Deactivate Product");

            System.out.println("11 Low Stock Alert");

            System.out.println("12 Total Inventory Value");

            System.out.println("13 Save Products");

            System.out.println("14 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addCategory();
                    break;

                case 2:
                    displayCategories();
                    break;

                case 3:
                    addProduct();
                    break;

                case 4:
                    displayProducts();
                    break;

                case 5:
                    purchaseStock();
                    break;

                case 6:
                    sellProduct();
                    break;

                case 7:
                    viewTransactions();
                    break;

                case 8:
                    searchProduct();
                    break;

                case 9:
                    updatePrice();
                    break;

                case 10:
                    deactivateProduct();
                    break;

                case 11:
                    lowStockAlert();
                    break;

                case 12:
                    inventoryValue();
                    break;

                case 13:
                    ProductFileHandler.saveProducts(products);
                    System.out.println("Products saved");
                    break;

                case 14:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 14);
    }

    static void addCategory() {

        System.out.print("Enter Category Name: ");
        String name = sc.nextLine();

        categories.add(new Category(name));

        System.out.println("Category added");
    }

    static void displayCategories() {

        for (int i = 0; i < categories.size(); i++)
            System.out.println((i + 1) + " " + categories.get(i).name);
    }

    static void addProduct() {

        if (categories.isEmpty()) {

            System.out.println("Add category first");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        System.out.println("Select Category");

        displayCategories();

        int catChoice = sc.nextInt();
        sc.nextLine();

        String category = categories.get(catChoice - 1).name;

        Product p = new Product(name, category, price, qty, currentUser);

        products.add(p);

        System.out.println("Product Added ID = " + p.productId);
    }

    static void displayProducts() {

        for (Product p : products)
            System.out.println(p);
    }

    static void purchaseStock() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        for (Product p : products) {

            if (p.productId.equals(id) && p.status.equals("ACTIVE")) {

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();

                p.addStock(qty, currentUser);

                transactions.add(new StockTransaction("IN", p.name, qty));

                System.out.println("Stock updated");

                return;
            }
        }

        System.out.println("Product not found or inactive");
    }

    static void sellProduct() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        for (Product p : products) {

            if (p.productId.equals(id) && p.status.equals("ACTIVE")) {

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();

                if (p.quantity >= qty) {

                    p.reduceStock(qty, currentUser);

                    transactions.add(new StockTransaction("OUT", p.name, qty));

                    System.out.println("Sale completed");

                } else {

                    System.out.println("Insufficient stock");
                }

                return;
            }
        }

        System.out.println("Product not found or inactive");
    }

    static void viewTransactions() {

        for (StockTransaction t : transactions)
            System.out.println(t);
    }

    static void searchProduct() {

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        for (Product p : products)

            if (p.name.equalsIgnoreCase(name))
                System.out.println(p);
    }

    static void updatePrice() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        for (Product p : products) {

            if (p.productId.equals(id)) {

                System.out.print("Enter new price: ");
                double price = sc.nextDouble();
                sc.nextLine();

                p.updatePrice(price, currentUser);

                System.out.println("Price updated");

                return;
            }
        }

        System.out.println("Product not found");
    }

    static void deactivateProduct() {

        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();

        for (Product p : products) {

            if (p.productId.equals(id)) {

                p.deactivate(currentUser);

                System.out.println("Product set to INACTIVE");

                return;
            }
        }

        System.out.println("Product not found");
    }

    static void lowStockAlert() {

        System.out.println("Low Stock Products");

        for (Product p : products)

            if (p.quantity < 5 && p.status.equals("ACTIVE"))
                System.out.println(p);
    }

    static void inventoryValue() {

        double total = 0;

        for (Product p : products)

            if (p.status.equals("ACTIVE"))
                total += p.price * p.quantity;

        System.out.println("Total Inventory Value = " + total);
    }
}