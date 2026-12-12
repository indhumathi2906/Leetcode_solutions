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

    public int minCostConnectPoints(int[][] points) {
        if (points == null || points.length <= 1) return 0;
        return 0;
    }
}
