import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Lab 9, variant 3.
 * Method factorial(int n) computes the factorial of a number with a while loop.
 * The method is tested on a number entered by the user.
 *
 * Compile and run:
 *   javac Lab9Variant3.java
 *   java Lab9Variant3
 */
public class Lab9Variant3 {

    /**
     * Factorial of n computed with a while loop.
     * For n < 0 an exception is thrown, because factorial is not defined there.
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        long result = 1;
        int i = 2;
        while (i <= n) {          // while loop, as required by the task
            result *= i;
            i++;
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

            System.out.println("\nCheck on a range of values:");
            for (int i = 0; i <= Math.min(n, 10); i++) {
                System.out.println("  " + i + "! = " + factorial(i));
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: an integer is required!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
