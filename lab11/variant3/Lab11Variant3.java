import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/*
 * Лабораторная работа №11, вариант 3.
 * Абстрактный класс Shape с абстрактным методом area(),
 * классы Circle и Triangle наследуются от Shape и вычисляют площадь фигуры.
 *
 * Запуск:
 *   javac -encoding UTF-8 Lab11Variant3.java
 *   java -Dfile.encoding=UTF-8 Lab11Variant3
 * или скриптом run.bat / run.sh.
 */

/** Абстрактный класс фигуры: задаёт общий контракт для наследников. */
abstract class Shape {
    protected final String name;

    protected Shape(String name) {
        this.name = name;
    }

    /** Площадь фигуры — реализуется в каждом наследнике. */
    public abstract double area();

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s с площадью %.2f", name, area());
    }
}

/** Круг: площадь = π·r². */
class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        super("Круг");
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным");
        }
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

/** Треугольник: площадь по формуле Герона. */
class Triangle extends Shape {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        super("Треугольник");
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Стороны должны быть положительными");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Треугольник с такими сторонами не существует");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double p = (a + b + c) / 2.0; // полупериметр
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}

public class Lab11Variant3 {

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

    public static void main(String[] args) {
        setupUtf8Console();

        Shape[] shapes = {
                new Circle(2),
                new Triangle(3, 4, 5),
                new Circle(0.5),
                new Triangle(6, 6, 6)
        };

        System.out.println("Площади фигур (полиморфизм через абстрактный класс Shape):");
        for (Shape shape : shapes) {
            System.out.printf(Locale.US, "  %-24s area() = %.4f%n", shape.getName(), shape.area());
        }

        double total = 0;
        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            total += shape.area();
            if (shape.area() > largest.area()) {
                largest = shape;
            }
        }

        System.out.printf(Locale.US, "%nСуммарная площадь: %.4f%n", total);
        System.out.println("Наибольшая фигура: " + largest);

        // Демонстрация обработки ошибки: некорректный треугольник.
        try {
            new Triangle(1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("\nПроверка валидации: " + e.getMessage());
        }
    }
}
