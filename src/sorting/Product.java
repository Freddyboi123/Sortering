package sorting;

/** A product in a webshop. We sort by price. */
public class Product implements Comparable<Product> {
    public final String name;
    public final int price;

    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    /** Negative if this is cheaper, 0 if same price, positive if more expensive. */
    @Override
    public int compareTo(Product other) {
        return Integer.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return name + " (" + price + " kr.)";
    }

    /**
     * The dataset used by all four sorting methods.
     * Three pairs have the same price, so we can see whether a sort is stable:
     * Kasket/Handsker (99), T-shirt/Skjorte (149), Hue/Tørklæde (199).
     */
    public static Product[] dataset() {
        return new Product[] {
            new Product("Hoodie", 299),
            new Product("Kasket", 99),
            new Product("T-shirt", 149),
            new Product("Jakke", 499),
            new Product("Sokker", 49),
            new Product("Sneakers", 699),
            new Product("Skjorte", 149),
            new Product("Hue", 199),
            new Product("Jeans", 399),
            new Product("Handsker", 99),
            new Product("Shorts", 249),
            new Product("Tørklæde", 199),
        };
    }
}
