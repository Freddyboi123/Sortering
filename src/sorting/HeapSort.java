package sorting;

/**
 * Heap Sort with a max-heap built directly in the array.
 * The array IS the tree:  left child = 2i+1, right child = 2i+2, parent = (i-1)/2.
 * Always O(n log n). Not stable.
 */
public class HeapSort {
    private static int comparisons;

    public static void sort(Product[] a) {
        comparisons = 0;
        int n = a.length;

        // PHASE 1: build the max-heap (sift down from the last parent back to the root)
        System.out.println("Phase 1: build max-heap");
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(a, i, n);
        }
        System.out.println("  Max-heap built. Largest element in the root: " + a[0]);
        printTree(a, n);

        // PHASE 2: swap the root with the last element, then repair the heap
        System.out.println("Phase 2: move the root to the end, again and again");
        for (int end = n - 1; end > 0; end--) {
            Main.step("Root " + a[0] + " swaps with " + a[end] + " and is now in its final place");
            Main.swap(a, 0, end);
            siftDown(a, 0, end); // the heap is now a[0..end-1]
            System.out.println("  Heap: " + Main.list(a, 0, end) + " | sorted: " + Main.list(a, end, n));
        }
        System.out.println("Comparisons: " + comparisons);
    }

    /** Moves a[i] down until it is larger than both its children. The heap is a[0..size-1]. */
    private static void siftDown(Product[] a, int i, int size) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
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
                return;
            }
            Main.step("  " + a[i] + " is smaller than its largest child " + a[largest] + " and moves one level down");
            Main.swap(a, i, largest);
            i = largest;
        }
    }

    /** Prints the heap level by level (index [i] shows it is the same data as the array). */
    private static void printTree(Product[] a, int size) {
        int start = 0, level = 0;
        while (start < size) {
            int end = Math.min(2 * start + 1, size);
            StringBuilder line = new StringBuilder("    Level " + level + ": ");
            for (int i = start; i < end; i++) {
                int parent = (i - 1) / 2;
                line.append("[").append(i).append("] ").append(a[i].name).append(' ').append(a[i].price)
                        .append(i > 0 ? " (parent " + parent + ")" : "").append("   ");
            }
            System.out.println(line);
            start = end;
            level++;
        }
    }
}
