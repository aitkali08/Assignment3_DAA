# Assignment 3 — MST (Prim & Kruskal)


This project implements Prim's and Kruskal's algorithms in Java, measures performance metrics and produces JSON output.


## How to run


1. Install JDK 11+ and Maven.
2. Place `input.json` in the project root (sample is included).
3. Build & test:


```bash
mvn clean test
mvn package
```


4. Run program (reads `input.json` and writes `output.json`):


```bash
java -jar target/assignment3-mst-1.0-SNAPSHOT.jar input.json output.json
```


## What is included
- Implementations: `PrimMST`, `KruskalMST`, `Graph`, `Edge`, `DisjointSet`.
- Automated tests using JUnit in `src/test/java`.
- Sample `input.json` and expected `output.json`.


## Report

---


# End of project file list