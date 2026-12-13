package sorting;

import java.util.Arrays;

/**
 * Merge Sort (recursive). Always O(n log n). Stable.
 * The indentation in the output shows how deep in the recursion we are.
 */
public class MergeSort {
    private static int comparisons;

    public static void sort(Product[] a) {
        comparisons = 0;
        Product[] sorted = mergeSort(a, "");
        System.arraycopy(sorted, 0, a, 0, a.length);
        System.out.println("Comparisons: " + comparisons);
    }

    private static Product[] mergeSort(Product[] list, String indent) {
        if (list.length <= 1) {
            Main.step(indent + Main.list(list) + " has one element and is already sorted");
            return list;
        }

        // 1. DIVIDE
        int mid = list.length / 2;
        Product[] left = Arrays.copyOfRange(list, 0, mid);
        Product[] right = Arrays.copyOfRange(list, mid, list.length);
        Main.step(indent + "Split " + Main.list(list) + " into " + Main.list(left) + " and " + Main.list(right));

        // 2. SOLVE RECURSIVELY (the left half is finished completely before the right half starts)
        left = mergeSort(left, indent + "    ");
        right = mergeSort(right, indent + "    ");

        // 3. COMBINE (MERGE)
        Product[] result = new Product[list.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            comparisons++;
            if (left[i].compareTo(right[j]) <= 0) { // '<= 0' -> on equal price take LEFT first -> STABLE
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
        Main.step(indent + "Merge " + Main.list(left) + " and " + Main.list(right) + " -> " + Main.list(result));
        return result;
    }
}
