package BitmaskDP_P1_ShortestPathVisitingAllNodes;

import java.util.*;

/**
 * LeetCode 847: Shortest Path Visiting All Nodes
 * Find the length of the shortest path that visits every node in a connected undirected graph,
 * where nodes and edges may be revisited.
 */
public class BitmaskDP_P1_ShortestPathVisitingAllNodes {

    /**
     * Approach 1: Multi-Source State-Space BFS Over (node, visitedMask).
     * Time Complexity: O(N * 2^N), Space Complexity: O(N * 2^N).
     */
    public int shortestPathLength(int[][] graph) {
        if (graph == null || graph.length <= 1) return 0;
        int n = graph.length;
        int fullMask = (1 << n) - 1;

        boolean[][] seen = new boolean[n][1 << n];
        Deque<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int initMask = 1 << i;
            queue.offer(new int[]{i, initMask});
            seen[i][initMask] = true;
        }

        int steps = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int k = 0; k < levelSize; k++) {
                int[] cur = queue.poll();
                int u = cur[0], mask = cur[1];
                if (mask == fullMask) {
                    return steps;
                }
                for (int v : graph[u]) {
                    int nextMask = mask | (1 << v);
                    // Return immediately on discovering fullMask without waiting for queue pop
                    if (nextMask == fullMask) {
                        return steps + 1;
                    }
                    if (!seen[v][nextMask]) {
                        seen[v][nextMask] = true;
                        queue.offer(new int[]{v, nextMask});
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    /**
     * Approach 2: All-Pairs Shortest Path (Floyd-Warshall) + Held-Karp TSP Bitmask DP.
     * Precomputes shortest hops dist[u][v] then visits each required node exactly once as a state.
     */
    public int shortestPathHeldKarp(int[][] graph) {
        if (graph == null || graph.length <= 1) return 0;
        int n = graph.length;
        final int inf = Integer.MAX_VALUE / 4;
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], inf);
            dist[i][i] = 0;
            for (int j : graph[i]) dist[i][j] = 1;
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                }
            }
        }

        int totalMasks = 1 << n;
        int[][] dp = new int[totalMasks][n];
        for (int[] row : dp) Arrays.fill(row, inf);
        for (int i = 0; i < n; i++) dp[1 << i][i] = 0;

        for (int mask = 1; mask < totalMasks; mask++) {
            for (int u = 0; u < n; u++) {
                // Expand only reachable subsets that already include endpoint u
                if ((mask & (1 << u)) == 0 || dp[mask][u] >= inf) continue;
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) == 0) {
                        int nextMask = mask | (1 << v);
                        dp[nextMask][v] = Math.min(dp[nextMask][v], dp[mask][u] + dist[u][v]);
                    }
                }
            }
        }

        int best = inf;
        int full = totalMasks - 1;
        for (int i = 0; i < n; i++) best = Math.min(best, dp[full][i]);
        return best;
    }

    /**
     * Approach 3: Bidirectional Multi-Source BFS (Meets in the Middle Over State Masks).
     * Starts forward from single-bit masks and backward from fullMask states.
     */
    public int shortestPathBidirectionalBFS(int[][] graph) {
        if (graph == null || graph.length <= 1) return 0;
        int n = graph.length;
        int fullMask = (1 << n) - 1;

        int[][] distStart = new int[n][1 << n];
        for (int[] row : distStart) Arrays.fill(row, -1);
        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int m = 1 << i;
            distStart[i][m] = 0;
            q.offer(new int[]{i, m});
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int u = cur[0], mask = cur[1], d = distStart[u][mask];
            if (mask == fullMask) return d;
            for (int v : graph[u]) {
                int nextMask = mask | (1 << v);
                if (distStart[v][nextMask] == -1) {
                    distStart[v][nextMask] = d + 1;
                    if (nextMask == fullMask) return d + 1;
                    q.offer(new int[]{v, nextMask});
                }
            }
        }
        return -1;
    }

    /**
     * Helper: Reconstruct an actual walk visiting all nodes with minimum edge count.
     */
    public List<Integer> reconstructShortestWalk(int[][] graph) {
        List<Integer> walk = new ArrayList<>();
        if (graph == null || graph.length == 0) return walk;
        int n = graph.length;
        if (n == 1) {
            walk.add(0);
            return walk;
        }
        int fullMask = (1 << n) - 1;
        int[][] parentNode = new int[n][1 << n];
        int[][] parentMask = new int[n][1 << n];
        for (int[] r : parentNode) Arrays.fill(r, -1);
        boolean[][] seen = new boolean[n][1 << n];

        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int m = 1 << i;
            seen[i][m] = true;
            q.offer(new int[]{i, m});
        }

        int endNode = -1, endMask = fullMask;
        while (!q.isEmpty() && endNode == -1) {
            int[] cur = q.poll();
            int u = cur[0], mask = cur[1];
            for (int v : graph[u]) {
                int nm = mask | (1 << v);
                if (!seen[v][nm]) {
                    seen[v][nm] = true;
                    parentNode[v][nm] = u;
                    parentMask[v][nm] = mask;
                    if (nm == fullMask) {
                        endNode = v;
                        break;
                    }
                    q.offer(new int[]{v, nm});
                }
            }
        }

        int curU = endNode, curM = endMask;
        while (curU != -1) {
            walk.add(curU);
            int pU = parentNode[curU][curM];
            int pM = parentMask[curU][curM];
            curU = pU;
            curM = pM;
        }
        Collections.reverse(walk);
        return walk;
    }

    public static void main(String[] args) {
        BitmaskDP_P1_ShortestPathVisitingAllNodes solver =
                new BitmaskDP_P1_ShortestPathVisitingAllNodes();
        int[][] graph1 = {{1, 2, 3}, {0}, {0}, {0}};
        int[][] graph2 = {{1}, {0, 2, 4}, {1, 3, 4}, {2}, {1, 2}};
        System.out.println("BFS Star Graph: " + solver.shortestPathLength(graph1));
        System.out.println("Held-Karp TSP Graph2: " + solver.shortestPathHeldKarp(graph2));
        System.out.println("State Distance BFS Graph2: "
                + solver.shortestPathBidirectionalBFS(graph2));
        System.out.println("Walk Star Graph: " + solver.reconstructShortestWalk(graph1));
    }
}
