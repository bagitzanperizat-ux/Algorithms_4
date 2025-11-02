package algo;

import graph.scc.TarjanSCC;
import graph.scc.CondensationBuilder;
import graph.topo.KahnToposort;
import graph.dagsp.DagShortestPaths;
import graph.dagsp.DagLongestPath;
import io.Dataset;
import io.GraphLoader;
import util.Metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class App {

    private static List<List<Integer>> buildAdj(List<Dataset.Edge> edges, int n) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (Dataset.Edge e : edges) g.get(e.u).add(e.v);
        return g;
    }

    private static List<List<int[]>> buildWeightedAdj(List<Dataset.Edge> edges, int n) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (Dataset.Edge e : edges) g.get(e.u).add(new int[]{e.v, (int) e.w});
        return g;
    }

    public static void main(String[] args) throws IOException {
        String[] files = {
                "data/small_1.json",
                "data/small_2.json",
                "data/small_3.json",
                "data/medium_1.json",
                "data/medium_2.json",
                "data/medium_3.json",
                "data/large_1.json",
                "data/large_2.json",
                "data/large_3.json"
        };

        FileWriter csv = new FileWriter("results.csv");
        csv.write("id,algorithm name,vertices,total cost,execution_time_ns,operation_count,scc_count\n");

        Metrics metrics = new Metrics();

        for (String file : files) {
            System.out.println("\n Processing: " + file);
            Dataset dataset = GraphLoader.load(file);

            List<List<Integer>> g = buildAdj(dataset.edges, dataset.n);
            List<List<int[]>> weighted = buildWeightedAdj(dataset.edges, dataset.n);

            //  TARJAN SCC
            metrics.reset();
            metrics.startTimer();
            TarjanSCC scc = new TarjanSCC(g);
            int[] comp = scc.run();
            metrics.stopTimer();
            long timeSCC = metrics.getTimeNs();
            int sccCount = scc.getSccCount();

            csv.write(String.format("%s,SCC (Tarjan),%d,,%d,%d,%d\n",
                    file, dataset.n, timeSCC, scc.getOperationCount(), sccCount));

            //  BUILD DAG USING CONDENSATION (no cycles now)
            List<List<Integer>> dag = CondensationBuilder.buildDAG(g, comp, sccCount);

            // KAHN TOPOLOGICAL SORT
            metrics.reset();
            metrics.startTimer();
            List<Integer> order = KahnToposort.sort(dag);
            metrics.stopTimer();
            long timeTopo = metrics.getTimeNs();

            csv.write(String.format("%s,Topological sort (Kahn),%d,,%d,%d,%d\n",
                    file, dataset.n, timeTopo, KahnToposort.getOperationCount(), sccCount));

            //  DAG SHORTEST PATH
            metrics.reset();
            metrics.startTimer();
            double[] shortest = DagShortestPaths.shortestPath(weighted, 0);
            metrics.stopTimer();
            long timeShort = metrics.getTimeNs();

            double totalShort = Arrays.stream(shortest)
                    .filter(d -> d != Double.POSITIVE_INFINITY)
                    .sum();

            csv.write(String.format("%s,DAG Shortest (sum distances),%d,%.2f,%d,%d,%d\n",
                    file, dataset.n, totalShort, timeShort, DagShortestPaths.getOperationCount(), sccCount));

            // DAG LONGEST PATH
            metrics.reset();
            metrics.startTimer();
            double[] longest = DagLongestPath.longestPath(weighted, 0);
            metrics.stopTimer();
            long timeLong = metrics.getTimeNs();

            double totalLong = Arrays.stream(longest)
                    .filter(d -> d != Double.NEGATIVE_INFINITY)
                    .sum();

            csv.write(String.format("%s,DAG Longest (critical path),%d,%.2f,%d,%d,%d\n",
                    file, dataset.n, totalLong, timeLong, DagLongestPath.getOperationCount(), sccCount));
        }

        csv.close();
        System.out.println("\nResults saved to results.csv");
    }
}
