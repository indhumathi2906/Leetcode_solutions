import java.util.*;

/**
 * Combined Master Java File: 2D Grid & Matrix Dynamic Programming Series
 * Covers LC 64 (Minimum Path Sum), LC 174 (Dungeon Game),
 * LC 221 (Maximal Square), LC 741 (Cherry Pickup),
 * and LC 931 (Minimum Falling Path Sum).
 */
public class GridDP_Solutions {

    // 1. LC 64: Minimum Path Sum
    public static int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        dp[0] = grid[0][0];
        for (int c = 1; c < n; c++) dp[c] = dp[c - 1] + grid[0][c];
        for (int r = 1; r < m; r++) {
            dp[0] += grid[r][0];
            for (int c = 1; c < n; c++) {
                dp[c] = grid[r][c] + Math.min(dp[c], dp[c - 1]);
            }
        }
        return dp[n - 1];
    }

    // 2. LC 174: Dungeon Game
    public static int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length, n = dungeon[0].length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[n - 1] = 1;
        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                dp[c] = Math.max(1, Math.min(dp[c], dp[c + 1]) - dungeon[r][c]);
            }
        }
        return dp[0];
    }

    // 3. LC 221: Maximal Square
    public static int maximalSquare(char[][] matrix) {
        int m = matrix.length, n = matrix[0].length, maxSide = 0;
        int[] dp = new int[n + 1];
        for (int r = 1; r <= m; r++) {
            int prevDiag = 0;
            for (int c = 1; c <= n; c++) {
                int top = dp[c];
                if (matrix[r - 1][c - 1] == '1') {
                    dp[c] = 1 + Math.min(prevDiag, Math.min(dp[c], dp[c - 1]));
                    maxSide = Math.max(maxSide, dp[c]);
                } else {
                    dp[c] = 0;
                }
                prevDiag = top;
            }
        }
        return maxSide * maxSide;
    }

    // 4. LC 741: Cherry Pickup
    public static int cherryPickup(int[][] grid) {
        int n = grid.length;
        Integer[][][] memo = new Integer[n][n][n];
        return Math.max(0, cherryDfs(grid, 0, 0, 0, n, memo));
    }

    private static int cherryDfs(int[][] g, int r1, int c1, int r2, int n, Integer[][][] memo) {
        int c2 = r1 + c1 - r2;
        if (r1 >= n || c1 >= n || r2 >= n || c2 >= n || g[r1][c1] == -1 || g[r2][c2] == -1) {
            return Integer.MIN_VALUE / 2;
        }
        if (r1 == n - 1 && c1 == n - 1) return g[r1][c1];
        if (memo[r1][c1][r2] != null) return memo[r1][c1][r2];
        int cur = g[r1][c1] + ((r1 != r2 || c1 != c2) ? g[r2][c2] : 0);
        int next = Math.max(
                Math.max(cherryDfs(g, r1 + 1, c1, r2 + 1, n, memo),
                        cherryDfs(g, r1 + 1, c1, r2, n, memo)),
                Math.max(cherryDfs(g, r1, c1 + 1, r2 + 1, n, memo),
                        cherryDfs(g, r1, c1 + 1, r2, n, memo)));
        return memo[r1][c1][r2] = cur + next;
    }

    // 5. LC 931: Minimum Falling Path Sum
    public static int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[] prev = matrix[0].clone(), curr = new int[n];
        for (int r = 1; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int best = prev[c];
                if (c > 0) best = Math.min(best, prev[c - 1]);
                if (c + 1 < n) best = Math.min(best, prev[c + 1]);
                curr[c] = matrix[r][c] + best;
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
        }
        int ans = Integer.MAX_VALUE;
        for (int x : prev) ans = Math.min(ans, x);
        return ans;
    }

    public static void main(String[] args) {
        System.out.println("Min Path Sum: "
                + minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
        System.out.println("Dungeon Min HP: "
                + calculateMinimumHP(new int[][]{{-2, -3, 3}, {-5, -10, 1}, {10, 30, -5}}));
        System.out.println("Maximal Square: "
                + maximalSquare(new char[][]{{'1', '1'}, {'1', '1'}}));
        System.out.println("Cherry Pickup: "
                + cherryPickup(new int[][]{{0, 1, -1}, {1, 0, -1}, {1, 1, 1}}));
        System.out.println("Falling Path Sum: "
                + minFallingPathSum(new int[][]{{2, 1, 3}, {6, 5, 4}, {7, 8, 9}}));
    }
}
