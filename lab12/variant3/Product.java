import java.io.Serializable;
import java.util.Locale;

/**
 * Лабораторная работа №12, вариант 3.
 * Класс Product (название, цена), пригодный для сериализации.
 */
public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        // Locale.US — цена всегда с точкой, независимо от локали системы.
        return String.format(Locale.US, "Product{name='%s', price=%.2f}", name, price);
    }
}
