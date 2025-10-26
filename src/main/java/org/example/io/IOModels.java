package org.example.io;


import org.example.model.Edge;
import java.util.List;


public class IOModels {
    public static class InputEdge { public String from; public String to; public double weight; }
    public static class InputGraph { public int id; public List<String> nodes; public List<InputEdge> edges; }
    public static class AllGraphs { public List<InputGraph> graphs; }


    public static class OutEdge { public String from; public String to; public double weight; public OutEdge(String f, String t, double w){from=f;to=t;weight=w;} }
    public static class AlgorithmResult {
        public List<OutEdge> mst_edges; public double total_cost; public long operations_count; public double execution_time_ms;
        public AlgorithmResult(List<OutEdge> e, double c, long ops, double t){mst_edges=e; total_cost=c; operations_count=ops; execution_time_ms=t;}
    }
    public static class GraphResult {
        public int graph_id; public InputStats input_stats; public AlgorithmResult prim; public AlgorithmResult kruskal;
        public GraphResult(int id, InputStats s, AlgorithmResult p, AlgorithmResult k){graph_id=id; input_stats=s; prim=p; kruskal=k;}
    }
    public static class InputStats { public int vertices; public int edges; public InputStats(int v,int e){vertices=v;edges=e;} }
    public static class AllResults { public List<GraphResult> results; public AllResults(List<GraphResult> r){results=r;} }
}