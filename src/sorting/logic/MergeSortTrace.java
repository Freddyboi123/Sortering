package sorting.logic;

import java.util.ArrayDeque;
import java.util.Deque;
import sorting.Product;

/**
 * Prints what MergeSort does, step by step, including the CALL STACK.
 * Each line of the stack is one call to mergeSort that has started but not yet returned.
 * The top line is the call that is running right now; every line below it is paused,
 * waiting for the call above it to return.
 *
 * With verbose = false every method does nothing, so the recap runs without printing.
 */
public class MergeSortTrace {

    /** One call to mergeSort that is currently on the stack. */
    private static class Frame {
        final Product[] list;
        final String side;   // "whole array", "left half" or "right half" of its caller
        String status;       // what this call is doing / waiting for right now

        Frame(Product[] list, String side) {
            this.list = list;
            this.side = side;
        }
    }

    private final boolean verbose;
    /** Our own copy of the call stack, so we can print it. Top of the stack = first element. */
    private final Deque<Frame> stack = new ArrayDeque<>();
    /** What happened in the merge that is running now (one merge always runs to the end before the next starts). */
    private StringBuilder mergeLog = new StringBuilder();
    private int mergeComparisons;

    public MergeSortTrace(boolean verbose) {
        this.verbose = verbose;
    }

    /** A new call to mergeSort starts: it goes ON TOP of the stack. */
    public void call(Product[] list, String side) {
        stack.push(new Frame(list, side));
    }

    public void baseCase(Product[] list, String side) {
        stack.peek().status = "base case, returning";
        show("PUSH  mergeSort(" + Console.list(list) + ")  (" + side + ")",
                "Only one element, so this is the BASE CASE: nothing to split.",
                "It returns immediately and is POPPED off the stack.");
        stack.pop();
    }

    public void split(Product[] list, String side, Product[] left, Product[] right) {
        stack.peek().status = "waiting for LEFT half";
        show("PUSH  mergeSort(" + Console.list(list) + ")  (" + side + ")",
                "Split into " + Console.list(left) + " and " + Console.list(right) + ".",
                "This call PAUSES and calls mergeSort on the LEFT half first.");
    }

    public void leftHalfDone(Product[] list, Product[] sortedLeft) {
        stack.peek().status = "waiting for RIGHT half";
        show("BACK  in mergeSort(" + Console.list(list) + ")",
                "The left half came back sorted: " + Console.list(sortedLeft) + ".",
                "This call PAUSES again and now calls mergeSort on the RIGHT half.");
    }

    public void compare(Product[] left, int i, Product[] right, int j, boolean takeLeft) {
        mergeComparisons++;
        mergeLog.append("\n      ").append(mergeComparisons).append(". left[").append(i).append("] ").append(left[i])
                .append(" vs right[").append(j).append("] ").append(right[j]).append(" -> take ");
        if (takeLeft) {
            boolean equal = left[i].compareTo(right[j]) == 0;
            mergeLog.append(left[i].name).append(equal ? " (equal price: LEFT goes first, so it is stable)" : " (left)");
        } else {
            mergeLog.append(right[j].name).append(" (right)");
        }
    }

    public void copyRest(Product[] left, int i, Product[] right, int j) {
        if (i < left.length) {
            mergeLog.append("\n      right[] is empty -> copy the rest of left[] without comparing: ")
                    .append(Console.list(left, i, left.length));
        }
        if (j < right.length) {
            mergeLog.append("\n      left[] is empty -> copy the rest of right[] without comparing: ")
                    .append(Console.list(right, j, right.length));
        }
    }

    public void merged(Product[] list, Product[] left, Product[] right, Product[] result,
                       int totalComparisons, int totalCopies) {
        stack.peek().status = "merging, then returning";
        show("BACK  in mergeSort(" + Console.list(list) + ")",
                "Both halves are sorted: left[] = " + Console.list(left) + ", right[] = " + Console.list(right) + ".",
                "MERGE them:" + mergeLog,
                "-> " + Console.list(result),
                mergeComparisons + " comparisons and " + result.length + " copies in this merge"
                        + " (total so far: " + totalComparisons + " comparisons, " + totalCopies + " copies)."
                        + " Then this call returns and is POPPED.");
        stack.pop();
        mergeLog = new StringBuilder(); // the next merge starts with an empty log
        mergeComparisons = 0;
    }

    public void done(int comparisons, int copies) {
        if (verbose) {
            System.out.println("Comparisons: " + comparisons + ", copies: " + copies);
        }
    }

    /** Prints what just happened plus the current call stack, then waits for Enter. */
    private void show(String title, String... lines) {
        if (!verbose) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(">> ").append(title).append('\n');
        for (String line : lines) {
            sb.append("   ").append(line).append('\n');
        }
        sb.append('\n');
        sb.append("   Call stack (depth ").append(stack.size()).append(", top = running now):\n");

        boolean top = true;
        for (Frame f : stack) { // iterates from the top of the stack down
            sb.append(top ? "   -> " : "      ")
              .append("mergeSort(").append(Console.list(f.list)).append(")")
              .append("  [").append(f.side).append("]  ")
              .append(f.status).append('\n');
            top = false;
        }
        sb.append("      ---- bottom: sort() ----");
        Console.step(sb.toString());
        System.out.println();
    }
}
