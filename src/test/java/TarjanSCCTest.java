
import graph.scc.TarjanSCC;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Tarjan's Strongly Connected Components algorithm.
 */
public class TarjanSCCTest {

    @Test
    void testSingleSCC() {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < 3; i++) g.add(new ArrayList<>());
        g.get(0).add(1);
        g.get(1).add(2);
        g.get(2).add(0);  // cycle 0→1→2→0

        TarjanSCC t = new TarjanSCC(g);
        int[] comp = t.run();

        assertEquals(1, t.getSccCount(), "Should detect 1 SCC");
        for (int i = 0; i < 3; i++) assertEquals(comp[0], comp[i]);
    }

    @Test
    void testTwoComponents() {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < 4; i++) g.add(new ArrayList<>());
        g.get(0).add(1);
        g.get(1).add(0);  // SCC #1
        g.get(2).add(3);  // no cycle (SCC #2 and #3)

        TarjanSCC t = new TarjanSCC(g);
        t.run();
        assertEquals(3, t.getSccCount(), "Should detect 3 SCCs");
    }
}