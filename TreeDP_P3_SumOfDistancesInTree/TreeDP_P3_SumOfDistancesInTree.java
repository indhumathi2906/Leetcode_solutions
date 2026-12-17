package TreeDP_P3_SumOfDistancesInTree;

import java.util.*;

/**
 * LeetCode 834: Sum of Distances in Tree
 * For an undirected tree of n nodes, return an array answer where answer[i]
 * is the sum of edge distances from node i to all other nodes.
 */
public class TreeDP_P3_SumOfDistancesInTree {

    private List<List<Integer>> buildGraph(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        return adj;
    }

    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        if (n <= 1) return new int[n];
        return new int[n];
    }
}
