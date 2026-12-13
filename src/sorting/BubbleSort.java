package sorting;

/**
 * Bubble Sort with early exit.
 * Best case (already sorted): O(n). Worst case (reversed): O(n^2). Stable.
 */
public class BubbleSort {

    public static void sort(Product[] list) {
        int comparisons = 0;
        int swaps = 0;
        int n = list.length;

        for (int pass = 1; pass < n; pass++) {
            boolean swapped = false;

            // After each pass the largest remaining element has "bubbled" to the end,
            // so each pass can stop one position earlier.
            for (int j = 0; j < n - pass; j++) {
                comparisons++;
                if (list[j].compareTo(list[j + 1]) > 0) { // '> 0' (not '>= 0') -> equal prices never swap -> STABLE
                    String message = "Pass " + pass + ": " + list[j] + " and " + list[j + 1] + " swap places";
                    Main.swap(list, j, j + 1);
                    swaps++;
                    swapped = true;
                    Main.step(message + "\n  " + Main.list(list));
                } else {
                    Main.step("Pass " + pass + ": " + list[j] + " <= " + list[j + 1] + ", no swap"
                            + "\n  " + Main.list(list));
                }
            }

            System.out.println("  After pass " + pass + ": " + Main.list(list, 0, n - pass)
                    + " | " + Main.list(list, n - pass, n) + "   <- right of | is in its final place");

            if (!swapped) { // EARLY EXIT
                System.out.println("  No swaps in pass " + pass + " -> the list is sorted, stop early");
                break;
            }
        }
        System.out.println("Comparisons: " + comparisons + ", swaps: " + swaps);
    }
}
