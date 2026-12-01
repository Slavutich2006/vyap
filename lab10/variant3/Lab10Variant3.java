import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Лабораторная работа №10, вариант 3.
 * ArrayList для хранения списка городов: добавляем несколько городов,
 * выводим весь список, удаляем элементы и снова выводим список.
 *
 * Сообщения программы намеренно оставлены латиницей: при компиляции не в UTF-8
 * кириллица превращается в "???????". Пояснения - в README.md.
 *
 * Компиляция и запуск:
 *   javac Lab10Variant3.java
 *   java Lab10Variant3
 */
public class Lab10Variant3 {

    /** Печатает список городов с нумерацией с единицы. */
    private static void printCities(String title, List<String> cities) {
        // У коллекций длина - это метод size(), а не поле length, как у массива.
        System.out.println(title + " (total " + cities.size() + "):");
        for (int i = 0; i < cities.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + cities.get(i));
        }
    }

    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();

        // 1. Добавление элементов
        cities.add("Minsk");
        cities.add("Gomel");
        cities.add("Brest");
        cities.add("Grodno");
        cities.add("Vitebsk");
        printCities("List of cities", cities);

        // 2. Доступ по индексу и поиск
        System.out.println("\nFirst element: " + cities.get(0));
        System.out.println("Last element: " + cities.get(cities.size() - 1));
        System.out.println("Index of \"Brest\": " + cities.indexOf("Brest"));
        System.out.println("Does the list contain \"Mogilev\"? " + cities.contains("Mogilev"));

        // 3. Удаление: remove(int) - по индексу, remove(Object) - по значению
        String removed = cities.remove(2);      // удаляет третий элемент и возвращает его
        System.out.println("\nRemoved city: " + removed);
        cities.remove("Grodno");                // удаляет первый элемент, равный "Grodno"
        printCities("List after removal", cities);

        // 4. Сортировка и вставка в начало
        Collections.sort(cities);
        cities.add(0, "Polotsk");
        printCities("Sorted list with a new city", cities);

        // 5. Итоговая статистика
        System.out.println("\nFinal size of the list: " + cities.size());
        System.out.println("Whole list: " + cities);
    }
}
