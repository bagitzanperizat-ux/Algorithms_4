# Algorithm Assignment 4 

##  Project Structure

algo-assignment-4/
├── data/ → JSON datasets (small, medium, large)
├── src/
│ ├── main/java/algo/ → Main App.java
│ ├── main/java/graph/
│ │ ├── scc/ → TarjanSCC, CondensationBuilder
│ │ ├── topo/ → KahnToposort
│ │ ├── dagsp/ → DagShortestPaths, DagLongestPath
│ ├── main/java/io/ → Dataset, GraphLoader, GraphGenerator
│ ├── main/java/util/ → Metrics
│ └── test/java/ → Unit tests (Tarjan, Topo, DAG-SP)
├── results.csv → Collected runtime and operation metrics
└── pom.xml → Maven dependencies


---

##  1. Data Summary

| Category | Nodes (n) | Description | Variants |
|-----------|------------|-------------|-----------|
| **Small** | 6–10 | Simple cases, 1–2 cycles or DAGs | 3 |
| **Medium** | 10–20 | Mixed graphs, several SCCs | 3 |
| **Large** | 20–50 | Performance and timing tests | 3 |

**Total:** 9 datasets per student  
Each dataset is stored under `/data` as `.json` and generated via `GraphGenerator`.

**Weight model:** `"edge"` — every edge has a numeric weight `w`.

---

## 2. Algorithms Implemented

| Algorithm | Package | Description |
|------------|----------|-------------|
| **TarjanSCC** | `graph.scc` | Finds strongly connected components (SCCs). |
| **CondensationBuilder** | `graph.scc` | Builds condensed DAG from SCCs. |
| **KahnToposort** | `graph.topo` | Performs topological sorting on DAGs. |
| **DagShortestPaths** | `graph.dagsp` | Computes shortest paths in a DAG using topological order. |
| **DagLongestPath** | `graph.dagsp` | Computes the longest (critical) path in a DAG. |
| **Metrics** | `util` | Measures execution time (ns) and operation counts. |

---

## 3. Methodology

1. Load each dataset using `GraphLoader`.
2. Build adjacency list from edges.
3. Run algorithms sequentially:
    - `TarjanSCC` → find SCCs
    - `CondensationBuilder` → create condensed DAG
    - `KahnToposort` → topological sorting of DAG
    - `DagShortestPaths` → shortest distance computation
    - `DagLongestPath` → longest (critical) path computation
4. Measure metrics (execution time, operations).
5. Store results in `results.csv`.

---
## 4. Full Results Table (from `results.csv`)

| id | algorithm name | vertices | total cost | execution_time_ns | operation_count | scc_count |
|----|----------------|-----------|-------------|-------------------|-----------------|------------|
| data/small_1.json | SCC (Tarjan) | 8 |  | 1253500 | 26 | 8 |
| data/small_1.json | Topological sort (Kahn) | 8 |  | 601800 | 18 | 8 |
| data/small_1.json | DAG Shortest (sum distances) | 8 | 34 | 583100 | 7 | 8 |
| data/small_1.json | DAG Longest (critical path) | 8 | 36 | 539200 | 7 | 8 |
| data/small_2.json | SCC (Tarjan) | 8 |  | 21800 | 19 | 8 |
| data/small_2.json | Topological sort (Kahn) | 8 |  | 69400 | 30 | 8 |
| data/small_2.json | DAG Shortest (sum distances) | 8 | 13 | 35300 | 9 | 8 |
| data/small_2.json | DAG Longest (critical path) | 8 | 13 | 19200 | 9 | 8 |
| data/small_3.json | SCC (Tarjan) | 9 |  | 31900 | 36 | 7 |
| data/small_3.json | Topological sort (Kahn) | 9 |  | 19700 | 47 | 7 |
| data/small_3.json | DAG Shortest (sum distances) | 9 | 37 | 23400 | 17 | 7 |
| data/small_3.json | DAG Longest (critical path) | 9 | 65 | 23600 | 17 | 7 |
| data/medium_1.json | SCC (Tarjan) | 15 |  | 29900 | 55 | 6 |
| data/medium_1.json | Topological sort (Kahn) | 15 |  | 16100 | 60 | 6 |
| data/medium_1.json | DAG Shortest (sum distances) | 15 | 134 | 35800 | 38 | 6 |
| data/medium_1.json | DAG Longest (critical path) | 15 | 443 | 32500 | 38 | 6 |
| data/medium_2.json | SCC (Tarjan) | 16 |  | 28600 | 39 | 16 |
| data/medium_2.json | Topological sort (Kahn) | 16 |  | 22500 | 84 | 16 |
| data/medium_2.json | DAG Shortest (sum distances) | 16 | 0 | 21800 | 38 | 16 |
| data/medium_2.json | DAG Longest (critical path) | 16 | 0 | 25200 | 38 | 16 |
| data/medium_3.json | SCC (Tarjan) | 18 |  | 43300 | 76 | 6 |
| data/medium_3.json | Topological sort (Kahn) | 18 |  | 20500 | 97 | 6 |
| data/medium_3.json | DAG Shortest (sum distances) | 18 | 197 | 45600 | 72 | 6 |
| data/medium_3.json | DAG Longest (critical path) | 18 | 782 | 40300 | 72 | 6 |
| data/large_1.json | SCC (Tarjan) | 25 |  | 52300 | 90 | 6 |
| data/large_1.json | Topological sort (Kahn) | 25 |  | 16700 | 109 | 6 |
| data/large_1.json | DAG Shortest (sum distances) | 25 | 458 | 40300 | 111 | 6 |
| data/large_1.json | DAG Longest (critical path) | 25 | 858 | 42200 | 111 | 6 |
| data/large_2.json | SCC (Tarjan) | 35 |  | 187700 | 150 | 6 |
| data/large_2.json | Topological sort (Kahn) | 35 |  | 19300 | 120 | 6 |
| data/large_2.json | DAG Shortest (sum distances) | 35 | 0 | 46800 | 111 | 6 |
| data/large_2.json | DAG Longest (critical path) | 35 | 0 | 443700 | 111 | 6 |
| data/large_3.json | SCC (Tarjan) | 45 |  | 68100 | 131 | 45 |
| data/large_3.json | Topological sort (Kahn) | 45 |  | 73400 | 206 | 45 |
| data/large_3.json | DAG Shortest (sum distances) | 45 | 36 | 57600 | 115 | 45 |
| data/large_3.json | DAG Longest (critical path) | 45 | 36 | 48000 | 115 | 45 |


---

## 5. Algorithm Analysis

### **SCC (Tarjan)**
- Time complexity: `O(V + E)`
- Detects cyclic components using DFS recursion.
- More SCCs → more stack operations → higher execution time.
- Performs well for sparse graphs.

### **Topological Sort (Kahn)**
- Time complexity: `O(V + E)`
- Efficient for DAGs (no cycles).
- Throws exception if a cycle exists (non-DAG).
- Used before shortest/longest path computation.

### **DAG Shortest and Longest Paths**
- Both algorithms use dynamic programming based on topological order.
- Shortest path: relax edges to find minimum distance.
- Longest path: relax edges to find maximum distance (critical path).
- Execution time grows with DAG density and number of edges.

---

## 6. Bottlenecks & Observations

| Algorithm | Main Bottleneck | Sensitivity |
|------------|-----------------|--------------|
| **TarjanSCC** | Recursive DFS stack | High on dense cyclic graphs |
| **KahnToposort** | Queue and indegree updates | Medium |
| **DagShortestPaths** | Edge relaxation | Linear in number of edges |
| **DagLongestPath** | Distance updates | Slower on dense graphs |

---

## 7. Conclusions

 **When to use each algorithm:**

| Algorithm | Best Use Case |
|------------|----------------|
| **TarjanSCC** | Graph decomposition and component detection |
| **KahnToposort** | Task scheduling, dependency resolution |
| **DagShortestPaths** | Route optimization in acyclic networks |
| **DagLongestPath** | Critical path analysis (project planning) |
 
**Practical recommendations:**
- Always start with Tarjan to simplify cyclic graphs into DAGs.
- Apply DAG algorithms on condensed graphs only.
- For large dense graphs, iterative algorithms scale better than recursive ones.
- Record operation counts to identify performance bottlenecks.

---

## 8. Testing

JUnit 5 tests are provided for:
- Single SCC detection
- Two separate components
- Topological order correctness
- DAG shortest and longest path verification
