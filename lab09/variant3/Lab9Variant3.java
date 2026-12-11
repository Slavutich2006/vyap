import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Лабораторная работа №9, вариант 3.
 * Метод factorial(int n) вычисляет факториал числа через цикл while.
 * Работа метода проверяется на числе, введённом пользователем.
 *
 * Сообщения программы намеренно оставлены латиницей: при компиляции не в UTF-8
 * кириллица превращается в "???????". Пояснения - в README.md.
 *
 * Компиляция и запуск:
 *   javac Lab9Variant3.java
 *   java Lab9Variant3
 */
public class Lab9Variant3 {

    /**
     * Факториал числа n, вычисленный в цикле while.
     * Для n < 0 факториал не определён, поэтому выбрасывается исключение.
     * Тип long выбран потому, что 13! уже не помещается в int.
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        long result = 1;
        int i = 2;                 // 1! = 1, поэтому начинаем с двойки
        while (i <= n) {           // цикл while, как требует задание
            result *= i;           // то же, что result = result * i
            i++;                   // без этого цикл был бы бесконечным
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        try {
            int n = scanner.nextInt();

            if (n > 20) {
                System.out.println("Warning: for n > 20 the result overflows long.");
            }

            System.out.println("Factorial " + n + "! = " + factorial(n));

            // Дополнительная проверка: печатаем значения 0!..n!, чтобы было видно,
            // что метод работает на всём диапазоне, а не только на одном числе.
            System.out.println("\nCheck on a range of values:");
            for (int i = 0; i <= Math.min(n, 10); i++) {
                System.out.println("  " + i + "! = " + factorial(i));
            }
        } catch (InputMismatchException e) {
            // Введён текст вместо числа - программа не падает.
            System.out.println("Error: an integer is required!");
        } catch (IllegalArgumentException e) {
            // Сработала проверка внутри factorial (отрицательное число).
            System.out.println("Error: " + e.getMessage());
        } finally {
            // Блок finally выполняется всегда: закрываем сканер.
            scanner.close();
        }
    }
}
