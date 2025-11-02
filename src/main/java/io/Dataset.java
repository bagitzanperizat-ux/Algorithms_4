package io;

import java.util.List;

public class Dataset {
    public boolean directed;
    public int n;                // vertex
    public List<Edge> edges;
    public Integer source;
    public String weight_model;

    public static class Edge {
        public int u, v;
        public double w;         // вес edges
    }
}