package org.example.alg;


public class OperationCounter {
    private long count = 0;
    public void add(long v) { count += v; }
    public void inc() { count++; }
    public long get() { return count; }
    public void reset() { count = 0; }
}