package sorting;

import sorting.logic.QuickSortTrace;

/**
 * Quick Sort with Lomuto partitioning. Not stable.
 *
 * Two ways to choose the pivot:
 *  - LAST:            the last element of the part. Average O(n log n), but O(n^2) on sorted or
 *                     reversed input, because the pivot is then always the largest (or smallest)
 *                     element, so one side of every partition is empty.
 *  - MEDIAN_OF_THREE: the median of the first, middle and last element. On sorted input this is
 *                     exactly the middle element, so every partition splits the part in two halves.
 *
 * The trace.xxx(...) lines only print what happens (see logic/QuickSortTrace).
 * They do not change the algorithm.
 */
public class QuickSort {

    public enum Pivot {
        LAST("last element"),
        MEDIAN_OF_THREE("median of three");

        public final String description;

        Pivot(String description) {
            this.description = description;
        }
    }

    /** The counts from one run, so the recap can compare runs. */
    public record Result(int comparisons, int swaps, int maxDepth) {}

    private static int comparisons;
    private static int swaps;
    private static int maxDepth;     // the most quickSort calls on the call stack at the same time
    private static Pivot pivotChoice;
    private static QuickSortTrace trace;

    /** verbose = true: prints every step and waits for Enter. false: just sorts and counts. */
    public static Result sort(Product[] a, boolean verbose, Pivot pivot) {
        pivotChoice = pivot;
        comparisons = 0;
        swaps = 0;
        maxDepth = 0;
        trace = new QuickSortTrace(verbose);

        quickSort(a, 0, a.length - 1, 1);

        trace.done(comparisons, swaps, maxDepth);
        return new Result(comparisons, swaps, maxDepth);
    }

    private static void quickSort(Product[] a, int lo, int hi, int depth) {
        maxDepth = Math.max(maxDepth, depth);
        if (lo >= hi) {
            trace.tooSmall(a, lo, hi, depth);
            return;
        }

        // =====================================================================
        // 1. PARTITION: the pivot ends in its final place at index p.
        //    Everything left of p is smaller, everything right of p is not.
        // =====================================================================
        
        int p = partition(a, lo, hi, depth);

        // =====================================================================
        // 2. TWO RECURSIVE CALLS: sort the part left of the pivot,
        //    then the part right of the pivot. The pivot itself is done.
        // =====================================================================
        trace.recursiveCall(1, a, lo, p - 1, depth);
        quickSort(a, lo, p - 1, depth + 1);

        trace.recursiveCall(2, a, p + 1, hi, depth);
        quickSort(a, p + 1, hi, depth + 1);
    }

    private static int partition(Product[] a, int lo, int hi, int depth) {
        trace.partition(a, lo, hi, depth);

        if (pivotChoice == Pivot.MEDIAN_OF_THREE) {
            moveMedianOfThreeToEnd(a, lo, hi);
        }
        Product pivot = a[hi];
        trace.pivot(a, lo, hi);

        int i = lo - 1; // a[lo..i] are smaller than the pivot

        for (int j = lo; j < hi; j++) {
            comparisons++;
            if (a[j].compareTo(pivot) < 0) {
                i++;
                if (i != j) {
                    swap(a, i, j); // this long jump is what makes Quick Sort NOT stable
                    swaps++;
                    trace.smallerSwapped(a, lo, hi, i, j);
                } else {
                    trace.smallerInPlace(a, i);
                }
            } else {
                trace.notSmaller(a, i, j);
            }
        }

        int p = i + 1;
        if (p != hi) {
            swap(a, p, hi); // pivot goes to its final place
            swaps++;
        }
        trace.pivotPlaced(a, lo, hi, p);
        return p;
    }

    /** Puts the median of a[lo], a[mid] and a[hi] at a[hi], so the normal partition uses it as pivot. */
    private static void moveMedianOfThreeToEnd(Product[] a, int lo, int hi) {
        int mid = (lo + hi) / 2;
        int m;
        // which of the three is in the middle? (these comparisons are counted too)
        if (lessOrEqual(a[lo], a[mid])) {
            if (lessOrEqual(a[mid], a[hi])) {
                m = mid;
            } else {
                m = lessOrEqual(a[lo], a[hi]) ? hi : lo;
            }
        } else {
            if (lessOrEqual(a[lo], a[hi])) {
                m = lo;
            } else {
                m = lessOrEqual(a[mid], a[hi]) ? hi : mid;
            }
        }
        trace.medianOfThree(a, lo, mid, hi, m);
        if (m != hi) {
            swap(a, m, hi);
            swaps++;
        }
    }

    private static boolean lessOrEqual(Product x, Product y) {
        comparisons++;
        return x.compareTo(y) <= 0;
    }

    private static void swap(Product[] a, int i, int j) {
        Product tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
}
