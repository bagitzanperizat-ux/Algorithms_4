package graph.topo;

import util.Metrics;
import java.util.*;

public class KahnToposort {

    private static final Metrics metrics = new Metrics();

    // основной метод
    public static List<Integer> sort(List<List<Integer>> dag) {
        int n = dag.size();
        int[] indeg = new int[n];
        for (int u = 0; u < n; u++)
            for (int v : dag.get(u)) indeg[v]++;
         metrics.incrementOps();

        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.add(i);

        List<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.remove();
            res.add(u);
            metrics.incrementOps();
            for (int v : dag.get(u)) {
                indeg[v]--;
                metrics.incrementOps();
                if (indeg[v] == 0) q.add(v);
            }
        }
        if (res.size() != n) throw new IllegalStateException("Graph is not a DAG");
        return res;
    }


    public static List<Integer> order(List<List<Integer>> dag) {
        return sort(dag);
    }
    public static long getOperationCount() {
        return metrics.getOperationCount();
    }
}
