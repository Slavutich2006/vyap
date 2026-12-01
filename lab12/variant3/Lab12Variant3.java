import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/*
 * Лабораторная работа №12, вариант 3.
 * Сериализация объектов Product в файл и последующее чтение обратно.
 *
 * Запуск:
 *   javac Product.java Lab12Variant3.java
 *   java Lab12Variant3
 */
public class Lab12Variant3 {

    private static final String FILE_NAME = "products.dat";

    /** Сохраняет список товаров в файл (сериализация). */
    public static void saveProducts(List<Product> products, String fileName) throws IOException {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(products);
        }
    }

    /** Читает список товаров из файла (десериализация). */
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
        products.add(new Product("Ноутбук", 2499.99));
        products.add(new Product("Мышь", 39.90));
        products.add(new Product("Монитор", 549.00));

        System.out.println("Исходный список товаров:");
        for (Product p : products) {
            System.out.println("  " + p);
        }

        // --- Запись объектов в файл ---
        try {
            saveProducts(products, FILE_NAME);
            File file = new File(FILE_NAME);
            System.out.printf("%nОбъекты сериализованы в файл %s (%,d байт)%n",
                    FILE_NAME, file.length());
        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
            return;
        }

        // --- Чтение объектов обратно ---
        try {
            List<Product> restored = loadProducts(FILE_NAME);
            System.out.println("\nОбъекты восстановлены из файла:");
            for (Product p : restored) {
                System.out.println("  " + p);
            }

            double total = 0;
            for (Product p : restored) {
                total += p.getPrice();
            }
            System.out.printf("%nВсего товаров: %d, суммарная стоимость: %.2f%n",
                    restored.size(), total);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Класс не найден при десериализации: " + e.getMessage());
        }

        // --- Демонстрация обработки исключения при чтении несуществующего файла ---
        try {
            loadProducts("missing.dat");
        } catch (IOException e) {
            System.out.println("\nПроверка обработки ошибки: файл missing.dat не найден ("
                    + e.getClass().getSimpleName() + ")");
        } catch (ClassNotFoundException e) {
            System.out.println("Класс не найден: " + e.getMessage());
        }
    }
}
