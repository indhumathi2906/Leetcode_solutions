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

    /**
     * Approach 1: Tarjan's Bridge-Finding DFS Using Discovery & Low-Link Timestamps.
     * Edge (u, v) is a bridge iff low[v] > disc[u].
     * Time Complexity: O(V + E), Space Complexity: O(V + E).
     */
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> bridges = new ArrayList<>();
        if (n <= 1 || connections == null || connections.isEmpty()) return bridges;

        List<List<Integer>> adj = buildGraph(n, connections);
        int[] disc = new int[n];
        int[] low = new int[n];
        Arrays.fill(disc, -1);
        int[] timer = {0};

        for (int i = 0; i < n; i++) {
            if (disc[i] == -1) {
                dfsTarjan(i, -1, adj, disc, low, timer, bridges);
            }
        }
        return bridges;
    }

    private void dfsTarjan(
            int u,
            int parent,
            List<List<Integer>> adj,
            int[] disc,
            int[] low,
            int[] timer,
            List<List<Integer>> bridges) {
        disc[u] = low[u] = timer[0]++;
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            if (disc[v] == -1) {
                dfsTarjan(v, u, adj, disc, low, timer, bridges);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > disc[u]) {
                    bridges.add(Arrays.asList(u, v));
                }
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }
}
