import java.util.Locale;

/*
 * Lab 8, variant 3.
 * Creates an array of five numbers and finds their sum and average value.
 *
 * Compile and run:
 *   javac Lab8Variant3.java
 *   java Lab8Variant3
 */
public class Lab8Variant3 {

    /** Sum of all elements of the array. */
    public static int sum(int[] array) {
        int total = 0;
        for (int value : array) {
            total += value;
        }
        return total;
    }

    /** Average value of the array elements. */
    public static double average(int[] array) {
        if (array.length == 0) {
            return 0;
        }
        return (double) sum(array) / array.length;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 8, 15, 16, 23};

        System.out.print("Array: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        int total = sum(numbers);
        double avg = average(numbers);

        System.out.println("Sum of elements: " + total);
        // Locale.US keeps the decimal point, whatever the system locale is.
        System.out.printf(Locale.US, "Average value: %.2f%n", avg);

        // Shows the difference between int division and double division.
        System.out.println("Average without fraction (int): " + total / numbers.length);
    }
}
