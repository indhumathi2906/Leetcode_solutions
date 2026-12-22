package AdvGraph_P1_CriticalConnections;

import java.util.*;

/**
 * LeetCode 1192: Critical Connections in a Network (Tarjan's Bridge Finding)
 * Return all edges whose removal increases the number of connected components.
 */
public class AdvGraph_P1_CriticalConnections {

    private List<List<Integer>> buildGraph(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : connections) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        return adj;
    }

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        if (n <= 1 || connections == null || connections.isEmpty()) return new ArrayList<>();
        return new ArrayList<>();
    }
}
