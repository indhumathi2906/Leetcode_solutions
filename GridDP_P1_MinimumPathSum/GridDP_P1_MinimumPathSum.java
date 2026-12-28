package GridDP_P1_MinimumPathSum;

import java.util.*;

/**
 * LeetCode 64: Minimum Path Sum
 * Given an m x n grid of non-negative integers, find a path from top-left to bottom-right
 * moving only down or right that minimizes the sum of all numbers along its path.
 */
public class GridDP_P1_MinimumPathSum {

    public int minPathSum(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) return 0;
        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        for (int c = 1; c < n; c++) {
            dp[c] = dp[c - 1] + grid[0][c];
        }
        return m == 1 ? dp[n - 1] : 0;
    }
}
