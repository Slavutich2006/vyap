/*
 * Лабораторная работа №8, вариант 3.
 * Создаётся массив из пяти чисел, находится их сумма и среднее значение.
 *
 * Запуск:
 *   javac Lab8Variant3.java
 *   java Lab8Variant3
 */
public class Lab8Variant3 {

    /** Сумма элементов массива. */
    public static int sum(int[] array) {
        int total = 0;
        for (int value : array) {
            total += value;
        }
        return total;
    }

    /** Среднее значение элементов массива. */
    public static double average(int[] array) {
        if (array.length == 0) {
            return 0;
        }
        return (double) sum(array) / array.length;
    }

    public static void main(String[] args) {
        int[] numbers = {4, 8, 15, 16, 23};

        System.out.print("Массив: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        int total = sum(numbers);
        double avg = average(numbers);

        System.out.println("Сумма элементов: " + total);
        System.out.printf("Среднее значение: %.2f%n", avg);

        // Для наглядности разницы между int и double — целочисленное среднее.
        System.out.println("Среднее без дробной части (int): " + total / numbers.length);
    }
}
