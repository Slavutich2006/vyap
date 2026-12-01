import java.util.Locale;

/*
 * Лабораторная работа №11, вариант 3.
 * Абстрактный класс Shape с абстрактным методом area(),
 * классы Circle и Triangle наследуются от Shape и вычисляют площадь фигуры.
 *
 * Сообщения программы намеренно оставлены латиницей: при компиляции не в UTF-8
 * кириллица превращается в "???????". Пояснения - в README.md.
 *
 * Компиляция и запуск:
 *   javac Lab11Variant3.java
 *   java Lab11Variant3
 */

/** Абстрактная фигура: задаёт общий контракт для всех наследников. */
abstract class Shape {
    // protected - доступно наследникам, final - нельзя переприсвоить после конструктора.
    protected final String name;

    protected Shape(String name) {
        this.name = name;
    }

    /** Площадь фигуры - реализуется в каждом наследнике. */
    public abstract double area();

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        // Locale.US: число с точкой, независимо от локали системы.
        return String.format(Locale.US, "%s with area %.2f", name, area());
    }
}

/** Круг: площадь = pi * r^2. */
class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        super("Circle");   // вызов конструктора родителя - всегда первой строкой
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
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
        super("Triangle");
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Sides must be positive");
        }
        // Неравенство треугольника: сумма любых двух сторон больше третьей.
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("A triangle with such sides does not exist");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double p = (a + b + c) / 2.0; // полупериметр; 2.0, чтобы деление было вещественным
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}

public class Lab11Variant3 {
    public static void main(String[] args) {
        // В массиве типа Shape лежат объекты разных классов - основа полиморфизма.
        Shape[] shapes = {
                new Circle(2),
                new Triangle(3, 4, 5),
                new Circle(0.5),
                new Triangle(6, 6, 6)
        };

        // Один и тот же вызов area() даёт разный результат в зависимости от объекта.
        System.out.println("Areas of shapes (polymorphism via abstract class Shape):");
        for (Shape shape : shapes) {
            System.out.printf(Locale.US, "  %-10s area() = %.4f%n", shape.getName(), shape.area());
        }

        double total = 0;
        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            total += shape.area();
            if (shape.area() > largest.area()) {
                largest = shape;
            }
        }

        System.out.printf(Locale.US, "%nTotal area: %.4f%n", total);
        System.out.println("Largest shape: " + largest);

        // Демонстрация обработки ошибки: треугольник со сторонами 1, 2, 10 не существует.
        try {
            new Triangle(1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("\nValidation check: " + e.getMessage());
        }
    }
}
