import java.io.Serializable;
import java.util.Locale;

/**
 * Лабораторная работа №12, вариант 3.
 * Класс Product (название, цена), пригодный для сериализации.
 *
 * Serializable - маркерный интерфейс: в нём нет методов, он лишь разрешает
 * записывать объект в поток байт. Без него будет NotSerializableException.
 */
public class Product implements Serializable {
    // Номер версии класса: сверяется при чтении файла, защищает от несовместимых изменений.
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
        // Locale.US: цена всегда с точкой, независимо от локали системы.
        return String.format(Locale.US, "Product{name='%s', price=%.2f}", name, price);
    }
}
