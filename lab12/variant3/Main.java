import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/*
 * Лабораторная работа №12, вариант 3 - ВАРИАНТ ДЛЯ ОНЛАЙН-КОМПИЛЯТОРА.
 * Оба класса в одном файле: класс Product объявлен первым и без public,
 * публичный класс один - Main (имя файла должно совпадать: Main.java).
 *
 * Достаточно вставить весь этот текст в онлайн-компилятор и нажать Run.
 *
 * Сообщения программы намеренно оставлены латиницей: при компиляции не в UTF-8
 * кириллица превращается в "???????". Пояснения - в README.md.
 */
class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Product{name='%s', price=%.2f}", name, price);
    }
}

public class Main {

    /** Файл для записи; при недоступном каталоге переключаемся на временный. */
    private static final String FILE_NAME = "products.dat";

    private static File resolveFile() {
        File file = new File(FILE_NAME);
        File dir = file.getAbsoluteFile().getParentFile();
        if (dir != null && dir.exists() && dir.canWrite()) {
            return file;
        }
        File fallback = new File(System.getProperty("java.io.tmpdir"),
                "products_" + System.currentTimeMillis() + ".dat");
        System.out.println("Current directory is not writable, using temporary file:");
        System.out.println("  " + fallback.getAbsolutePath());
        return fallback;
    }

    /** Сохранение списка товаров в файл (сериализация). */
    public static void saveProducts(List<Product> products, File file) throws IOException {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(products);
        }
    }

    /** Чтение списка товаров из файла (десериализация). */
    @SuppressWarnings("unchecked")
    public static List<Product> loadProducts(File file)
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(file))) {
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

        File file = resolveFile();
        try {
            saveProducts(products, file);
            System.out.printf(Locale.US, "%nObjects serialized to %s (%,d bytes)%n",
                    file.getName(), file.length());
        } catch (IOException e) {
            System.out.println("File write error: " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
            return;
        }

        System.out.println("\nReading objects back...");
        try {
            List<Product> restored = loadProducts(file);

            System.out.println("Objects restored from the file:");
            for (Product p : restored) {
                System.out.println("  " + p);
            }

            double total = 0;
            for (Product p : restored) {
                total += p.getPrice();
            }
            System.out.printf(Locale.US, "%nProducts: %d, total price: %.2f%n",
                    restored.size(), total);

            boolean same = restored.size() == products.size();
            if (same) {
                for (int i = 0; i < products.size(); i++) {
                    if (!restored.get(i).toString().equals(products.get(i).toString())) {
                        same = false;
                        break;
                    }
                }
            }
            System.out.println("Restored data equals the original? " + same);
        } catch (ClassNotFoundException e) {
            System.out.println("Deserialization failed: " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File read error: " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
        }

        try {
            loadProducts(new File("missing.dat"));
        } catch (IOException e) {
            System.out.println("\nError handling check: file missing.dat not found ("
                    + e.getClass().getSimpleName() + ")");
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        }

        if (!file.getName().equals(FILE_NAME)) {
            file.delete();
        }
    }
}
