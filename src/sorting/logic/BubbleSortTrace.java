package sorting.logic;

import sorting.Product;

/**
 * Prints what BubbleSort does, step by step.
 * With verbose = false every method does nothing, so the recap runs without printing.
 */
public class BubbleSortTrace {
    private final boolean verbose;

    public BubbleSortTrace(boolean verbose) {
        this.verbose = verbose;
    }

    /** Called AFTER the swap: the product that moved right is now at j + 1. */
    public void swapped(Product[] list, int pass, int j) {
        if (verbose) {
            Console.step("Pass " + pass + ": " + list[j + 1] + " and " + list[j] + " swap places"
                    + "\n  " + Console.list(list));
        }
    }

    public void noSwap(Product[] list, int pass, int j) {
        if (verbose) {
            Console.step("Pass " + pass + ": " + list[j] + " <= " + list[j + 1] + ", no swap"
                    + "\n  " + Console.list(list));
        }
    }

    public void passDone(Product[] list, int pass) {
        if (verbose) {
            int n = list.length;
            System.out.println("  After pass " + pass + ": " + Console.list(list, 0, n - pass)
                    + " | " + Console.list(list, n - pass, n) + "   <- right of | is in its final place");
        }
    }

    public void earlyExit(int pass) {
        if (verbose) {
            System.out.println("  No swaps in pass " + pass + " -> the list is sorted, stop early");
        }
    }

    public void done(int comparisons, int swaps) {
        if (verbose) {
            System.out.println("Comparisons: " + comparisons + ", swaps: " + swaps);
        }
    }
}
