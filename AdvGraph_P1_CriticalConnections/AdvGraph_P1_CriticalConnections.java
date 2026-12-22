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
                // Strict inequality (low[v] > disc[u]) means subtree at v has no back-edge reaching u or above
                if (low[v] > disc[u]) {
                    bridges.add(Arrays.asList(u, v));
                }
            } else {
                // Update low-link via ancestor discovery time, never low[v], on back-edges
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    /**
     * Approach 2: Cycle-Edge Elimination DFS Variant.
     * Tracks DFS tree depth rank[u]; any edge closed in a cycle is discarded, leaving bridges.
     */
    public List<List<Integer>> criticalConnectionsRank(
            int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = buildGraph(n, connections);
        Set<Long> activeEdges = new HashSet<>();
        for (List<Integer> e : connections) {
            int u = Math.min(e.get(0), e.get(1));
            int v = Math.max(e.get(0), e.get(1));
            activeEdges.add((((long) u) << 32) | (v & 0xffffffffL));
        }

        int[] rank = new int[n];
        Arrays.fill(rank, -2);
        dfsRank(0, 0, adj, rank, activeEdges, n);

        List<List<Integer>> res = new ArrayList<>();
        for (long key : activeEdges) {
            res.add(Arrays.asList((int) (key >> 32), (int) key));
        }
        return res;
    }

    private int dfsRank(
            int node,
            int depth,
            List<List<Integer>> adj,
            int[] rank,
            Set<Long> activeEdges,
            int n) {
        if (rank[node] >= 0) return rank[node];
        rank[node] = depth;
        int minBackDepth = n;

        for (int nei : adj.get(node)) {
            if (rank[nei] == depth - 1) continue;
            int minFound = dfsRank(nei, depth + 1, adj, rank, activeEdges, n);
            if (minFound <= depth) {
                int u = Math.min(node, nei);
                int v = Math.max(node, nei);
                activeEdges.remove((((long) u) << 32) | (v & 0xffffffffL));
            }
            minBackDepth = Math.min(minBackDepth, minFound);
        }
        rank[node] = n;
        return minBackDepth;
    }

    /**
     * Approach 3: Find Articulation Points (Cut Vertices) Using Same Tarjan State.
     */
    public List<Integer> findArticulationPoints(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = buildGraph(n, connections);
        int[] disc = new int[n];
        int[] low = new int[n];
        Arrays.fill(disc, -1);
        boolean[] isCut = new boolean[n];
        int[] timer = {0};

        for (int i = 0; i < n; i++) {
            if (disc[i] == -1) dfsArticulation(i, -1, adj, disc, low, timer, isCut);
        }
        List<Integer> cuts = new ArrayList<>();
        for (int i = 0; i < n; i++) if (isCut[i]) cuts.add(i);
        return cuts;
    }

    private void dfsArticulation(
            int u,
            int parent,
            List<List<Integer>> adj,
            int[] disc,
            int[] low,
            int[] timer,
            boolean[] isCut) {
        disc[u] = low[u] = timer[0]++;
        int children = 0;
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            if (disc[v] == -1) {
                children++;
                dfsArticulation(v, u, adj, disc, low, timer, isCut);
                low[u] = Math.min(low[u], low[v]);
                if (parent != -1 && low[v] >= disc[u]) isCut[u] = true;
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
        if (parent == -1 && children > 1) isCut[u] = true;
    }

    /**
     * Helper: Determine if the network is completely 2-edge-connected (zero bridges).
     */
    public boolean isBiconnectedEdges(int n, List<List<Integer>> connections) {
        return criticalConnections(n, connections).isEmpty();
    }

    public static void main(String[] args) {
        AdvGraph_P1_CriticalConnections solver = new AdvGraph_P1_CriticalConnections();
        List<List<Integer>> edges = Arrays.asList(
            Arrays.asList(0, 1), Arrays.asList(1, 2),
            Arrays.asList(2, 0), Arrays.asList(1, 3)
        );
        System.out.println("Tarjan Bridges: " + solver.criticalConnections(4, edges));
        System.out.println("Rank Cycle-Drop Bridges: " + solver.criticalConnectionsRank(4, edges));
        System.out.println("Articulation Points: " + solver.findArticulationPoints(4, edges));
        System.out.println("Is 2-Edge-Connected: " + solver.isBiconnectedEdges(4, edges));
    }
}
