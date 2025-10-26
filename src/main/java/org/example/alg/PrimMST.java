package org.example.alg;


import org.example.model.Edge;
import org.example.model.Graph;


import java.util.*;


public class PrimMST {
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


        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingDouble(e -> e.weight));
        List<Edge> result = new ArrayList<>();



        Iterator<String> it = graph.getNodes().iterator();
        if (!it.hasNext()) return new Result(result, 0, ops.get(), 0);
        String start = it.next();
        visited.add(start);
        ops.inc();
        for (Edge e : graph.getAdj(start)) {
            pq.offer(e);
            ops.inc();
        }


        while (!pq.isEmpty() && result.size() < graph.vertexCount() - 1) {
            Edge e = pq.poll();
            ops.inc();
            if (visited.contains(e.to)) {
                ops.inc();
                continue;
            }

            result.add(e);
            ops.inc();
            visited.add(e.to);
            ops.inc();
            for (Edge nxt : graph.getAdj(e.to)) {
                if (!visited.contains(nxt.to)) {
                    pq.offer(nxt);
                    ops.inc();
                } else {
                    ops.inc(); 
                }
            }
        }


        long t1 = System.nanoTime();
        double timeMs = (t1 - t0) / 1_000_000.0;
        double total = result.stream().mapToDouble(x -> x.weight).sum();
        return new Result(result, total, ops.get(), timeMs);
    }
}