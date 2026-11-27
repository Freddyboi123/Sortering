package sorting;

import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static boolean skipPauses = false;

    public static void main(String[] args) {
        while (true) {
            System.out.println();
            System.out.println("What sorting would you like to demonstrate?");
            System.out.println("  1) Bubble Sort");
            System.out.println("  2) Merge Sort");
            System.out.println("  3) Quick Sort");
            System.out.println("  4) Heap Sort");
            System.out.println("  0) Exit");
            System.out.print("> ");
            String choice = in.nextLine().trim();
            if (choice.equals("0")) {
                return;
            }

            Product[] products = Product.dataset();
            System.out.println();
            System.out.println("Start: " + list(products));
            System.out.println("(Enter = next step, a + Enter = run to the end)");
            System.out.println();
            skipPauses = false;

            switch (choice) {
                case "1" -> BubbleSort.sort(products);
                case "2" -> MergeSort.sort(products);
                case "3" -> QuickSort.sort(products);
                case "4" -> HeapSort.sort(products);
                default -> {
                    System.out.println("Please choose 1-4.");
                    continue;
                }
            }

            System.out.println();
            System.out.println("Final result:");
            for (int i = 0; i < products.length; i++) {
                System.out.println("  " + (i + 1) + ". " + products[i]);
            }
        }
    }

    /** Prints one step and waits for the user to press Enter. */
    static void step(String message) {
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
    static String list(Product[] a, int from, int to) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = from; i < to; i++) {
            if (i > from) {
                sb.append(", ");
            }
            sb.append(a[i].name).append(' ').append(a[i].price);
        }
        return sb.append(']').toString();
    }

    static String list(Product[] a) {
        return list(a, 0, a.length);
    }

    static void swap(Product[] a, int i, int j) {
        Product tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
