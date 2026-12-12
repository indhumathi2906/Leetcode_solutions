package DSU_P3_MinCostConnectPoints;

import java.util.*;

/**
 * LeetCode 1584: Min Cost to Connect All Points (Minimum Spanning Tree)
 * Return the minimum Manhattan distance sum needed to connect all 2D points.
 */
public class DSU_P3_MinCostConnectPoints {

    private int manhattan(int[] a, int[] b) {
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    }

    /**
     * Approach 1: Optimized Prim's Algorithm for Dense Graphs (No Heap).
     * Picks the nearest unvisited vertex in O(N) per step.
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int minCostConnectPoints(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        int n = points.length;
        int[] minDist = new int[n];
        boolean[] inMst = new boolean[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;

        int totalCost = 0;
        for (int iter = 0; iter < n; iter++) {
            int curr = -1;
            int bestDist = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!inMst[i] && minDist[i] < bestDist) {
                    bestDist = minDist[i];
                    curr = i;
                }
            }

            inMst[curr] = true;
            totalCost += bestDist;

            for (int next = 0; next < n; next++) {
                if (!inMst[next]) {
                    int d = manhattan(points[curr], points[next]);
                    if (d < minDist[next]) {
                        minDist[next] = d;
                    }
                }
            }
        }
        return totalCost;
    }
}
