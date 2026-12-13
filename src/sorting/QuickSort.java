package sorting;

/**
 * Quick Sort with the last element as pivot (Lomuto partitioning).
 * Average O(n log n). Worst case O(n^2), e.g. on already sorted input,
 * because the pivot is then always the largest element. Not stable.
 */
public class QuickSort {
    private static int comparisons;
    private static int swaps;

    public static void sort(Product[] a) {
        comparisons = 0;
        swaps = 0;
        quickSort(a, 0, a.length - 1);
        System.out.println("Comparisons: " + comparisons + ", swaps: " + swaps);
    }

    private static void quickSort(Product[] a, int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        // PARTITION
        int p = partition(a, lo, hi);

        // TWO RECURSIVE CALLS
        quickSort(a, lo, p - 1);
        quickSort(a, p + 1, hi);
    }

    private static int partition(Product[] a, int lo, int hi) {
        Product pivot = a[hi];
        Main.step("Part " + Main.list(a, lo, hi + 1) + ": pivot is " + pivot);

        int i = lo - 1; // a[lo..i] are smaller than the pivot
        for (int j = lo; j < hi; j++) {
            comparisons++;
            if (a[j].compareTo(pivot) < 0) {
                i++;
                Main.step("  " + a[j] + " is smaller than the pivot and moves to the left");
                if (i != j) {
                    Main.swap(a, i, j);
                    swaps++;
                }
            } else {
                Main.step("  " + a[j] + " is not smaller than the pivot and stays on the right");
            }
        }
        Main.swap(a, i + 1, hi); // pivot goes to its final place
        swaps++;

        System.out.println("  Pivot " + pivot + " is now in its final place: "
                + Main.list(a, lo, i + 1) + "  " + pivot.name + "  " + Main.list(a, i + 2, hi + 1));
        return i + 1;
    }
}
