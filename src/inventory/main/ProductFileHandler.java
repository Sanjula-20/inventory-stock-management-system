package inventory.main;

import java.io.*;
import java.util.*;
import inventory.model.Product;

public class ProductFileHandler {

    static final String FILE_NAME = "products.txt";

    public static void saveProducts(ArrayList<Product> products) {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Product p : products) {

                writer.println(
                        p.productId + "," +
                        p.name + "," +
                        p.category + "," +
                        p.price + "," +
                        p.quantity + "," +
                        p.status
                );
            }

            writer.close();

        } catch (Exception e) {

            System.out.println("Error saving products");
        }
    }

    public static ArrayList<Product> loadProducts() {

        ArrayList<Product> products = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists())
                return products;

            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {

                String[] data = sc.nextLine().split(",");

                Product p = new Product(
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Integer.parseInt(data[4]),
                        "system"
                );

                p.productId = data[0];
                p.status = data[5];

                products.add(p);
            }

            sc.close();

        } catch (Exception e) {

            System.out.println("Error loading products");
        }

        return products;
    }
}