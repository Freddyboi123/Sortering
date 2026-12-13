package sorting.logic;

import sorting.Product;

/**
 * Prints what QuickSort does, step by step. The output is indented by recursion depth.
 * With verbose = false every method does nothing, so the recaps run without printing.
 */
public class QuickSortTrace {
    private final boolean verbose;
    private String indent = "";   // indentation of the partition that is running now

    public QuickSortTrace(boolean verbose) {
        this.verbose = verbose;
    }

    private static String indent(int depth) {
        return "    ".repeat(depth - 1);
    }

    /** A part with 0 or 1 elements: nothing to do. */
    public void tooSmall(Product[] a, int lo, int hi, int depth) {
        if (verbose && lo == hi) {
            Console.step(indent(depth) + "[depth " + depth + "] Part " + Console.list(a, lo, hi + 1)
                    + " has one element: it is already in its final place");
        }
    }

    public void partition(Product[] a, int lo, int hi, int depth) {
        indent = indent(depth);
        if (verbose) {
            Console.step(indent + "[depth " + depth + "] PARTITION part [" + lo + ".." + hi + "] = "
                    + Console.list(a, lo, hi + 1));
        }
    }

    /** Called BEFORE the median is swapped to the end. */
    public void medianOfThree(Product[] a, int lo, int mid, int hi, int m) {
        if (verbose) {
            Console.step(indent + "  Median of three: first " + a[lo] + ", middle " + a[mid] + ", last " + a[hi]
                    + " -> median is " + a[m] + (m == hi ? " (already last)" : ", swap it to the end"));
        }
    }

    public void pivot(Product[] a, int lo, int hi) {
        if (verbose) {
            Console.step(indent + "  Pivot P = a[" + hi + "] = " + a[hi] + "   (i starts at " + (lo - 1) + ", before the part)");
        }
    }

    /** Called AFTER the swap: a[i] is the smaller product that came from j, a[j] is the one it swapped with. */
    public void smallerSwapped(Product[] a, int lo, int hi, int i, int j) {
        if (verbose) {
            Console.step(indent + "  CHECK j=" + j + ": " + a[i] + " < pivot? YES -> i moves to " + i
                    + ", swap a[" + i + "] " + a[j].name + " and a[" + j + "] " + a[i].name
                    + "\n" + indent + "    " + Console.list(a, lo, hi + 1));
        }
    }

    public void smallerInPlace(Product[] a, int i) {
        if (verbose) {
            Console.step(indent + "  CHECK j=" + i + ": " + a[i] + " < pivot? YES -> i moves to " + i
                    + ", i == j so it is already in place (no swap)");
        }
    }

    public void notSmaller(Product[] a, int i, int j) {
        if (verbose) {
            Console.step(indent + "  CHECK j=" + j + ": " + a[j] + " < pivot? NO  -> stays on the right, i stays at " + i);
        }
    }

    /** Called AFTER the pivot is moved to its final place p. */
    public void pivotPlaced(Product[] a, int lo, int hi, int p) {
        if (verbose) {
            String verdict = (p == lo || p == hi) && hi - lo > 1 ? "   <- BAD pivot: one side is empty!" : "";
            Console.step(indent + "  Pivot " + a[p].name + " goes to index " + p + " (its final place): "
                    + Console.list(a, lo, p) + "  " + a[p].name + "  " + Console.list(a, p + 1, hi + 1) + verdict);
        }
    }

    /** number 1 = the call on the LEFT of the pivot, 2 = the call on the RIGHT. */
    public void recursiveCall(int number, Product[] a, int lo, int hi, int depth) {
        if (verbose) {
            String side = number == 1 ? "LEFT of pivot):  " : "RIGHT of pivot): ";
            String part = lo > hi ? "[] empty, nothing to do" : "[" + lo + ".." + hi + "] = " + Console.list(a, lo, hi + 1);
            Console.step(indent(depth) + "-> recursive call " + number + " (" + side + part);
        }
    }

    public void done(int comparisons, int swaps, int maxDepth) {
        if (verbose) {
            System.out.println("Comparisons: " + comparisons + ", swaps: " + swaps
                    + ", deepest recursion: " + maxDepth + " calls");
        }
    }
}
