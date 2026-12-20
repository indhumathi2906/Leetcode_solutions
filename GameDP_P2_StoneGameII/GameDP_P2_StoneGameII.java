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
                if (i + 2 * m >= n) {
                    dp[i][m] = suffix[i];
                } else {
                    int minOpponent = Integer.MAX_VALUE;
                    for (int x = 1; x <= 2 * m; x++) {
                        int nextM = Math.min(n, Math.max(m, x));
                        minOpponent = Math.min(minOpponent, dp[i + x][nextM]);
                    }
                    dp[i][m] = suffix[i] - minOpponent;
                }
            }
        }
        return dp[0][1];
    }
}
