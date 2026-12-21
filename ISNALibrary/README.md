# ISNALibrary

A dependency-free Java library of data structures and algorithms, built for the Algorithms and Data Structures course.

## Project structure

```
ISNALibrary/
├── README.md                <- this file
├── .gitignore
├── queue/
│   ├── README.md
│   ├── IsnaQueue.java
│   └── EmptyQueueException.java
├── stack/
│   ├── README.md
│   ├── IsnaStack.java
│   └── EmptyStackException.java
├── linkedlist/
│   ├── README.md
│   └── IsnaLinkedList.java
├── tree/
│   ├── README.md
│   └── IsnaBinaryTree.java
├── graph/
│   ├── README.md
│   └── IsnaGraph.java
├── sorting/
│   ├── README.md
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── ShellSort.java
│   ├── MergeSort.java
│   └── QuickSort.java
└── demo/
    ├── README.md
    ├── BENCHMARK.md
    ├── MainQueue.java
    ├── MainStack.java
    ├── MainLinkedList.java
    ├── MainTree.java
    ├── MainGraph.java
    ├── MainSort.java
    └── MainBenchmark.java
```

Each package has its own README with its public API, complexity, and demo output.

## Requirements

- JDK 17 or newer (tested with Java 25)
- No external libraries

## Compile

From the `ISNALibrary` folder in PowerShell:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object FullName
javac -d out -encoding UTF-8 $files
```

The compiled `.class` files are written to `out/`.

## Run a demo

```powershell
java -cp out demo.MainQueue
java -cp out demo.MainStack
java -cp out demo.MainLinkedList
java -cp out demo.MainTree
java -cp out demo.MainGraph
java -cp out demo.MainSort
java -cp out demo.MainBenchmark
```

## How to use each library

Each class is in its own package, so import what you need:

```java
import queue.IsnaQueue;
import stack.IsnaStack;
import linkedlist.IsnaLinkedList;
import tree.IsnaBinaryTree;
import graph.IsnaGraph;
import sorting.MergeSort;
```

| Library | Main class | Details |
|---|---|---|
| queue | `IsnaQueue<T>` | [queue/README.md](queue/README.md) |
| stack | `IsnaStack<T>` | [stack/README.md](stack/README.md) |
| linkedlist | `IsnaLinkedList<T>` | [linkedlist/README.md](linkedlist/README.md) |
| tree | `IsnaBinaryTree<T>` | [tree/README.md](tree/README.md) |
| graph | `IsnaGraph<T>` | [graph/README.md](graph/README.md) |
| sorting | `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort` | [sorting/README.md](sorting/README.md) |
| demo | Example programs and benchmark | [demo/README.md](demo/README.md), [demo/BENCHMARK.md](demo/BENCHMARK.md) |

## Complexity summary

| Structure / algorithm | Key operations |
|---|---|
| Queue | enqueue, dequeue: O(1) amortized / O(1) |
| Stack | push, pop: O(1) amortized / O(1) |
| Linked list | addFirst, addLast: O(1); get, insert, remove: O(n) |
| Binary search tree | insert, contains, delete: O(log n) average, O(n) worst |
| Graph | BFS, DFS: O(V + E); Dijkstra: O((V + E) log V); Prim: O(E log V); Kruskal: O(E log E) |
| Sorting | See [sorting/README.md](sorting/README.md) |

## Author

Maulana Isna Andika