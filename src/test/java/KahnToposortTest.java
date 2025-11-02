import graph.topo.KahnToposort;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Kahn's Topological Sort algorithm.
 */
public class KahnToposortTest {

    @Test
    void testSimpleDAG() {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < 4; i++) g.add(new ArrayList<>());
        g.get(0).add(1);
        g.get(0).add(2);
        g.get(1).add(3);
        g.get(2).add(3);

        List<Integer> order = KahnToposort.sort(g);
        assertEquals(4, order.size(), "All vertices must be in the order");
        // vertex 0 must come before 3
        assertTrue(order.indexOf(0) < order.indexOf(3));
    }

    @Test
    void testIndependentVertices() {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < 3; i++) g.add(new ArrayList<>());
        // no edges

        List<Integer> order = KahnToposort.sort(g);
        assertEquals(3, order.size(), "All isolated vertices should appear");
    }
}
