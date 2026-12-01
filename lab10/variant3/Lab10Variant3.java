import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Лабораторная работа №10, вариант 3.
 * ArrayList для хранения списка городов: добавляем несколько городов,
 * выводим весь список, удаляем один элемент и снова выводим список.
 *
 * Запуск:
 *   javac -encoding UTF-8 Lab10Variant3.java
 *   java -Dfile.encoding=UTF-8 Lab10Variant3
 * или скриптом run.bat / run.sh.
 */
public class Lab10Variant3 {

    /** Принудительный UTF-8 на выводе (см. пояснение в лабораторной №7). */
    static void setupUtf8Console() {
        try {
            System.setOut(new PrintStream(
                    new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(
                    new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));
        } catch (Exception e) {
            System.err.println("Не удалось включить UTF-8: " + e.getMessage());
        }
    }

    private static void printCities(String title, List<String> cities) {
        System.out.println(title + " (всего " + cities.size() + "):");
        for (int i = 0; i < cities.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + cities.get(i));
        }
    }

    public static void main(String[] args) {
        setupUtf8Console();

        ArrayList<String> cities = new ArrayList<>();

        // 1. Добавление элементов
        cities.add("Минск");
        cities.add("Гомель");
        cities.add("Брест");
        cities.add("Гродно");
        cities.add("Витебск");
        printCities("Список городов", cities);

        // 2. Доступ по индексу и поиск
        System.out.println("\nПервый элемент: " + cities.get(0));
        System.out.println("Последний элемент: " + cities.get(cities.size() - 1));
        System.out.println("Индекс города \"Брест\": " + cities.indexOf("Брест"));
        System.out.println("Есть ли город \"Могилёв\"? " + cities.contains("Могилёв"));

        // 3. Удаление элемента
        String removed = cities.remove(2); // удаление по индексу
        System.out.println("\nУдалён город: " + removed);
        cities.remove("Гродно");           // удаление по значению
        printCities("Список после удаления", cities);

        // 4. Сортировка и вставка
        Collections.sort(cities);
        cities.add(0, "Полоцк");
        printCities("Отсортированный список с новым городом", cities);

        // 5. Итоговая статистика
        System.out.println("\nИтоговый размер списка: " + cities.size());
        System.out.println("Список целиком: " + cities);
    }
}
