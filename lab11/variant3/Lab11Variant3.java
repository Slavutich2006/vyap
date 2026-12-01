/*
 * Лабораторная работа №11, вариант 3.
 * Абстрактный класс Shape с абстрактным методом area(),
 * классы Circle и Triangle наследуются от Shape и вычисляют площадь фигуры.
 *
 * Запуск:
 *   javac Lab11Variant3.java
 *   java Lab11Variant3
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
        return String.format("%s с площадью %.2f", name, area());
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
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(2),
                new Triangle(3, 4, 5),
                new Circle(0.5),
                new Triangle(6, 6, 6)
        };

        System.out.println("Площади фигур (полиморфизм через абстрактный класс Shape):");
        for (Shape shape : shapes) {
            System.out.printf("  %-24s area() = %.4f%n", shape.getName(), shape.area());
        }

        double total = 0;
        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            total += shape.area();
            if (shape.area() > largest.area()) {
                largest = shape;
            }
        }

        System.out.printf("%nСуммарная площадь: %.4f%n", total);
        System.out.println("Наибольшая фигура: " + largest);

        // Демонстрация обработки ошибки: некорректный треугольник.
        try {
            new Triangle(1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("\nПроверка валидации: " + e.getMessage());
        }
    }
}
