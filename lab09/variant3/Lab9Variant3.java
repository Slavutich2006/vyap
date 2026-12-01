import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Лабораторная работа №9, вариант 3.
 * Метод factorial(int n) вычисляет факториал числа через цикл while.
 * Работа метода проверяется на числе, введённом пользователем.
 *
 * Запуск:
 *   javac -encoding UTF-8 Lab9Variant3.java
 *   java -Dfile.encoding=UTF-8 Lab9Variant3
 * или скриптом run.bat / run.sh.
 */
public class Lab9Variant3 {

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

    /**
     * Факториал числа n, вычисленный циклом while.
     * Для n < 0 выбрасывается исключение, так как факториал не определён.
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал не определён для отрицательных чисел");
        }
        long result = 1;
        int i = 2;
        while (i <= n) {          // цикл while, как требуется в задании
            result *= i;
            i++;
        }
        return result;
    }

    public static void main(String[] args) {
        setupUtf8Console();

        // InputStreamReader с явной кодировкой: иначе при вводе русского текста
        // в Windows байты читаются как cp1251 и сообщения об ошибках выглядят «кракозябрами».
        Scanner scanner = new Scanner(
                new InputStreamReader(System.in, StandardCharsets.UTF_8));

        System.out.print("Введите целое неотрицательное число: ");
        try {
            int n = scanner.nextInt();

            if (n > 20) {
                System.out.println("Внимание: для n > 20 результат в long переполняется.");
            }

            System.out.println("Факториал " + n + "! = " + factorial(n));

            System.out.println("\nПроверка на диапазоне значений:");
            for (int i = 0; i <= Math.min(n, 10); i++) {
                System.out.println("  " + i + "! = " + factorial(i));
            }
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: нужно ввести целое число!");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
