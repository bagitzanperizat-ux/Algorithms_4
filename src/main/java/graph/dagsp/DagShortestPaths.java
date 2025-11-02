package graph.dagsp;
import util.Metrics;
import java.util.*;

public class DagShortestPaths {
    private static final Metrics metrics = new Metrics();
    public static double[] shortestPath(List<List<int[]>> dag, int source) {
        int n = dag.size();
        double[] dist = new double[n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        dist[source] = 0.0;

        // Compute topological order
        List<Integer> order = topologicalSort(dag);

        for (int u : order) {
            if (dist[u] != Double.POSITIVE_INFINITY) {
                for (int[] edge : dag.get(u)) {
                    metrics.incrementOps();
                    int v = edge[0];
                    double w = edge[1];
                    if (dist[v] > dist[u] + w) {
                        dist[v] = dist[u] + w;
                    }
                }
            }
        }

        return dist;
    }

    private static List<Integer> topologicalSort(List<List<int[]>> dag) {
        int n = dag.size();
        boolean[] visited = new boolean[n];
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i]) dfs(i, dag, visited, order);
        }
        Collections.reverse(order);
        return order;
    }

    private static void dfs(int u, List<List<int[]>> dag, boolean[] visited, List<Integer> order) {
        visited[u] = true;
        for (int[] edge : dag.get(u)) {
            if (!visited[edge[0]]) dfs(edge[0], dag, visited, order);
        }
        order.add(u);
    }
    public static long getOperationCount() {
        return metrics.getOperationCount();
    }
}
