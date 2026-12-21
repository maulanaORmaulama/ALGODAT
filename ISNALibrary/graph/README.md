# Graph

`IsnaGraph<T>` stores a graph as an adjacency list. It supports directed and undirected graphs. Each edge has a weight (default 1.0).

## Public API

| Method | Description | Time |
|---|---|---|
| `void addVertex(T v)` | Adds a vertex if it does not exist | O(1) |
| `void addEdge(T from, T to, double weight)` | Adds an edge and creates missing vertices | O(1) |
| `void addEdge(T from, T to)` | Adds an edge with weight 1.0 | O(1) |
| `Set<T> vertices()` | Returns all vertices | O(1) |
| `List<Edge<T>> neighbors(T v)` | Returns the outgoing edges of `v`. Throws `NoSuchElementException` if `v` does not exist | O(1) |
| `boolean isDirected()` | Returns `true` if the graph is directed | O(1) |
| `List<T> bfs(T start)` | Breadth-first visiting order | O(V + E) |
| `List<T> dfs(T start)` | Depth-first visiting order (iterative) | O(V + E) |
| `PathResult<T> dijkstra(T source)` | Shortest distances and paths. Throws `IllegalArgumentException` on a negative weight | O((V + E) log V) |
| `MstResult<T> prim()` | Minimum spanning forest. Undirected graphs only | O(E log V) |
| `MstResult<T> kruskal()` | Minimum spanning forest. Undirected graphs only | O(E log E) |

`PathResult<T>` has `distanceTo(T target)` and `pathTo(T target)`.
`MstResult<T>` has `edges` (a list of `WeightedEdge<T>`) and `totalWeight`.

## Example

```java
import graph.IsnaGraph;

IsnaGraph<String> g = new IsnaGraph<>();
g.addEdge("A", "B", 4);
g.addEdge("A", "C", 2);
System.out.println(g.bfs("A"));                      // [A, B, C]
System.out.println(g.dijkstra("A").distanceTo("B")); // 4.0
```

## Demo output (`demo/MainGraph.java`)

The demo graph has these edges: A-B(4), A-C(2), B-C(5), B-D(10), C-E(3), E-D(4), D-F(11).

```
BFS dari A : [A, B, C, D, E, F]
DFS dari A : [A, B, C, E, D, F]
Dijkstra A ke F: jarak=20.0, jalur=[A, C, E, D, F]
Prim    : total=24.0, edge=[A -(2.0)- C, C -(3.0)- E, A -(4.0)- B, E -(4.0)- D, D -(11.0)- F]
Kruskal : total=24.0, edge=[A -(2.0)- C, C -(3.0)- E, A -(4.0)- B, E -(4.0)- D, D -(11.0)- F]
Forest (Kruskal): [1 -(1.0)- 2, 3 -(2.0)- 4], total=3.0
```