import java.util.Locale;

/*
 * Lab 11, variant 3.
 * Abstract class Shape with abstract method area(),
 * classes Circle and Triangle extend Shape and compute the area.
 *
 * Compile and run:
 *   javac Lab11Variant3.java
 *   java Lab11Variant3
 */

/** Abstract shape: defines the common contract for all subclasses. */
abstract class Shape {
    protected final String name;

    protected Shape(String name) {
        this.name = name;
    }

    /** Area of the shape - implemented by every subclass. */
    public abstract double area();

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s with area %.2f", name, area());
    }
}

/** Circle: area = pi * r^2. */
class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        super("Circle");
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

/** Triangle: area by Heron's formula. */
class Triangle extends Shape {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        super("Triangle");
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Sides must be positive");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("A triangle with such sides does not exist");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        double p = (a + b + c) / 2.0; // semiperimeter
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

        // Demonstration of error handling: an invalid triangle.
        try {
            new Triangle(1, 2, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("\nValidation check: " + e.getMessage());
        }
    }
}
