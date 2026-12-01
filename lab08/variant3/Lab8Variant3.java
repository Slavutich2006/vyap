import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/*
 * Лабораторная работа №8, вариант 3.
 * Создаётся массив из пяти чисел, находится их сумма и среднее значение.
 *
 * Запуск:
 *   javac -encoding UTF-8 Lab8Variant3.java
 *   java -Dfile.encoding=UTF-8 Lab8Variant3
 * или скриптом run.bat / run.sh.
 */
public class Lab8Variant3 {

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
        setupUtf8Console();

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
        // Locale.US — чтобы дробная часть печаталась через точку,
        // а не через запятую, как принято в русской локали.
        System.out.printf(Locale.US, "Среднее значение: %.2f%n", avg);

        // Для наглядности разницы между int и double — целочисленное среднее.
        System.out.println("Среднее без дробной части (int): " + total / numbers.length);
    }
}
