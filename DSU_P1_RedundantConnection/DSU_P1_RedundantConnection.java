package DSU_P1_RedundantConnection;

import java.util.*;

/**
 * LeetCode 684: Redundant Connection
 * Given an undirected graph formed by adding one extra edge to a tree of N nodes,
 * return the last edge that can be removed so the remaining graph is a tree.
 */
public class DSU_P1_RedundantConnection {

    private static class DisjointSet {
        private final int[] parent;
        private final int[] rank;

        DisjointSet(int n) {
            this.parent = new int[n + 1];
            this.rank = new int[n + 1];
            for (int i = 0; i <= n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            // Both endpoints already share a root, so this edge closes a cycle
            if (ra == rb) return false;
            if (rank[ra] < rank[rb]) {
                parent[ra] = rb;
            } else if (rank[ra] > rank[rb]) {
                parent[rb] = ra;
            } else {
                parent[rb] = ra;
                rank[ra]++;
            }
            return true;
        }
    }

    /**
     * Approach 1: Disjoint Set Union (Path Compression + Union by Rank).
     * Time Complexity: O(N * alpha(N)), Space Complexity: O(N).
     */
    public int[] findRedundantConnection(int[][] edges) {
        DisjointSet dsu = new DisjointSet(edges.length);
        for (int[] edge : edges) {
            if (!dsu.union(edge[0], edge[1])) {
                return edge;
            }
        }
        return new int[0];
    }

    /**
     * Approach 2: Incremental DFS Cycle Check.
     * Before adding edge (u, v), test if u can already reach v.
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int[] findRedundantConnectionDFS(int[][] edges) {
        int n = edges.length;
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());

        for (int[] edge : edges) {
            boolean[] visited = new boolean[n + 1];
            if (!graph.get(edge[0]).isEmpty() && !graph.get(edge[1]).isEmpty()
                    && canReach(graph, edge[0], edge[1], visited)) {
                return edge;
            }
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        return new int[0];
    }

    private boolean canReach(List<List<Integer>> graph, int src, int dst, boolean[] visited) {
        if (src == dst) return true;
        visited[src] = true;
        for (int next : graph.get(src)) {
            if (!visited[next] && canReach(graph, next, dst, visited)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Approach 3: Iterative Kahn's Degree-1 Leaf Peeling.
     * Nodes remaining with degree >= 2 form the single cycle.
     */
    public int[] findRedundantConnectionLeafPeel(int[][] edges) {
        int n = edges.length;
        int[] degree = new int[n + 1];
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
            degree[e[0]]++;
            degree[e[1]]++;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            if (degree[i] == 1) queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int leaf = queue.poll();
            for (int nei : adj.get(leaf)) {
                if (--degree[nei] == 1) {
                    queue.offer(nei);
                }
            }
        }

        for (int i = edges.length - 1; i >= 0; i--) {
            int u = edges[i][0];
            int v = edges[i][1];
            // Walk edges backward to return the latest cycle edge in input order
            if (degree[u] >= 2 && degree[v] >= 2) {
                return edges[i];
            }
        }
        return new int[0];
    }

    /**
     * Helper: Count total connected components given N nodes and an edge list.
     */
    public int countComponents(int n, int[][] edges) {
        DisjointSet dsu = new DisjointSet(n);
        int components = n;
        for (int[] e : edges) {
            if (dsu.union(e[0], e[1])) {
                components--;
            }
        }
        return components;
    }

    public static void main(String[] args) {
        DSU_P1_RedundantConnection solver = new DSU_P1_RedundantConnection();
        int[][] edges1 = {{1, 2}, {1, 3}, {2, 3}};
        int[][] edges2 = {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}};
        System.out.println("DSU Case 1: " + Arrays.toString(solver.findRedundantConnection(edges1)));
        System.out.println("DFS Case 2: " + Arrays.toString(solver.findRedundantConnectionDFS(edges2)));
        System.out.println("Leaf Peel Case 2: "
                + Arrays.toString(solver.findRedundantConnectionLeafPeel(edges2)));
        System.out.println("Components after Case 2: " + solver.countComponents(5, edges2));
    }
}
