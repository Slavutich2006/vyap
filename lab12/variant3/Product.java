import java.io.Serializable;
import java.util.Locale;

/**
 * Lab 12, variant 3.
 * Class Product (name, price), suitable for serialization.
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
        // Locale.US keeps the decimal point, whatever the system locale is.
        return String.format(Locale.US, "Product{name='%s', price=%.2f}", name, price);
    }
}
