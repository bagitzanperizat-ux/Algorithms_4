package graph.scc;
import util.Metrics;
import java.util.*;

public class TarjanSCC {
    private final List<List<Integer>> graph;
    private final Metrics metrics = new Metrics();
    private int time = 0;
    private int sccCount = 0;
    private int[] tin, low, comp;             // времена входа, низкая граница, id компоненты
    private boolean[] onStack;
    private Deque<Integer> stack = new ArrayDeque<>();

    public TarjanSCC(List<List<Integer>> graph) {
        this.graph = graph;
        int n = graph.size();
        tin = new int[n];
        low = new int[n];
        comp = new int[n];
        onStack = new boolean[n];
        Arrays.fill(tin, -1);
        Arrays.fill(comp, -1);
    }

    public int[] run() {
        for (int v = 0; v < graph.size(); v++) {
            if (tin[v] == -1) dfs(v);
        }
        return comp;
    }

    private void dfs(int v) {
        metrics.incrementOps();
        tin[v] = low[v] = time++;
        stack.push(v);
        onStack[v] = true;

        for (int to : graph.get(v)) {
            metrics.incrementOps();
            if (tin[to] == -1) {
                dfs(to);
                low[v] = Math.min(low[v], low[to]);
            } else if (onStack[to]) {
                low[v] = Math.min(low[v], tin[to]);
            }
        }

        if (low[v] == tin[v]) {
            while (true) {
                int u = stack.pop();
                onStack[u] = false;
                comp[u] = sccCount;
                metrics.incrementOps();
                if (u == v) break;
            }
            sccCount++;
        }
    }

    public int getSccCount() {
        return sccCount;

    }
    public long getOperationCount() {
        return metrics.getOperationCount();
    }
}
