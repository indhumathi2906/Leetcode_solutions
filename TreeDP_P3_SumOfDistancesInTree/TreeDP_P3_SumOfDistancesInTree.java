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
            // Shifting root from u to v brings count[v] nodes 1 step closer and (n - count[v]) 1 farther
            ans[v] = ans[u] - count[v] + (n - count[v]);
            preOrder(v, u, n, adj, count, ans);
        }
    }

    /**
     * Approach 2: Iterative Topological + BFS Re-rooting DP (Stack-Overflow Safe for Deep Trees).
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int[] sumOfDistancesIterative(int n, int[][] edges) {
        if (n <= 1) return new int[n];
        List<List<Integer>> adj = buildGraph(n, edges);

        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        int[] order = new int[n];
        int head = 0, tail = 0;
        order[tail++] = 0;

        while (head < tail) {
            int u = order[head++];
            for (int v : adj.get(u)) {
                if (v != parent[u] && v != 0) {
                    parent[v] = u;
                    order[tail++] = v;
                }
            }
        }

        int[] count = new int[n];
        int[] ans = new int[n];
        Arrays.fill(count, 1);
        // Reverse BFS order visits every child strictly before its parent
        for (int i = n - 1; i >= 1; i--) {
            int v = order[i];
            int p = parent[v];
            count[p] += count[v];
            ans[p] += ans[v] + count[v];
        }

        for (int i = 1; i < n; i++) {
            int v = order[i];
            int p = parent[v];
            ans[v] = ans[p] - count[v] + (n - count[v]);
        }
        return ans;
    }

    /**
     * Approach 3: All-Roots BFS Baseline for Small Trees (O(N^2)).
     */
    public int[] sumOfDistancesBFSBaseline(int n, int[][] edges) {
        List<List<Integer>> adj = buildGraph(n, edges);
        int[] ans = new int[n];
        for (int src = 0; src < n; src++) {
            int[] dist = new int[n];
            Arrays.fill(dist, -1);
            Deque<Integer> q = new ArrayDeque<>();
            q.offer(src);
            dist[src] = 0;
            int sum = 0;
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        sum += dist[v];
                        q.offer(v);
                    }
                }
            }
            ans[src] = sum;
        }
        return ans;
    }

    /**
     * Helper: Find tree centroid(s) — node(s) minimizing total distance sum.
     */
    public List<Integer> findMinDistanceRoots(int n, int[][] edges) {
        int[] sums = sumOfDistancesIterative(n, edges);
        int minSum = Integer.MAX_VALUE;
        for (int s : sums) minSum = Math.min(minSum, s);
        List<Integer> centroids = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (sums[i] == minSum) centroids.add(i);
        }
        return centroids;
    }

    public static void main(String[] args) {
        TreeDP_P3_SumOfDistancesInTree solver = new TreeDP_P3_SumOfDistancesInTree();
        int[][] edges = {{0, 1}, {0, 2}, {2, 3}, {2, 4}, {2, 5}};
        System.out.println("Recursive Re-root: "
                + Arrays.toString(solver.sumOfDistancesInTree(6, edges)));
        System.out.println("Iterative Re-root: "
                + Arrays.toString(solver.sumOfDistancesIterative(6, edges)));
        System.out.println("BFS Baseline: "
                + Arrays.toString(solver.sumOfDistancesBFSBaseline(6, edges)));
        System.out.println("Optimal Centroid Roots: "
                + solver.findMinDistanceRoots(6, edges));
    }
}
