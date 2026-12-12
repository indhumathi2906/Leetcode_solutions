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
}
