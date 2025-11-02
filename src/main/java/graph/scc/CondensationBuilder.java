package graph.scc;

import java.util.*;

public class CondensationBuilder {
    //  DAG
    public static List<List<Integer>> buildDAG(List<List<Integer>> graph, int[] comp, int compCount) {
        List<Set<Integer>> temp = new ArrayList<>();
        for (int i = 0; i < compCount; i++) temp.add(new HashSet<>());

        for (int u = 0; u < graph.size(); u++) {
            for (int v : graph.get(u)) {
                int cu = comp[u];
                int cv = comp[v];
                if (cu != cv) {
                    temp.get(cu).add(cv); // создаём ребро между компонентами
                }
            }
        }


        List<List<Integer>> dag = new ArrayList<>();
        for (int i = 0; i < compCount; i++) {
            dag.add(new ArrayList<>(temp.get(i)));
        }

        return dag;
    }


    public static List<List<Integer>> componentsVertices(int[] comp, int compCount) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < compCount; i++) res.add(new ArrayList<>());
        for (int v = 0; v < comp.length; v++) {
            res.get(comp[v]).add(v);
        }
        return res;
    }
}
