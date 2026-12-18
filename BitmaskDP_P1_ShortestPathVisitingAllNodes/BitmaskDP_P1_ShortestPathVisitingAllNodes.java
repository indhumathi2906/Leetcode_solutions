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
}
