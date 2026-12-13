package sorting.logic;

import sorting.HeapSort;
import sorting.Product;

/**
 * Prints what HeapSort does, step by step. After each phase-2 round it prints both the array
 * (heap part | sorted part) and the heap as a tree, level by level. The [i] in front of each
 * product is its index in the array, so you can see that the tree and the array are the same data.
 *
 * With verbose = false every method does nothing, so the recap runs without printing.
 */
public class HeapSortTrace {
    private final boolean verbose;

    public HeapSortTrace(boolean verbose) {
        this.verbose = verbose;
    }

    public void buildHeap(Product[] a) {
        if (verbose) {
            System.out.println("PHASE 1: build the max-heap (every parent >= its children)");
            System.out.println("  The unsorted array, drawn as a tree:");
            printArrayAndTree(a, a.length);
            Console.step("  Leaves have no children, so start at the last parent, index "
                    + HeapSort.parent(a.length - 1) + " = parent(" + (a.length - 1) + "), and go back to the root.");
        }
    }

    public void siftDownFrom(Product[] a, int i, int size) {
        if (verbose) {
            Console.step("Sift down from " + at(a, i) + ". Its children are " + children(a, i, size));
        }
    }

    /** Called BEFORE a[i] and its largest child swap. */
    public void movesDown(Product[] a, int i, int largest) {
        if (verbose) {
            Console.step("  " + at(a, i) + " is smaller than its largest child " + at(a, largest)
                    + " and moves one level down to index " + largest);
        }
    }

    /** a[i] is not smaller than its children, so the heap rule holds here. */
    public void staysPut(Product[] a, int i, int size) {
        if (verbose && HeapSort.leftChild(i) < size) { // a leaf has nothing to say
            Console.step("  " + at(a, i) + " is not smaller than its children " + children(a, i, size) + ": it stays");
        }
    }

    public void heapBuilt(Product[] a) {
        if (verbose) {
            System.out.println();
            System.out.println("Max-heap built. The largest element is in the root: " + a[0]);
            printArrayAndTree(a, a.length);
            System.out.println();
        }
    }

    public void sortPhase() {
        if (verbose) {
            System.out.println("PHASE 2: swap the root with the last element in the heap, then repair the heap. Again and again.");
        }
    }

    /** Called BEFORE the root and a[end] swap. */
    public void rootToEnd(Product[] a, int end) {
        if (verbose) {
            Console.step("Root " + at(a, 0) + " swaps with the last element in the heap " + at(a, end)
                    + ", and is now in its final place. The heap shrinks to a[0.." + (end - 1) + "]");
        }
    }

    public void heapRepaired(Product[] a, int end) {
        if (verbose) {
            System.out.println("  Heap repaired:");
            printArrayAndTree(a, end);
            System.out.println();
        }
    }

    public void done(int comparisons, int swaps) {
        if (verbose) {
            System.out.println("Comparisons: " + comparisons + ", swaps: " + swaps);
        }
    }

    // ---------------------------------------------------------------------

    /** "Kasket (99 kr.) at [1]" */
    private static String at(Product[] a, int i) {
        return a[i] + " at [" + i + "]";
    }

    /** "[3] Jakke 499 and [4] Sokker 49", or just the left one if there is no right child. */
    private static String children(Product[] a, int i, int size) {
        int l = HeapSort.leftChild(i), r = HeapSort.rightChild(i);
        String s = "[" + l + "] " + a[l].name + " " + a[l].price;
        if (r < size) {
            s += " and [" + r + "] " + a[r].name + " " + a[r].price;
        }
        return s;
    }

    /** Prints the array (heap | sorted) and the heap part as a tree, level by level. */
    private static void printArrayAndTree(Product[] a, int heapSize) {
        String sorted = heapSize < a.length ? "  |  sorted: " + Console.list(a, heapSize, a.length) : "";
        System.out.println("    Array: heap " + Console.list(a, 0, heapSize) + sorted);
        System.out.println("    Tree (children of [i] are [2i+1] and [2i+2], parent is [(i-1)/2]):");
        int start = 0, level = 0;
        while (start < heapSize) {
            int end = Math.min(HeapSort.leftChild(start), heapSize); // the next level starts at 2*start+1
            StringBuilder line = new StringBuilder("      Level " + level + ": ");
            for (int i = start; i < end; i++) {
                line.append("[").append(i).append("] ").append(a[i].name).append(' ').append(a[i].price)
                    .append(i > 0 ? " (parent " + HeapSort.parent(i) + ")" : "").append("   ");
            }
            System.out.println(line.toString().stripTrailing());
            start = end;
            level++;
        }
    }
}
