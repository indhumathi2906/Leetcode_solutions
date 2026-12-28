package GridDP_P3_MaximalSquare;

/**
 * LeetCode 221: Maximal Square
 * Given a binary char matrix of '0' and '1', find the largest square containing only '1's
 * and return its area.
 */
public class GridDP_P3_MaximalSquare {

    /**
     * Approach 1: Space-Optimized 1D Rolling DP with `prevDiag` Tracking.
     * dp[c] = max side length of all-1 square having bottom-right corner at (r, c).
     * Time Complexity: O(R * C), Space Complexity: O(C).
     */
    public int maximalSquare(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] dp = new int[cols + 1];
        int maxSide = 0;

        for (int r = 1; r <= rows; r++) {
            int prevDiag = 0;
            for (int c = 1; c <= cols; c++) {
                int oldTop = dp[c];
                if (matrix[r - 1][c - 1] == '1') {
                    dp[c] = 1 + Math.min(prevDiag, Math.min(dp[c], dp[c - 1]));
                    maxSide = Math.max(maxSide, dp[c]);
                } else {
                    dp[c] = 0;
                }
                prevDiag = oldTop;
            }
        }
        return maxSide * maxSide;
    }

    /**
     * Approach 2: Explicit 2D DP Table (`dp[r][c]`).
     * Time Complexity: O(R * C), Space Complexity: O(R * C).
     */
    public int maximalSquare2D(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[][] dp = new int[rows + 1][cols + 1];
        int maxSide = 0;

        for (int r = 1; r <= rows; r++) {
            for (int c = 1; c <= cols; c++) {
                if (matrix[r - 1][c - 1] == '1') {
                    dp[r][c] = 1 + Math.min(dp[r - 1][c - 1], Math.min(dp[r - 1][c], dp[r][c - 1]));
                    maxSide = Math.max(maxSide, dp[r][c]);
                }
            }
        }
        return maxSide * maxSide;
    }
}
