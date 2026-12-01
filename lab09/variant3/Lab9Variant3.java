import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Лабораторная работа №9, вариант 3.
 * Метод factorial(int n) вычисляет факториал числа через цикл while.
 * Работа метода проверяется на числе, введённом пользователем.
 *
 * Запуск:
 *   javac Lab9Variant3.java
 *   java Lab9Variant3
 */
public class Lab9Variant3 {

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
        Scanner scanner = new Scanner(System.in);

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
