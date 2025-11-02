import graph.dagsp.DagShortestPaths;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for shortest path algorithm on DAG.
 */
public class DagShortestPathTest {

    @Test
    void testSmallDAG() {
        List<List<int[]>> dag = new ArrayList<>();
        for (int i = 0; i < 4; i++) dag.add(new ArrayList<>());

        // edges: {to, weight}
        dag.get(0).add(new int[]{1, 5});
        dag.get(0).add(new int[]{2, 2});
        dag.get(1).add(new int[]{3, 1});
        dag.get(2).add(new int[]{3, 6});

        double[] dist = DagShortestPaths.shortestPath(dag, 0);

        assertEquals(0.0, dist[0]);
        assertEquals(5.0, dist[1]);
        assertEquals(2.0, dist[2]);
        assertEquals(6.0, dist[3]); // path 0→1→3 = 6 shorter than 0→2→3 = 8
    }

    @Test
    void testDisconnectedVertex() {
        List<List<int[]>> dag = new ArrayList<>();
        for (int i = 0; i < 3; i++) dag.add(new ArrayList<>());
        dag.get(0).add(new int[]{1, 4}); // vertex 2 is isolated

        double[] dist = DagShortestPaths.shortestPath(dag, 0);
        assertEquals(Double.POSITIVE_INFINITY, dist[2], "Isolated vertex must remain unreachable");
    }
}
