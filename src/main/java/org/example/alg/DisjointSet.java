package org.example.alg;


import java.util.HashMap;
import java.util.Map;


public class DisjointSet<T> {
    private final Map<T, T> parent = new HashMap<>();
    private final Map<T, Integer> rank = new HashMap<>();
    private final OperationCounter ops;


    public DisjointSet(OperationCounter ops) { this.ops = ops; }


    public void makeSet(T x) {
        parent.put(x, x);
        rank.put(x, 0);
        ops.inc();
    }


    public T find(T x) {
        ops.inc();
        T p = parent.get(x);
        if (p == null) return null;
        if (!p.equals(x)) {
            T root = find(p);
            parent.put(x, root);
            return root;
        }
        return p;
    }


    public boolean union(T a, T b) {
        ops.inc();
        T ra = find(a);
        T rb = find(b);
        ops.inc();
        if (ra == null || rb == null) return false;
        if (ra.equals(rb)) return false;
        int rka = rank.getOrDefault(ra, 0);
        int rkb = rank.getOrDefault(rb, 0);
        if (rka < rkb) parent.put(ra, rb);
        else if (rka > rkb) parent.put(rb, ra);
        else { parent.put(rb, ra); rank.put(ra, rka + 1); }
        ops.inc();
        return true;
    }
}