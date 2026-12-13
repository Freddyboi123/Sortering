package sorting;

import sorting.logic.BubbleSortTrace;

/**
 * Bubble Sort with early exit.
 * Best case (already sorted): O(n). Worst case (reversed): O(n^2). Stable.
 *
 * The trace.xxx(...) lines only print what happens (see logic/BubbleSortTrace).
 * They do not change the algorithm.
 */
public class BubbleSort {

    /** The counts from one run, so the recap can compare runs. */
    public record Result(int comparisons, int swaps) {}

    /** verbose = true: prints every comparison and waits for Enter. false: just sorts and counts. */
    public static Result sort(Product[] list, boolean verbose) {
        BubbleSortTrace trace = new BubbleSortTrace(verbose);
        int comparisons = 0;
        int swaps = 0;
        int n = list.length;

        for (int pass = 1; pass < n; pass++) {
            boolean swapped = false;

            for (int j = 0; j < n - pass; j++) {
                comparisons++;
                if (list[j].compareTo(list[j + 1]) > 0) { // '>' and not '>=': equal products never swap, so it is stable
                    swap(list, j, j + 1);
                    swaps++;
                    swapped = true;
                    trace.swapped(list, pass, j);
                } else {
                    trace.noSwap(list, pass, j);
                }
            }
            trace.passDone(list, pass);

            if (!swapped) { // EARLY EXIT
                trace.earlyExit(pass);
                break;
            }
        }
        trace.done(comparisons, swaps);
        return new Result(comparisons, swaps);
    }

    private static void swap(Product[] a, int i, int j) {
        Product tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
