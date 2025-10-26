package org.example.alg;


import com.google.gson.Gson;
import org.example.alg.KruskalMST;
import org.example.alg.PrimMST;
import org.example.model.Edge;
import org.example.model.Graph;
import org.junit.jupiter.api.Test;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


import static org.junit.jupiter.api.Assertions.*;


public class MSTTest {
    private Graph buildSimple() {
        Graph g = new Graph(Arrays.asList("A","B","C","D","E"));
        g.addEdge("A","B",4);
        g.addEdge("A","C",3);
        g.addEdge("B","C",2);
        g.addEdge("B","D",5);
        g.addEdge("C","D",7);
        g.addEdge("C","E",8);
        g.addEdge("D","E",6);
        return g;
    }


    @Test
    public void testMSTCostEquality() {
        Graph g = buildSimple();
        PrimMST prim = new PrimMST();
        KruskalMST kr = new KruskalMST();
        PrimMST.Result pr = prim.run(g);
        KruskalMST.Result krRes = kr.run(g);
        assertEquals(pr.totalCost, krRes.totalCost, 1e-6);
        assertEquals(g.vertexCount()-1, pr.mstEdges.size());
        assertEquals(g.vertexCount()-1, krRes.mstEdges.size());
    }


    @Test
    public void testDisconnectedGraphHandled() {
        Graph g = new Graph(Arrays.asList("A","B","C","D"));
        g.addEdge("A","B",1);
// C and D isolated
        PrimMST prim = new PrimMST();
        PrimMST.Result pr = prim.run(g);
// If disconnected, Prim will only produce edges connecting reachable component
        assertTrue(pr.mstEdges.size() <= g.vertexCount()-1);
    }
}