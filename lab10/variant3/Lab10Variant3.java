import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Lab 10, variant 3.
 * ArrayList of cities: add several cities, print the whole list,
 * remove one element and print the list again.
 *
 * Compile and run:
 *   javac Lab10Variant3.java
 *   java Lab10Variant3
 */
public class Lab10Variant3 {

    private static void printCities(String title, List<String> cities) {
        System.out.println(title + " (total " + cities.size() + "):");
        for (int i = 0; i < cities.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + cities.get(i));
        }
    }

    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();

        // 1. Adding elements
        cities.add("Minsk");
        cities.add("Gomel");
        cities.add("Brest");
        cities.add("Grodno");
        cities.add("Vitebsk");
        printCities("List of cities", cities);

        // 2. Access by index and search
        System.out.println("\nFirst element: " + cities.get(0));
        System.out.println("Last element: " + cities.get(cities.size() - 1));
        System.out.println("Index of \"Brest\": " + cities.indexOf("Brest"));
        System.out.println("Does the list contain \"Mogilev\"? " + cities.contains("Mogilev"));

        // 3. Removing elements
        String removed = cities.remove(2);      // remove by index
        System.out.println("\nRemoved city: " + removed);
        cities.remove("Grodno");                // remove by value
        printCities("List after removal", cities);

        // 4. Sorting and inserting
        Collections.sort(cities);
        cities.add(0, "Polotsk");
        printCities("Sorted list with a new city", cities);

        // 5. Final statistics
        System.out.println("\nFinal size of the list: " + cities.size());
        System.out.println("Whole list: " + cities);
    }
}
