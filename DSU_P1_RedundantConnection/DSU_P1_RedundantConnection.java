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
    }

    public int[] findRedundantConnection(int[][] edges) {
        return new int[0];
    }
}
