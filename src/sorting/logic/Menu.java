package sorting.logic;

import sorting.BubbleSort;
import sorting.HeapSort;
import sorting.MergeSort;
import sorting.Product;
import sorting.QuickSort;

/**
 * The menu, the recap tables and the stability check.
 * None of this is part of the sorting algorithms: it only runs them and shows the results.
 */
public class Menu {
    private static QuickSort.Pivot quickPivot = QuickSort.Pivot.LAST; // chosen in the Quick Sort menu

    public static void run() {
        while (true) {
            System.out.println();
            System.out.println("What sorting would you like to demonstrate?");
            System.out.println("  1) Bubble Sort");
            System.out.println("  2) Merge Sort");
            System.out.println("  3) Quick Sort");
            System.out.println("  4) Heap Sort");
            System.out.println("  0) Exit");
            System.out.print("> ");
            String choice = Console.readLine().trim();
            if (choice.equals("0")) {
                return;
            }

            Product[] products = Product.dataset();
            if (choice.matches("[1-4]")) {
                products = datasetMenu(choice);
                if (products == null) { // recap shown, or invalid choice
                    continue;
                }
            }
            if (choice.equals("3")) {
                quickPivot = pivotMenu();
                if (quickPivot == null) {
                    continue;
                }
            }
            Product[] original = products.clone(); // to check stability afterwards
            System.out.println();
            System.out.println("Start: " + Console.list(products));
            System.out.println("(Enter = next step, a + Enter = run to the end)");
            System.out.println();
            Console.resetPauses();

            switch (choice) {
                case "1" -> BubbleSort.sort(products, true);
                case "2" -> MergeSort.sort(products, true);
                case "3" -> QuickSort.sort(products, true, quickPivot);
                case "4" -> HeapSort.sort(products, true);
                default -> {
                    System.out.println("Please choose 1-4.");
                    continue;
                }
            }

            System.out.println();
            System.out.println("Final result:");
            for (int i = 0; i < products.length; i++) {
                System.out.println("  " + (i + 1) + ". " + products[i]);
            }
            stabilityCheck(original, products);
        }
    }

    /**
     * Looks at every group of products with the same price: are they still in the same order as before sorting?
     * A stable sort always keeps that order. If even one group is flipped, the sort is NOT stable.
     */
    private static void stabilityCheck(Product[] before, Product[] after) {
        System.out.println();
        System.out.println("Stability check (products with the same price):");
        boolean flipped = false;
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        for (Product p : before) {
            if (!seen.add(p.price)) {
                continue;
            }
            String orderBefore = sameprice(before, p.price);
            String orderAfter = sameprice(after, p.price);
            if (!orderBefore.contains(",")) {
                continue; // only one product with this price
            }
            boolean kept = orderBefore.equals(orderAfter);
            flipped |= !kept;
            System.out.printf("  %4d kr.: before %-22s after %-22s %s%n",
                    p.price, orderBefore, orderAfter, kept ? "kept" : "FLIPPED");
        }
        System.out.println(flipped
                ? "  -> At least one pair changed order, so this sort is NOT stable."
                : "  -> Every pair kept its order in this run.");
    }

    /** "Kasket, Handsker": the names with this price, in the order they appear in the array. */
    private static String sameprice(Product[] a, int price) {
        StringBuilder sb = new StringBuilder();
        for (Product p : a) {
            if (p.price == price) {
                sb.append(sb.length() == 0 ? "" : ", ").append(p.name);
            }
        }
        return sb.toString();
    }

    /** Asks which pivot Quick Sort should use for the step-by-step run. */
    private static QuickSort.Pivot pivotMenu() {
        System.out.println();
        System.out.println("How should the pivot be chosen?");
        System.out.println("  1) Last element");
        System.out.println("  2) Median of three (first, middle, last)");
        System.out.print("> ");
        switch (Console.readLine().trim()) {
            case "1": return QuickSort.Pivot.LAST;
            case "2": return QuickSort.Pivot.MEDIAN_OF_THREE;
            default:
                System.out.println("Please choose 1-2.");
                return null;
        }
    }

    /**
     * Asks which version of the dataset Bubble Sort ("1"), Merge Sort ("2"), Quick Sort ("3") or Heap Sort ("4") should run on.
     * Returns the array to sort step by step, or null if a recap ran or the choice was invalid.
     */
    private static Product[] datasetMenu(String algorithm) {
        System.out.println();
        System.out.println("What do you want to sort?");
        System.out.println("  1) Random");
        System.out.println("  2) Already sorted");
        System.out.println("  3) Reverse sorted");
        System.out.println("  4) All 3, with a recap at the end (no step by step)");
        if (algorithm.equals("3")) {
            System.out.println("  5) Bigger and bigger datasets: last element vs median of three (no step by step)");
        }
        System.out.print("> ");
        switch (Console.readLine().trim()) {
            case "1": return Product.dataset();
            case "2": return Datasets.sorted();
            case "3": return Datasets.reversed();
            case "4":
                switch (algorithm) {
                    case "1" -> bubbleRecap();
                    case "2" -> mergeRecap();
                    case "3" -> quickRecap();
                    default -> heapRecap();
                }
                return null;
            case "5":
                if (algorithm.equals("3")) {
                    quickBigTest();
                    return null;
                }
                // fall through: option 5 only exists for Quick Sort
            default:
                System.out.println("Please choose a number from the menu.");
                return null;
        }
    }

    /** Runs Bubble Sort on all three versions without pauses and prints a table. */
    private static void bubbleRecap() {
        String[] names = {"Random", "Already sorted", "Reverse sorted"};
        String[] cases = {"Average O(n^2)", "Best case O(n)", "Worst case O(n^2)"};
        Product[][] inputs = {Product.dataset(), Datasets.sorted(), Datasets.reversed()};

        System.out.println();
        System.out.printf("%-16s %12s %8s   %s%n", "Dataset", "Comparisons", "Swaps", "Complexity");
        for (int i = 0; i < inputs.length; i++) {
            BubbleSort.Result r = BubbleSort.sort(inputs[i], false);
            System.out.printf("%-16s %12d %8d   %s%n",
                    names[i], r.comparisons(), r.swaps(), cases[i]);
        }
    }

    /** Runs Merge Sort on all three versions without pauses and prints a table. */
    private static void mergeRecap() {
        String[] names = {"Random", "Already sorted", "Reverse sorted"};
        String[] cases = {"O(n log n)", "O(n log n)", "O(n log n)"}; // the same in every case
        Product[][] inputs = {Product.dataset(), Datasets.sorted(), Datasets.reversed()};
        int n = inputs[0].length;

        System.out.println();
        System.out.printf("%-16s %12s %8s   %s%n", "Dataset", "Comparisons", "Copies", "Complexity");
        for (int i = 0; i < inputs.length; i++) {
            MergeSort.Result r = MergeSort.sort(inputs[i], false);
            System.out.printf("%-16s %12d %8d   %s%n",
                    names[i], r.comparisons(), r.copies(), cases[i]);
        }
        System.out.println();
        System.out.printf("Merge Sort is O(n log n) in every case: n log2 n = %d * %.1f = about %.0f.%n",
                n, Math.log(n) / Math.log(2), n * Math.log(n) / Math.log(2));
        System.out.println("Sorted and reversed input need FEWER comparisons: in every merge one half runs out early,");
        System.out.println("and the rest of the other half is copied without comparing. Random input mixes the halves,");
        System.out.println("so both halves last until the end and more comparisons are needed.");
        System.out.println("Merge sort never swaps: every merge COPIES its elements into a new result[] array,");
        System.out.println("so the number of copies is the same for every dataset.");
    }

    /** Runs Heap Sort on all three versions without pauses and prints a table. */
    private static void heapRecap() {
        String[] names = {"Random", "Already sorted", "Reverse sorted"};
        Product[][] inputs = {Product.dataset(), Datasets.sorted(), Datasets.reversed()};
        int n = inputs[0].length;

        System.out.println();
        System.out.printf("%-16s %12s %8s   %s%n", "Dataset", "Comparisons", "Swaps", "Complexity");
        for (int i = 0; i < inputs.length; i++) {
            HeapSort.Result r = HeapSort.sort(inputs[i], false);
            System.out.printf("%-16s %12d %8d   %s%n", names[i], r.comparisons(), r.swaps(), "O(n log n)");
        }
        System.out.println();
        System.out.printf("Heap Sort is O(n log n) in every case: n log2 n = %d * %.1f = about %.0f.%n",
                n, Math.log(n) / Math.log(2), n * Math.log(n) / Math.log(2));
        System.out.println("The order of the input matters very little: phase 1 turns ANY input into a max-heap,");
        System.out.println("and phase 2 always does n - 1 rounds of 'root to the end + sift down' (at most log2 n levels).");
        System.out.println("Reversed input is already a max-heap (every parent >= its children), so phase 1 has no");
        System.out.println("swaps, but phase 2 still has to do all the work. Sorted input is the opposite of a max-heap,");
        System.out.println("so phase 1 has to move many elements down.");
    }

    /** Runs Quick Sort on all three versions with both pivot choices, without pauses, and prints a table. */
    private static void quickRecap() {
        String[] names = {"Random", "Already sorted", "Reverse sorted"};
        String[] lastCases = {"Average O(n log n)", "Worst case O(n^2)", "Worst case O(n^2)"};

        System.out.println();
        System.out.printf("%-16s %-16s %12s %8s %10s   %s%n",
                "Dataset", "Pivot", "Comparisons", "Swaps", "Max depth", "Complexity");
        for (QuickSort.Pivot pivot : QuickSort.Pivot.values()) {
            Product[][] inputs = {Product.dataset(), Datasets.sorted(), Datasets.reversed()};
            for (int i = 0; i < inputs.length; i++) {
                QuickSort.Result r = QuickSort.sort(inputs[i], false, pivot);
                String complexity = pivot == QuickSort.Pivot.LAST ? lastCases[i] : "O(n log n)";
                System.out.printf("%-16s %-16s %12d %8d %10d   %s%n", names[i], pivot.description,
                        r.comparisons(), r.swaps(), r.maxDepth(), complexity);
            }
        }
        System.out.println();
        System.out.println("With the LAST element as pivot, sorted input is the worst case: the pivot is always the");
        System.out.println("largest element in its part, so everything ends up LEFT of it and the right side is empty.");
        System.out.println("Each partition only removes 1 element (the pivot), so it takes n - 1 partitions of size");
        System.out.println("n, n-1, n-2, ... = about n^2/2 comparisons, and the recursion gets n calls deep.");
        System.out.println("Reversed input is just as bad: there the pivot is always the SMALLEST element.");
        System.out.println("With n = 12 the difference is small. Choose option 5 to see it clearly on bigger datasets.");
    }

    /** Sorted vs random input on bigger and bigger datasets, with both pivot choices. */
    private static void quickBigTest() {
        int[] sizes = {12, 100, 1000, 5000};
        System.out.println();
        System.out.println("Comparisons (and the deepest recursion) for Quick Sort on bigger datasets:");
        System.out.println();
        System.out.printf("%6s | %-22s | %-22s | %-22s | %10s %12s%n",
                "n", "Random, last", "Sorted, last", "Sorted, median3", "n log2 n", "n^2 / 2");
        System.out.println("-".repeat(108));
        for (int n : sizes) {
            QuickSort.Result random = QuickSort.sort(Datasets.random(n), false, QuickSort.Pivot.LAST);
            QuickSort.Result sortedLast = QuickSort.sort(Datasets.sorted(n), false, QuickSort.Pivot.LAST);
            QuickSort.Result sortedMedian = QuickSort.sort(Datasets.sorted(n), false,
                    QuickSort.Pivot.MEDIAN_OF_THREE);
            System.out.printf("%6d | %-22s | %-22s | %-22s | %10.0f %12d%n", n,
                    cell(random), cell(sortedLast), cell(sortedMedian),
                    n * Math.log(n) / Math.log(2), (long) n * n / 2);
        }
        System.out.println();
        System.out.println("(depth X) = how many quickSort calls were on the call stack at the deepest point.");
        System.out.println();
        System.out.println("Sorted + last element: the comparisons follow n^2 / 2, and the depth equals n.");
        System.out.println("  10x more data -> about 100x more work. With a much bigger list the deep recursion");
        System.out.println("  would even crash with a StackOverflowError.");
        System.out.println("Sorted + median of three: the middle element becomes the pivot, so every part is split");
        System.out.println("  in two halves. The comparisons follow n log n, and the depth stays around log2 n.");
        System.out.println("  Sorted input goes from the WORST case to one of the BEST cases.");
    }

    private static String cell(QuickSort.Result r) {
        return r.comparisons() + " (depth " + r.maxDepth() + ")";
    }
}
