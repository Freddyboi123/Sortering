# Sortering

Bubble Sort, Merge Sort, Quick Sort and Heap Sort on the same dataset: 12 webshop products sorted by price.
Three pairs have the same price (Kasket/Handsker 99, T-shirt/Skjorte 149, Hue/Tørklæde 199), so you can see which sorts are stable.

## Java (console)

Run `Main` in IntelliJ, or `.\run.ps1`. The program asks which sort to demonstrate, shows it step by step
(Enter = next step, `a` = run to the end), and prints the final result and the number of comparisons.

The algorithm files only contain the algorithms. Everything that is only there to show them
(menu, printing, recaps) is in [src/sorting/logic/](src/sorting/logic/).

| File | Contents |
|---|---|
| [Main.java](src/sorting/Main.java) | Start here: runs the menu |
| [Product.java](src/sorting/Product.java) | Product (name + price) and the dataset |
| [BubbleSort.java](src/sorting/BubbleSort.java) | Early exit. `>` keeps it stable |
| [MergeSort.java](src/sorting/MergeSort.java) | Divide / solve recursively / merge. `<=` keeps it stable |
| [QuickSort.java](src/sorting/QuickSort.java) | Lomuto. Pivot: last element or median of three |
| [HeapSort.java](src/sorting/HeapSort.java) | Max-heap in the array (2i+1, 2i+2, (i-1)/2) |
| [logic/Menu.java](src/sorting/logic/Menu.java) | Menus, recap tables, bigger datasets, stability check |
| [logic/Console.java](src/sorting/logic/Console.java) | Step-by-step pauses and printing lists |
| [logic/Datasets.java](src/sorting/logic/Datasets.java) | Sorted, reversed and generated datasets |
| logic/*Trace.java | The step-by-step output for each algorithm |

## HTML (visual)

Open [visual/index.html](visual/index.html) in a browser. There is one page per sorting method, with Next / Prev / Play.

- **Bubble:** compared pairs light up and the sorted tail turns green.
- **Merge:** the left and right halves are coloured, and a "waiting calls" list shows that the left half is finished before the right half starts.
- **Quick:** the pivot and the areas smaller / not smaller / not checked yet are coloured. "Already sorted" input shows a bad pivot.
- **Heap:** the tree and the array are drawn side by side, and the same product lights up in both.

## Results (12 products, random order)

| | Comparisons | Best / worst | Stable |
|---|---:|---|---|
| Bubble Sort | 60 | O(n) / O(n²) | yes |
| Merge Sort | 29 | O(n log n) / O(n log n) | yes |
| Quick Sort | 29 | O(n log n) / O(n²) | no |
| Heap Sort | 52 | O(n log n) / O(n log n) | no |
