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
 * Лабораторная работа №12, вариант 3.
 * Сериализация объектов Product в файл и последующее чтение обратно.
 *
 * Оба класса находятся в ЭТОМ одном файле, поэтому программа компилируется
 * и в IDE, и в любом онлайн-компиляторе: достаточно открыть только этот файл.
 * Правило Java: публичным (public) может быть только один класс, и его имя
 * должно совпадать с именем файла, поэтому класс Product объявлен без public.
 *
 * Сообщения программы намеренно оставлены латиницей: при компиляции не в UTF-8
 * кириллица превращается в "???????". Пояснения - в README.md.
 *
 * Компиляция и запуск:
 *   javac Lab12Variant3.java
 *   java Lab12Variant3
 */

/**
 * Товар: название и цена.
 * Serializable - маркерный интерфейс: в нём нет методов, он лишь разрешает
 * записывать объект в поток байт. Без него будет NotSerializableException.
 */
class Product implements Serializable {
    // Номер версии класса: сверяется при чтении файла, защищает от несовместимых изменений.
    private static final long serialVersionUID = 1L;

    // final: поля задаются один раз в конструкторе и дальше не меняются
    // (так IDE-подсказка "Field name can be final" тоже не появляется).
    private final String name;
    private final double price;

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
        // Locale.US: цена всегда с точкой, независимо от локали системы.
        return String.format(Locale.US, "Product{name='%s', price=%.2f}", name, price);
    }
}

public class Lab12Variant3 {

    private static final String FILE_NAME = "products.dat";

    /**
     * Возвращает файл для записи. Если писать в текущий каталог нельзя
     * (бывает в песочницах онлайн-компиляторов), берём временный каталог системы.
     */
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

    /**
     * Сохраняет список товаров в файл (сериализация).
     * try-with-resources закрывает поток автоматически даже при исключении.
     * Методы закрытые (private): используются только внутри класса. Класс Product
     * не публичный, поэтому публичные методы не должны его показывать наружу -
     * именно об этом предупреждает IDE (Exporting non-public type).
     */
    private static void saveProducts(List<Product> products, File file) throws IOException {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(products);   // сериализуем весь список целиком
        }
    }

    /** Читает список товаров из файла (десериализация). */
    @SuppressWarnings("unchecked")
    private static List<Product> loadProducts(File file)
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

            // Сравнение восстановленных данных с исходными.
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

        // --- 3. Демонстрация обработки исключения (так и задумано) ---
        // Специально открываем несуществующий файл: программа не должна упасть,
        // исключение перехватывается, и печатается сообщение о корректной обработке.
        System.out.println("\n--- Step 3: exception handling demo (this is expected) ---");
        System.out.println("Trying to read a non-existent file on purpose...");
        try {
            loadProducts(new File("missing.dat"));
        } catch (IOException e) {
            // FileNotFoundException - частный случай IOException.
            System.out.println("Handled OK: " + e.getClass().getSimpleName()
                    + " - file missing.dat not found, program continues normally");
        } catch (ClassNotFoundException e) {
            System.out.println("Handled OK: ClassNotFoundException - " + e.getMessage());
        }

        System.out.println("\nDone. Program finished without errors.");

        // Удаляем временный файл, если создавали его в каталоге системы.
        if (!file.getName().equals(FILE_NAME)) {
            file.delete();
        }
    }
}
