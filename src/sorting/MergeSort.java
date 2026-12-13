package sorting;

import java.util.Arrays;
import sorting.logic.MergeSortTrace;

/**
 * Merge Sort (recursive). Always O(n log n). Stable.
 *
 * The trace.xxx(...) lines only print what happens (see logic/MergeSortTrace).
 * They do not change the algorithm.
 */
public class MergeSort {
    private static int comparisons;
    private static int copies;   // merge sort never swaps: it COPIES every element into a new result[] array
    private static MergeSortTrace trace;

    /** The counts from one run, so the recap can compare runs. */
    public record Result(int comparisons, int copies) {}

    /** verbose = true: prints every step and waits for Enter. false: just sorts and counts. */
    public static Result sort(Product[] a, boolean verbose) {
        comparisons = 0;
        copies = 0;
        trace = new MergeSortTrace(verbose);

        Product[] sorted = mergeSort(a, "whole array");
        System.arraycopy(sorted, 0, a, 0, a.length);

        trace.done(comparisons, copies);
        return new Result(comparisons, copies);
    }

    private static Product[] mergeSort(Product[] list, String side) {
        trace.call(list, side);

        // BASE CASE: one element is already sorted
        if (list.length <= 1) {
            trace.baseCase(list, side);
            return list;
        }

        // 1. DIVIDE
        int mid = list.length / 2;
        // From is inclusive, to is exclusive
        Product[] left = Arrays.copyOfRange(list, 0, mid);
        Product[] right = Arrays.copyOfRange(list, mid, list.length);
        trace.split(list, side, left, right);

        // 2. SOLVE RECURSIVELY: the left half is finished completely before the right half starts
        left = mergeSort(left, "left half");
        trace.leftHalfDone(list, left);
        right = mergeSort(right, "right half");

        // 3. COMBINE (MERGE)
        Product[] result = merge(left, right);
        trace.merged(list, left, right, result, comparisons, copies);
        return result;
    }

    /** Merges two sorted arrays into one sorted array. */
    private static Product[] merge(Product[] left, Product[] right) {
        Product[] result = new Product[left.length + right.length];
        //post-increment.
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            comparisons++;
            boolean takeLeft = left[i].compareTo(right[j]) <= 0; //this part makes it stable: if equal, take from left first
            trace.compare(left, i, right, j, takeLeft);
            if (takeLeft) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        // One side is empty: the rest of the other side is already sorted, so it is copied WITHOUT comparing
        trace.copyRest(left, i, right, j);
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
        copies += result.length; // every element of this part was copied once into result[]
        return result;
    }
}
