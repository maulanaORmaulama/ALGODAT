package demo;

import graph.IsnaGraph;

public class MainGraph {

    public static void main(String[] args) {
        IsnaGraph<String> g = new IsnaGraph<>();
        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 2);
        g.addEdge("B", "C", 5);
        g.addEdge("B", "D", 10);
        g.addEdge("C", "E", 3);
        g.addEdge("E", "D", 4);
        g.addEdge("D", "F", 11);

        System.out.println("BFS dari A : " + g.bfs("A"));
        System.out.println("DFS dari A : " + g.dfs("A"));

        IsnaGraph.PathResult<String> sp = g.dijkstra("A");
        System.out.println("Dijkstra A ke F: jarak=" + sp.distanceTo("F") + ", jalur=" + sp.pathTo("F"));

        IsnaGraph.MstResult<String> prim = g.prim();
        System.out.println("Prim    : total=" + prim.totalWeight + ", edge=" + prim.edges);

        IsnaGraph.MstResult<String> kruskal = g.kruskal();
        System.out.println("Kruskal : total=" + kruskal.totalWeight + ", edge=" + kruskal.edges);

        IsnaGraph<Integer> h = new IsnaGraph<>();
        h.addEdge(1, 2, 1);
        h.addEdge(3, 4, 2);
        IsnaGraph.MstResult<Integer> forest = h.kruskal();
        System.out.println("Forest (Kruskal): " + forest.edges + ", total=" + forest.totalWeight);
    }
}