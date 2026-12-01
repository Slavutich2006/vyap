import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/*
 * Lab 12, variant 3.
 * Serializes Product objects into a file and reads them back.
 *
 * Compile and run:
 *   javac Product.java Lab12Variant3.java
 *   java Lab12Variant3
 */
public class Lab12Variant3 {

    private static final String FILE_NAME = "products.dat";

    /** Saves the list of products into a file (serialization). */
    public static void saveProducts(List<Product> products, String fileName) throws IOException {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(products);
        }
    }

    /** Reads the list of products from a file (deserialization). */
    @SuppressWarnings("unchecked")
    public static List<Product> loadProducts(String fileName)
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(fileName))) {
            return (List<Product>) ois.readObject();
        }
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 2499.99));
        products.add(new Product("Mouse", 39.90));
        products.add(new Product("Monitor", 549.00));

        System.out.println("Original list of products:");
        for (Product p : products) {
            System.out.println("  " + p);
        }

        // --- Writing the objects into the file ---
        try {
            saveProducts(products, FILE_NAME);
            File file = new File(FILE_NAME);
            System.out.printf(Locale.US, "%nObjects serialized to %s (%,d bytes)%n",
                    FILE_NAME, file.length());
        } catch (IOException e) {
            System.out.println("File write error: " + e.getMessage());
            return;
        }

        // --- Reading the objects back ---
        try {
            List<Product> restored = loadProducts(FILE_NAME);
            System.out.println("\nObjects restored from the file:");
            for (Product p : restored) {
                System.out.println("  " + p);
            }

            double total = 0;
            for (Product p : restored) {
                total += p.getPrice();
            }
            System.out.printf(Locale.US, "%nProducts: %d, total price: %.2f%n",
                    restored.size(), total);
        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found during deserialization: " + e.getMessage());
        }

        // --- Exception handling for a file that does not exist ---
        try {
            loadProducts("missing.dat");
        } catch (IOException e) {
            System.out.println("\nError handling check: file missing.dat not found ("
                    + e.getClass().getSimpleName() + ")");
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        }
    }
}
