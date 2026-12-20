package GameDP_P2_StoneGameII;

/**
 * LeetCode 1140: Stone Game II
 * Players alternate taking 1 <= X <= 2*M piles from the front, updating M = max(M, X).
 * Return the maximum stones Alice can collect under optimal play.
 */
public class GameDP_P2_StoneGameII {

    private int[] buildSuffixSums(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + piles[i];
        }
        return suffix;
    }

    /**
     * Approach 1: Bottom-Up Suffix-Sum Minimax DP.
     * dp[i][m] = maximum stones current player can collect starting at index i with parameter m.
     * Time Complexity: O(N^3), Space Complexity: O(N^2).
     */
    public int stoneGameII(int[] piles) {
        if (piles == null || piles.length == 0) return 0;
        int n = piles.length;
        int[] suffix = buildSuffixSums(piles);
        int[][] dp = new int[n + 1][n + 1];

        for (int i = n - 1; i >= 0; i--) {
            for (int m = 1; m <= n; m++) {
                // If current player can claim all remaining piles at once, optimal score is suffix[i]
                if (i + 2 * m >= n) {
                    dp[i][m] = suffix[i];
                } else {
                    int minOpponent = Integer.MAX_VALUE;
                    for (int x = 1; x <= 2 * m; x++) {
                        int nextM = Math.min(n, Math.max(m, x));
                        minOpponent = Math.min(minOpponent, dp[i + x][nextM]);
                    }
                    // Zero-sum game: maximizing own stones equals minimizing opponent's remainder
                    dp[i][m] = suffix[i] - minOpponent;
                }
            }
        }
        return dp[0][1];
    }

    /**
     * Approach 2: Top-Down Memoized Minimax Search.
     * Evaluates only reachable (i, m) states rather than filling the full N x N grid.
     */
    public int stoneGameIIMemo(int[] piles) {
        if (piles == null || piles.length == 0) return 0;
        int n = piles.length;
        int[] suffix = buildSuffixSums(piles);
        int[][] memo = new int[n][n + 1];
        return solve(0, 1, n, suffix, memo);
    }

    private int solve(int i, int m, int n, int[] suffix, int[][] memo) {
        if (i >= n) return 0;
        if (i + 2 * m >= n) return suffix[i];
        int cappedM = Math.min(m, n);
        if (memo[i][cappedM] != 0) return memo[i][cappedM];

        int minOpponent = Integer.MAX_VALUE;
        for (int x = 1; x <= 2 * m; x++) {
            minOpponent = Math.min(minOpponent, solve(i + x, Math.max(m, x), n, suffix, memo));
        }
        memo[i][cappedM] = suffix[i] - minOpponent;
        return memo[i][cappedM];
    }

    /**
     * Helper: Return optimal opening move X (between 1 and 2) maximizing Alice's stones.
     */
    public int optimalFirstMoveCount(int[] piles) {
        int n = piles.length;
        if (n <= 2) return n;
        int[] suffix = buildSuffixSums(piles);
        int[][] memo = new int[n][n + 1];
        int bestX = 1;
        int bestAlice = -1;
        for (int x = 1; x <= Math.min(2, n); x++) {
            int bobBest = solve(x, Math.max(1, x), n, suffix, memo);
            int aliceTotal = suffix[0] - bobBest;
            if (aliceTotal > bestAlice) {
                bestAlice = aliceTotal;
                bestX = x;
            }
        }
        return bestX;
    }

    /**
     * Helper: Compute Bob's guaranteed maximum score when Alice plays optimally.
     */
    public int bobOptimalScore(int[] piles) {
        int[] suffix = buildSuffixSums(piles);
        return suffix[0] - stoneGameII(piles);
    }

    public static void main(String[] args) {
        GameDP_P2_StoneGameII solver = new GameDP_P2_StoneGameII();
        int[] piles = {2, 7, 9, 4, 4};
        System.out.println("Bottom-Up Alice Max: " + solver.stoneGameII(piles));
        System.out.println("Memo Alice Max: " + solver.stoneGameIIMemo(piles));
        System.out.println("Alice Optimal 1st Pick X: " + solver.optimalFirstMoveCount(piles));
        System.out.println("Bob Score Under Optimal Play: " + solver.bobOptimalScore(piles));
    }
}
