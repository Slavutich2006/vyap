import java.util.Locale;

/*
 * Лабораторная работа №8, вариант 3.
 * Программа создаёт массив из пяти чисел и находит их сумму и среднее значение.
 *
 * Сообщения программы (то, что печатается в консоль) намеренно оставлены латиницей:
 * при компиляции не в UTF-8 кириллица превращается в "???????". Пояснения - в README.md.
 *
 * Компиляция и запуск:
 *   javac Lab8Variant3.java
 *   java Lab8Variant3
 */
public class Lab8Variant3 {

    /** Сумма всех элементов массива. */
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
        // Приведение (double) обязательно: иначе int / int даст целочисленное деление.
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
        // Locale.US: дробная часть с точкой (13.20), а не с запятой, как в русской локали.
        System.out.printf(Locale.US, "Average value: %.2f%n", avg);

        // Наглядная разница между целочисленным и вещественным делением.
        System.out.println("Average without fraction (int): " + total / numbers.length);
    }
}
