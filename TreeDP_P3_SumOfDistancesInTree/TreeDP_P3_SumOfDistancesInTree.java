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

    /**
     * Approach 1: Two-Pass Re-rooting Tree DP.
     * Pass 1 (Post-Order): computes subtree sizes `count[u]` and distance sum at root 0.
     * Pass 2 (Pre-Order): transfers `ans[child] = ans[u] - count[child] + (n - count[child])`.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        if (n <= 1) return new int[n];
        List<List<Integer>> adj = buildGraph(n, edges);
        int[] count = new int[n];
        int[] ans = new int[n];
        Arrays.fill(count, 1);

        postOrder(0, -1, adj, count, ans);
        preOrder(0, -1, n, adj, count, ans);
        return ans;
    }

    private void postOrder(
            int u, int parent, List<List<Integer>> adj, int[] count, int[] ans) {
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            postOrder(v, u, adj, count, ans);
            count[u] += count[v];
            ans[u] += ans[v] + count[v];
        }
    }

    private void preOrder(
            int u, int parent, int n, List<List<Integer>> adj, int[] count, int[] ans) {
        for (int v : adj.get(u)) {
            if (v == parent) continue;
            ans[v] = ans[u] - count[v] + (n - count[v]);
            preOrder(v, u, n, adj, count, ans);
        }
    }
}
