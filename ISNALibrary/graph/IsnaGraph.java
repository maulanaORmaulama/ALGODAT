package graph;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

public class IsnaGraph<T> {

    public static class Edge<T> {
        public final T to;
        public final double weight;

        public Edge(T to, double weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static class WeightedEdge<T> implements Comparable<WeightedEdge<T>> {
        public final T from;
        public final T to;
        public final double weight;

        public WeightedEdge(T from, T to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(WeightedEdge<T> other) {
            return Double.compare(this.weight, other.weight);
        }

        @Override
        public String toString() {
            return from + " -(" + weight + ")- " + to;
        }
    }

    public static class MstResult<T> {
        public final List<WeightedEdge<T>> edges;
        public final double totalWeight;

        public MstResult(List<WeightedEdge<T>> edges, double totalWeight) {
            this.edges = edges;
            this.totalWeight = totalWeight;
        }
    }

    public static class PathResult<T> {
        private final Map<T, Double> dist;
        private final Map<T, T> prev;

        private PathResult(Map<T, Double> dist, Map<T, T> prev) {
            this.dist = dist;
            this.prev = prev;
        }

        public double distanceTo(T target) {
            return dist.getOrDefault(target, Double.POSITIVE_INFINITY);
        }

        public List<T> pathTo(T target) {
            if (!dist.containsKey(target)) {
                return Collections.emptyList();
            }
            List<T> path = new ArrayList<>();
            for (T cur = target; cur != null; cur = prev.get(cur)) {
                path.add(cur);
            }
            Collections.reverse(path);
            return path;
        }
    }

    public static class DisjointSet<T> {
        private final Map<T, T> parent = new HashMap<>();
        private final Map<T, Integer> rank = new HashMap<>();

        public DisjointSet(Collection<T> items) {
            for (T item : items) {
                parent.put(item, item);
                rank.put(item, 0);
            }
        }

        public T find(T x) {
            T p = parent.get(x);
            if (p == null) {
                throw new NoSuchElementException("Elemen tidak ada: " + x);
            }
            if (!p.equals(x)) {
                p = find(p);
                parent.put(x, p);
            }
            return p;
        }

        public boolean union(T a, T b) {
            T ra = find(a);
            T rb = find(b);
            if (ra.equals(rb)) {
                return false;
            }
            int rankA = rank.get(ra);
            int rankB = rank.get(rb);
            if (rankA < rankB) {
                parent.put(ra, rb);
            } else if (rankA > rankB) {
                parent.put(rb, ra);
            } else {
                parent.put(rb, ra);
                rank.put(ra, rankA + 1);
            }
            return true;
        }
    }

    private final boolean directed;
    private final Map<T, List<Edge<T>>> adj = new LinkedHashMap<>();
    private final List<WeightedEdge<T>> edges = new ArrayList<>();

    public IsnaGraph(boolean directed) {
        this.directed = directed;
    }

    public IsnaGraph() {
        this(false);
    }

    public void addVertex(T v) {
        adj.putIfAbsent(v, new ArrayList<>());
    }

    public void addEdge(T from, T to, double weight) {
        addVertex(from);
        addVertex(to);
        adj.get(from).add(new Edge<>(to, weight));
        if (!directed) {
            adj.get(to).add(new Edge<>(from, weight));
        }
        edges.add(new WeightedEdge<>(from, to, weight));
    }

    public void addEdge(T from, T to) {
        addEdge(from, to, 1.0);
    }

    public Set<T> vertices() {
        return adj.keySet();
    }

    public List<Edge<T>> neighbors(T v) {
        requireVertex(v);
        return adj.get(v);
    }

    public boolean isDirected() {
        return directed;
    }

    public List<T> bfs(T start) {
        requireVertex(start);
        List<T> order = new ArrayList<>();
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new ArrayDeque<>();

        visited.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            T u = queue.poll();
            order.add(u);
            for (Edge<T> e : adj.get(u)) {
                if (visited.add(e.to)) {
                    queue.add(e.to);
                }
            }
        }
        return order;
    }

    public List<T> dfs(T start) {
        requireVertex(start);
        List<T> order = new ArrayList<>();
        Set<T> visited = new HashSet<>();
        Deque<T> stack = new ArrayDeque<>();

        stack.push(start);
        while (!stack.isEmpty()) {
            T u = stack.pop();
            if (!visited.add(u)) {
                continue;
            }
            order.add(u);
            List<Edge<T>> list = adj.get(u);
            for (int i = list.size() - 1; i >= 0; i--) {
                if (!visited.contains(list.get(i).to)) {
                    stack.push(list.get(i).to);
                }
            }
        }
        return order;
    }

    public PathResult<T> dijkstra(T source) {
        requireVertex(source);
        for (WeightedEdge<T> e : edges) {
            if (e.weight < 0) {
                throw new IllegalArgumentException("Dijkstra tidak mendukung bobot negatif");
            }
        }

        Map<T, Double> dist = new HashMap<>();
        Map<T, T> prev = new HashMap<>();
        Set<T> done = new HashSet<>();
        PriorityQueue<Map.Entry<T, Double>> pq =
                new PriorityQueue<>(Map.Entry.comparingByValue());

        dist.put(source, 0.0);
        pq.add(new AbstractMap.SimpleEntry<>(source, 0.0));

        while (!pq.isEmpty()) {
            T u = pq.poll().getKey();
            if (!done.add(u)) {
                continue;
            }
            for (Edge<T> e : adj.get(u)) {
                double candidate = dist.get(u) + e.weight;
                if (candidate < dist.getOrDefault(e.to, Double.POSITIVE_INFINITY)) {
                    dist.put(e.to, candidate);
                    prev.put(e.to, u);
                    pq.add(new AbstractMap.SimpleEntry<>(e.to, candidate));
                }
            }
        }
        return new PathResult<>(dist, prev);
    }

    public MstResult<T> prim() {
        requireUndirected("Prim");
        Set<T> visited = new HashSet<>();
        List<WeightedEdge<T>> mst = new ArrayList<>();
        double total = 0;

        for (T start : adj.keySet()) {
            if (visited.contains(start)) {
                continue;
            }
            visited.add(start);
            PriorityQueue<WeightedEdge<T>> pq = new PriorityQueue<>();
            for (Edge<T> e : adj.get(start)) {
                pq.add(new WeightedEdge<>(start, e.to, e.weight));
            }
            while (!pq.isEmpty()) {
                WeightedEdge<T> e = pq.poll();
                if (visited.contains(e.to)) {
                    continue;
                }
                visited.add(e.to);
                mst.add(e);
                total += e.weight;
                for (Edge<T> next : adj.get(e.to)) {
                    if (!visited.contains(next.to)) {
                        pq.add(new WeightedEdge<>(e.to, next.to, next.weight));
                    }
                }
            }
        }
        return new MstResult<>(mst, total);
    }

    public MstResult<T> kruskal() {
        requireUndirected("Kruskal");
        List<WeightedEdge<T>> sorted = new ArrayList<>(edges);
        Collections.sort(sorted);

        DisjointSet<T> ds = new DisjointSet<>(adj.keySet());
        List<WeightedEdge<T>> mst = new ArrayList<>();
        double total = 0;

        for (WeightedEdge<T> e : sorted) {
            if (ds.union(e.from, e.to)) {
                mst.add(e);
                total += e.weight;
            }
        }
        return new MstResult<>(mst, total);
    }

    private void requireVertex(T v) {
        if (!adj.containsKey(v)) {
            throw new NoSuchElementException("Vertex tidak ada: " + v);
        }
    }

    private void requireUndirected(String algorithm) {
        if (directed) {
            throw new IllegalStateException(algorithm + " hanya untuk graf tidak berarah");
        }
    }
}