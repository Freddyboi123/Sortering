package sorting.logic;

import sorting.Product;

/** Other versions of the dataset: sorted, reversed, and bigger generated ones (for the recaps). */
public class Datasets {

    /** n generated products with the prices 1..n in random order (the same order every time). */
    public static Product[] random(int n) {
        Product[] a = sorted(n);
        java.util.Random random = new java.util.Random(42);
        for (int i = n - 1; i > 0; i--) { // shuffle
            int j = random.nextInt(i + 1);
            Product tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        return a;
    }

    /** n generated products with the prices 1..n, already sorted. */
    public static Product[] sorted(int n) {
        Product[] a = new Product[n];
        for (int i = 0; i < n; i++) {
            a[i] = new Product("Item" + (i + 1), i + 1);
        }
        return a;
    }

    /** The same products, already sorted cheapest first (best case). */
    public static Product[] sorted() {
        Product[] a = Product.dataset();
        java.util.Arrays.sort(a); // uses compareTo
        return a;
    }

    /** The same products, sorted most expensive first (worst case). */
    public static Product[] reversed() {
        Product[] a = sorted();
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            Product tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        return a;
    }
}
