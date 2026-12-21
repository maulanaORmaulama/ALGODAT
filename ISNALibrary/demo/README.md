# Demo

Each `Main*.java` file runs one component and prints the result.

| File | Contents |
|---|---|
| `MainQueue.java` | `IsnaQueue` |
| `MainStack.java` | `IsnaStack` |
| `MainLinkedList.java` | `IsnaLinkedList` |
| `MainTree.java` | `IsnaBinaryTree` |
| `MainGraph.java` | BFS, DFS, Dijkstra, Prim, Kruskal |
| `MainSort.java` | All six sorting algorithms |
| `MainBenchmark.java` | Timing for sorting. See [BENCHMARK.md](BENCHMARK.md) |

## Run

From the `ISNALibrary` folder, after compiling (see the root [README.md](../README.md)):

```powershell
java -cp out demo.MainQueue
java -cp out demo.MainStack
java -cp out demo.MainLinkedList
java -cp out demo.MainTree
java -cp out demo.MainGraph
java -cp out demo.MainSort
java -cp out demo.MainBenchmark
```