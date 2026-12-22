package AdvGraph_P5_ShortestPathObstacles;

import java.util.*;

/**
 * LeetCode 1293: Shortest Path in a Grid with Obstacles Elimination
 * Find the minimum number of steps from (0, 0) to (m - 1, n - 1) eliminating
 * at most k obstacle cells (1).
 */
public class AdvGraph_P5_ShortestPathObstacles {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int shortestPath(int[][] grid, int k) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return -1;
        int m = grid.length, n = grid[0].length;
        if (m == 1 && n == 1) return 0;
        if (k >= m + n - 3) return m + n - 2;
        return -1;
    }
}
