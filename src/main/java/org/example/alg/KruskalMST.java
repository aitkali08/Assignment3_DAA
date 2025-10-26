package org.example.alg;


import org.example.model.Edge;
import org.example.model.Graph;


import java.util.*;


public class KruskalMST {
    private final OperationCounter ops = new OperationCounter();


    public static class Result {
        public final List<Edge> mstEdges;
        public final double totalCost;
        public final long operations;
        public final double timeMs;


        public Result(List<Edge> mstEdges, double totalCost, long operations, double timeMs) {
            this.mstEdges = mstEdges;
            this.totalCost = totalCost;
            this.operations = operations;
            this.timeMs = timeMs;
        }
    }


    public Result run(Graph graph) {
        ops.reset();
        long t0 = System.nanoTime();


        List<Edge> edges = new ArrayList<>(graph.getEdges());

        edges.sort(Comparator.naturalOrder());
        ops.add(edges.size());


        DisjointSet<String> ds = new DisjointSet<>(ops);
        for (String v : graph.getNodes()) ds.makeSet(v);


        List<Edge> result = new ArrayList<>();
        for (Edge e : edges) {
            if (result.size() >= graph.vertexCount() - 1) break;

            String a = e.from;
            String b = e.to;
            if (!ds.find(a).equals(ds.find(b))) {
                boolean united = ds.union(a, b);
                ops.inc();
                if (united) {
                    result.add(e);
                    ops.inc();
                }
            } else {
                ops.inc();
            }
        }


        long t1 = System.nanoTime();
        double timeMs = (t1 - t0) / 1_000_000.0;
        double total = result.stream().mapToDouble(x -> x.weight).sum();
        return new Result(result, total, ops.get(), timeMs);
    }
}