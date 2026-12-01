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
 * Лабораторная работа №12, вариант 3.
 * Сериализация объектов Product в файл и последующее чтение обратно.
 *
 * Сообщения программы намеренно оставлены латиницей: при компиляции не в UTF-8
 * кириллица превращается в "???????". Пояснения - в README.md.
 *
 * Важно: и Lab12Variant3.java, и Product.java должны находиться в одной папке,
 * иначе ClassNotFoundException и программа не дойдёт до конца.
 *
 * Компиляция и запуск:
 *   javac Product.java Lab12Variant3.java
 *   java Lab12Variant3
 */
public class Lab12Variant3 {

    /**
     * Основной файл. Если записать в текущий каталог нельзя (read-only файловая
     * система онлайн-компилятора), программа автоматически переключится на
     * резервный путь из временного каталога системы.
     */
    private static String fileName = "products.dat";

    /** Возвращает файл для записи: сначала пробуем текущий каталог, потом temp. */
    private static File resolveFile() {
        File file = new File(fileName);
        // Проверяем, можно ли вообще писать в текущий каталог.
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

    /**
     * Сохраняет список товаров в файл (сериализация).
     * try-with-resources закрывает поток автоматически даже при исключении.
     */
    public static void saveProducts(List<Product> products, File file) throws IOException {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(products);   // сериализуем весь список целиком
        }
    }

    /** Читает список товаров из файла (десериализация). */
    @SuppressWarnings("unchecked")
    public static List<Product> loadProducts(File file)
            throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(file))) {
            // readObject() возвращает Object, поэтому нужно приведение типа.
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

        // --- 1. Запись объектов в файл ---
        File file = resolveFile();
        try {
            saveProducts(products, file);
            System.out.printf(Locale.US, "%nObjects serialized to %s (%,d bytes)%n",
                    file.getName(), file.length());
        } catch (IOException e) {
            System.out.println("File write error: " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
            return;   // без записанного файла читать нечего
        }

        // --- 2. Чтение объектов обратно ---
        System.out.println("\nReading objects back...");
        try {
            List<Product> restored = loadProducts(file);

            System.out.println("Objects restored from the file:");
            for (Product p : restored) {
                System.out.println("  " + p);
            }

            // Если суммы совпали с исходными, значит восстановлены настоящие объекты с полями.
            double total = 0;
            for (Product p : restored) {
                total += p.getPrice();
            }
            System.out.printf(Locale.US, "%nProducts: %d, total price: %.2f%n",
                    restored.size(), total);

            // Сравнение по содержимому: должны совпасть названия и цены.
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
            // В файле объект класса, которого нет в программе.
            System.out.println("Deserialization failed: " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
            System.out.println("Make sure Product.java is compiled together with Lab12Variant3.java.");
        } catch (IOException e) {
            System.out.println("File read error: " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
        }

        // --- 3. Демонстрация обработки исключения: файла не существует ---
        try {
            loadProducts(new File("missing.dat"));
        } catch (IOException e) {
            // FileNotFoundException - частный случай IOException.
            System.out.println("\nError handling check: file missing.dat not found ("
                    + e.getClass().getSimpleName() + ")");
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        }

        // Удаляем временный файл, если создавали его в каталоге системы.
        if (!file.getName().equals(fileName)) {
            file.delete();
        }
    }
}
