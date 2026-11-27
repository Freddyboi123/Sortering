package sorting;

/**
 * Bubble Sort with early exit.
 * Best case (already sorted): O(n). Worst case (reversed): O(n^2). Stable.
 */
public class BubbleSort {

    public static void sort(Product[] a) {
        int comparisons = 0;
        int swaps = 0;
        int n = a.length;

        for (int pass = 1; pass < n; pass++) {
            boolean swapped = false;

            // After each pass the largest remaining element has "bubbled" to the end,
            // so each pass can stop one position earlier.
            for (int j = 0; j < n - pass; j++) {
                comparisons++;
                if (a[j].price > a[j + 1].price) { // '>' (not '>=') -> equal prices never swap -> STABLE
                    Main.step("Pass " + pass + ": " + a[j] + " and " + a[j + 1] + " swap places");
                    Main.swap(a, j, j + 1);
                    swaps++;
                    swapped = true;
                } else {
                    Main.step("Pass " + pass + ": " + a[j] + " <= " + a[j + 1] + ", no swap");
                }
            }

            System.out.println("  After pass " + pass + ": " + Main.list(a, 0, n - pass)
                    + " | " + Main.list(a, n - pass, n) + "   <- right of | is in its final place");

            if (!swapped) { // EARLY EXIT
                System.out.println("  No swaps in pass " + pass + " -> the list is sorted, stop early");
                break;
            }
        }
        System.out.println("Comparisons: " + comparisons + ", swaps: " + swaps);
    }
}
