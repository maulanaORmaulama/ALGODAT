# Sorting

The sorting package has six in-place algorithms. Each class has the same method:

```java
public static <T extends Comparable<T>> void sort(T[] arr)
```

Sorting works on object arrays (for example `Integer[]`). It does not have overloads for primitive arrays such as `int[]`.

## Algorithms

| Algorithm | Best | Average | Worst | Space | Stable |
|---|---|---|---|---|---|
| BubbleSort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| SelectionSort | O(n²) | O(n²) | O(n²) | O(1) | No |
| InsertionSort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| ShellSort | O(n log n) | depends on gap | O(n²) | O(1) | No |
| MergeSort | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| QuickSort | O(n log n) | O(n log n) | O(n²) | O(log n) | No |

## Example

```java
import sorting.MergeSort;
import java.util.Arrays;

Integer[] data = {5, 2, 9, 1};
MergeSort.sort(data);
System.out.println(Arrays.toString(data)); // [1, 2, 5, 9]
```

## Demo output (`demo/MainSort.java`)

```
Data awal : [64, 34, 25, 12, 22, 11, 90]
Bubble    : [11, 12, 22, 25, 34, 64, 90]
Selection : [11, 12, 22, 25, 34, 64, 90]
Insertion : [11, 12, 22, 25, 34, 64, 90]
Shell     : [11, 12, 22, 25, 34, 64, 90]
Merge     : [11, 12, 22, 25, 34, 64, 90]
Quick     : [11, 12, 22, 25, 34, 64, 90]
QuickSort cocok dengan Arrays.sort(): true
```