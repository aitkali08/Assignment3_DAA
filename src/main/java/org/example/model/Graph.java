package org.example.model;


import java.util.*;


public class Graph {
    private final Map<String, List<Edge>> adj = new HashMap<>();
    private final Set<Edge> edges = new HashSet<>();


    public Graph(Collection<String> nodes) {
        for (String n : nodes) adj.put(n, new ArrayList<>());
    }


    public void addEdge(String from, String to, double weight) {
        if (!adj.containsKey(from) || !adj.containsKey(to))
            throw new IllegalArgumentException("Unknown node in edge: " + from + ", " + to);
        Edge e = new Edge(from, to, weight);
        adj.get(from).add(e);
        adj.get(to).add(new Edge(to, from, weight));
        String a = from.compareTo(to) <= 0 ? from : to;
        String b = from.compareTo(to) <= 0 ? to : from;
        edges.add(new Edge(a, b, weight));
    }


    public Collection<String> getNodes() { return adj.keySet(); }
    public List<Edge> getAdj(String node) { return adj.getOrDefault(node, Collections.emptyList()); }
    public Set<Edge> getEdges() { return edges; }
    public int vertexCount() { return adj.size(); }
    public int edgeCount() { return edges.size(); }
}