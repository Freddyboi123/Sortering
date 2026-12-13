package sorting;

import sorting.logic.HeapSortTrace;

/**
 * Heap Sort with a max-heap built directly in the array (no PriorityQueue).
 * The array IS the tree:  left child = 2i+1, right child = 2i+2, parent = (i-1)/2.
 * Always O(n log n). Not stable.
 *
 * The trace.xxx(...) lines only print what happens (see logic/HeapSortTrace).
 * They do not change the algorithm.
 */
public class HeapSort {
    private static int comparisons;
    private static int swaps;
    private static HeapSortTrace trace;

    /** The counts from one run, so the recap can compare runs. */
    public record Result(int comparisons, int swaps) {}

    // The index formulas: the tree is stored level by level in the array
    public static int leftChild(int i)  { return 2 * i + 1; }
    public static int rightChild(int i) { return 2 * i + 2; }
    public static int parent(int i)     { return (i - 1) / 2; }

    /** verbose = true: prints every step and waits for Enter. false: just sorts and counts. */
    public static Result sort(Product[] a, boolean verbose) {
        comparisons = 0;
        swaps = 0;
        trace = new HeapSortTrace(verbose);
        int n = a.length;

        // =====================================================================
        // PHASE 1: BUILD THE MAX-HEAP
        // Every parent must be at least as large as its children. Leaves are already
        // fine, so start at the last parent, parent(n - 1), and sift down back to the root.
        // =====================================================================
        trace.buildHeap(a);
        for (int i = parent(n - 1); i >= 0; i--) {
            trace.siftDownFrom(a, i, n);
            siftDown(a, i, n);
        }
        trace.heapBuilt(a);

        // =====================================================================
        // PHASE 2: SWAP THE ROOT WITH THE LAST ELEMENT, THEN REPAIR THE HEAP. AGAIN AND AGAIN.
        // The root is the largest element in the heap, so it belongs at the end.
        // After the swap the heap is one smaller: a[0..end-1] is heap, a[end..n-1] is sorted.
        // =====================================================================
        trace.sortPhase();
        for (int end = n - 1; end > 0; end--) {
            trace.rootToEnd(a, end);
            swap(a, 0, end); // this long jump past equal elements is what makes Heap Sort NOT stable
            siftDown(a, 0, end); // repair the heap a[0..end-1]
            trace.heapRepaired(a, end);
        }

        trace.done(comparisons, swaps);
        return new Result(comparisons, swaps);
    }

    /** Moves a[i] down until it is larger than both its children. The heap is a[0..size-1]. */
    private static void siftDown(Product[] a, int i, int size) {
        while (true) {
            int left = leftChild(i);
            int right = rightChild(i);
            int largest = i;
            
            if (left < size) {
                comparisons++;
                if (a[left].compareTo(a[largest]) > 0) {
                    largest = left;
                }
            }
            if (right < size) {
                comparisons++;
                if (a[right].compareTo(a[largest]) > 0) {
                    largest = right;
                }
            }
            if (largest == i) {
                trace.staysPut(a, i, size);
                return;
            }
            trace.movesDown(a, i, largest);
            swap(a, i, largest);
            i = largest;
        }
    }

    private static void swap(Product[] a, int i, int j) {
        Product tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
        swaps++;
    }
}
