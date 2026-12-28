package GridDP_P5_MinFallingPathSum;

import java.util.*;

/**
 * LeetCode 931: Minimum Falling Path Sum
 * Choose one cell from each row moving diagonally-left, straight-down, or diagonally-right
 * (|c_next - c_cur| <= 1) to minimize total path sum.
 */
public class GridDP_P5_MinFallingPathSum {

    /**
     * Approach 1: Space-Optimized 1D Rolling Array DP.
     * Non-destructive (does not mutate matrix).
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int minFallingPathSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0) return 0;
        int n = matrix.length;
        if (n == 1) return matrix[0][0];

        int[] prev = matrix[0].clone();
        int[] curr = new int[n];

        for (int r = 1; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int bestAbove = prev[c];
                if (c > 0) bestAbove = Math.min(bestAbove, prev[c - 1]);
                if (c + 1 < n) bestAbove = Math.min(bestAbove, prev[c + 1]);
                curr[c] = matrix[r][c] + bestAbove;
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }

        int minSum = Integer.MAX_VALUE;
        for (int val : prev) {
            minSum = Math.min(minSum, val);
        }
        return minSum;
    }
}
