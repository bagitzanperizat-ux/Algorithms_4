package io;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;


public class GraphGenerator {

    private static final Random rand = new Random();
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // Generates a random directed weighted graph
    public static void generate(String filename, int n, int edges, boolean cyclic) throws IOException {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("directed", true);
        data.put("n", n);
        data.put("source", 0);
        data.put("weight_model", "edge");

        List<Map<String, Object>> edgeList = new ArrayList<>();

        for (int i = 0; i < edges; i++) {
            int u = rand.nextInt(n);
            int v = rand.nextInt(n);

            // avoid self-loops
            while (v == u) v = rand.nextInt(n);

            // make acyclic graph if needed
            if (!cyclic && v < u) continue;

            double w = 1 + rand.nextInt(9);
            Map<String, Object> e = new LinkedHashMap<>();
            e.put("u", u);
            e.put("v", v);
            e.put("w", w);
            edgeList.add(e);
        }

        data.put("edges", edgeList);

        try (FileWriter writer = new FileWriter("data/" + filename)) {
            gson.toJson(data, writer);
        }

        System.out.println("Created: " + filename + " (" + n + " vertices, " + edgeList.size() + " edges)");
    }

    public static void main(String[] args) throws IOException {
        new java.io.File("data").mkdirs();

        //SMALL (6–10 nodes)
        generate("small_1.json", 8, 10, true);   // few cycles
        generate("small_2.json", 8, 9, false);   // DAG
        generate("small_3.json", 9, 18, true);   // dense cyclic

        //  MEDIUM (10–20 nodes)
        generate("medium_1.json", 15, 25, true); // several SCCs
        generate("medium_2.json", 16, 18, false); // sparse DAG
        generate("medium_3.json", 18, 40, true); // dense cyclic

        // LARGE (20–50 nodes)
        generate("large_1.json", 25, 40, true);  // sparse cyclic
        generate("large_2.json", 35, 80, true);  // dense cyclic
        generate("large_3.json", 45, 70, false); // large DAG
    }
}
