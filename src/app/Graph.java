package app;

import java.util.*;

class Graph {
    private final Map<Integer, Set<Integer>> adj = new LinkedHashMap<>();
    private final boolean directed;

    public Graph(boolean directed) {
        this.directed = directed;
    }

    public void addVertex(int vertex) {
        adj.putIfAbsent(vertex, new LinkedHashSet<>());
    }

    public void addEdge(int source, int destination) {
        addVertex(source);
        addVertex(destination);
        adj.get(source).add(destination);
        if (!directed) {
            adj.get(destination).add(source);
        }
    }

    public void removeVertex(int vertex) {
        if (!adj.containsKey(vertex)) return;
        // Remove 'vertex' from every neighbor adjacency set
        for (Integer v : new ArrayList<>(adj.keySet())) {
            adj.get(v).remove(vertex);
        }
        // Finally remove the vertex itself
        adj.remove(vertex);
    }

    public void removeEdge(int source, int destination) {
        if (adj.containsKey(source)) {
            adj.get(source).remove(destination);
        }
        if (!directed && adj.containsKey(destination)) {
            adj.get(destination).remove(source);
        }
    }

    public boolean hasVertex(int vertex) {
        return adj.containsKey(vertex);
    }

    public boolean hasEdge(int source, int destination) {
        if (!adj.containsKey(source)) return false;
        return adj.get(source).contains(destination);
    }

    public Set<Integer> neighbors(int vertex) {
        return adj.containsKey(vertex) ? Collections.unmodifiableSet(adj.get(vertex))
                : Collections.emptySet();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(directed ? "DirectedGraph" : "UndirectedGraph");
        sb.append(" {\n");
        for (var e : adj.entrySet()) {
            sb.append("  ").append(e.getKey()).append(" -> ").append(e.getValue()).append('\n');
        }
        sb.append('}');
        return sb.toString();
    }
}
