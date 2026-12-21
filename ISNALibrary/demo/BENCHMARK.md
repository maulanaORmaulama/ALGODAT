# Benchmark

`MainBenchmark.java` measures how long each sorting algorithm takes on random `Integer` arrays of size 1,000, 10,000 and 100,000.

Bubble, Selection and Insertion Sort are skipped for n = 100,000. They are O(n²), so they would take too long.

## Run

```powershell
java -cp out demo.MainBenchmark
```

## Method

- Input is generated with `new Random(42)`, so each run uses the same data.
- Time is measured with `System.nanoTime()` and printed in milliseconds.
- Each algorithm runs once per size. Results depend on the machine, so run the program 2 or 3 times and compare the results.

## Output

Replace the values below with the results from your own machine.

```
Algoritma      n=1000       n=10000      n=100000
BubbleSort     <ms>         <ms>         skip
SelectionSort  <ms>         <ms>         skip
InsertionSort  <ms>         <ms>         skip
ShellSort      <ms>         <ms>         <ms>
MergeSort      <ms>         <ms>         <ms>
QuickSort      <ms>         <ms>         <ms>
```

Expected pattern: the O(n²) algorithms grow sharply from 1,000 to 10,000. MergeSort and QuickSort stay fast at 100,000.