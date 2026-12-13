package sorting.logic;

import java.util.Scanner;
import sorting.Product;

/** Reading input, pausing between steps and printing lists of products. */
public class Console {
    private static final Scanner in = new Scanner(System.in);
    private static boolean skipPauses = false;

    static String readLine() {
        return in.nextLine();
    }

    /** Called before each new run, so it pauses again. */
    static void resetPauses() {
        skipPauses = false;
    }

    /** Prints one step and waits for the user to press Enter. */
    public static void step(String message) {
        System.out.println(message);
        if (skipPauses) {
            return;
        }
        String line = in.nextLine();
        if (line.trim().equalsIgnoreCase("a")) {
            skipPauses = true;
        }
    }

    /** "[Hoodie 299, Kasket 99, ...]" for a[from..to-1]. */
    public static String list(Product[] a, int from, int to) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = from; i < to; i++) {
            if (i > from) {
                sb.append(", ");
            }
            sb.append(a[i].name).append(' ').append(a[i].price);
        }
        return sb.append(']').toString();
    }

    public static String list(Product[] a) {
        return list(a, 0, a.length);
    }
}
