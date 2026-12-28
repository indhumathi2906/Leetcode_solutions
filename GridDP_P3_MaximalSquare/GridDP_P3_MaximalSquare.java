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
                    // A k x k square ending at (r, c) requires (k-1)x(k-1) squares top-left, top, and left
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

    /**
     * Approach 3: Row-Histogram + Monotonic Stack Square Check Variant.
     * Useful comparison bridging Maximal Square (LC 221) and Maximal Rectangle (LC 85).
     */
    public int maximalSquareHistogram(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int maxSide = 0;

        for (char[] row : matrix) {
            for (int c = 0; c < cols; c++) {
                heights[c] = row[c] == '1' ? heights[c] + 1 : 0;
            }
            java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
            for (int i = 0; i <= cols; i++) {
                int h = (i == cols) ? 0 : heights[i];
                while (!stack.isEmpty() && heights[stack.peek()] > h) {
                    int height = heights[stack.pop()];
                    int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                    // Largest square fitting inside a histogram rectangle has side min(height, width)
                    int side = Math.min(height, width);
                    maxSide = Math.max(maxSide, side);
                }
                stack.push(i);
            }
        }
        return maxSide * maxSide;
    }

    /**
     * Helper: Count total all-'1' square submatrices across the entire grid (LeetCode 1277).
     */
    public int countAllSquareSubmatrices(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[] dp = new int[cols + 1];
        int totalSquares = 0;
        for (int r = 1; r <= rows; r++) {
            int prevDiag = 0;
            for (int c = 1; c <= cols; c++) {
                int oldTop = dp[c];
                if (matrix[r - 1][c - 1] == '1') {
                    dp[c] = 1 + Math.min(prevDiag, Math.min(dp[c], dp[c - 1]));
                    totalSquares += dp[c];
                } else {
                    dp[c] = 0;
                }
                prevDiag = oldTop;
            }
        }
        return totalSquares;
    }

    public static void main(String[] args) {
        GridDP_P3_MaximalSquare solver = new GridDP_P3_MaximalSquare();
        char[][] mat = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}
        };
        System.out.println("1D Rolling Square Area: " + solver.maximalSquare(mat));
        System.out.println("2D DP Square Area: " + solver.maximalSquare2D(mat));
        System.out.println("Histogram Square Area: " + solver.maximalSquareHistogram(mat));
        System.out.println("Total Square Submatrices: " + solver.countAllSquareSubmatrices(mat));
    }
}
