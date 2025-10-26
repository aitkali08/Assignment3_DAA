package org.example;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.example.alg.KruskalMST;
import org.example.alg.PrimMST;
import org.example.io.IOModels;
import org.example.model.Edge;
import org.example.model.Graph;


import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) throws Exception {
        String inputPath = args.length > 0 ? args[0] : "input.json";
        String outputPath = args.length > 1 ? args[1] : "output.json";


        String raw = new String(Files.readAllBytes(Paths.get(inputPath)));
        Gson gson = new Gson();
        IOModels.AllGraphs all = gson.fromJson(raw, IOModels.AllGraphs.class);


        List<IOModels.GraphResult> results = new ArrayList<>();
        for (IOModels.InputGraph ig : all.graphs) {
            Graph g = new Graph(ig.nodes);
            for (IOModels.InputEdge ie : ig.edges) {
                g.addEdge(ie.from, ie.to, ie.weight);
            }



            PrimMST prim = new PrimMST();
            PrimMST.Result pr = prim.run(g);
            List<IOModels.OutEdge> primEdges = pr.mstEdges.stream()
                    .map(e -> new IOModels.OutEdge(e.from, e.to, e.weight)).collect(Collectors.toList());
            IOModels.AlgorithmResult primRes = new IOModels.AlgorithmResult(primEdges, pr.totalCost, pr.operations, pr.timeMs);



            KruskalMST kr = new KruskalMST();
            KruskalMST.Result krResInternal = kr.run(g);
            List<IOModels.OutEdge> krEdges = krResInternal.mstEdges.stream()
                    .map(e -> new IOModels.OutEdge(e.from, e.to, e.weight)).collect(Collectors.toList());
            IOModels.AlgorithmResult krRes = new IOModels.AlgorithmResult(krEdges, krResInternal.totalCost, krResInternal.operations, krResInternal.timeMs);


            IOModels.InputStats stats = new IOModels.InputStats(g.vertexCount(), g.edgeCount());
            IOModels.GraphResult gr = new IOModels.GraphResult(ig.id, stats, primRes, krRes);
            results.add(gr);
        }


        IOModels.AllResults out = new IOModels.AllResults(results);
        Gson pretty = new GsonBuilder().setPrettyPrinting().create();
        try (Writer w = new FileWriter(outputPath)) {
            pretty.toJson(out, w);
        }
        System.out.println("Wrote results to " + outputPath);
    }
}