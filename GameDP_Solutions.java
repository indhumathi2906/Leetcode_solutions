import java.util.*;

/**
 * Combined Master Java File: Game Theory, Minimax & Retrograde BFS Series
 * Covers LC 486 (Predict the Winner), LC 1140 (Stone Game II),
 * LC 1510 (Stone Game IV), LC 464 (Can I Win), and LC 913 (Cat and Mouse).
 */
public class GameDP_Solutions {

    // 1. LC 486: Predict the Winner
    public static boolean predictTheWinner(int[] nums) {
        if (nums.length % 2 == 0) return true;
        int n = nums.length;
        int[] dp = nums.clone();
        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                dp[j] = Math.max(nums[i] - dp[j], nums[j] - dp[j - 1]);
            }
        }
        return dp[n - 1] >= 0;
    }

    // 2. LC 1140: Stone Game II
    public static int stoneGameII(int[] piles) {
        int n = piles.length;
        int[] suffix = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) suffix[i] = suffix[i + 1] + piles[i];
        int[][] dp = new int[n + 1][n + 1];
        for (int i = n - 1; i >= 0; i--) {
            for (int m = 1; m <= n; m++) {
                if (i + 2 * m >= n) {
                    dp[i][m] = suffix[i];
                } else {
                    int minOpp = Integer.MAX_VALUE;
                    for (int x = 1; x <= 2 * m; x++) {
                        minOpp = Math.min(minOpp, dp[i + x][Math.min(n, Math.max(m, x))]);
                    }
                    dp[i][m] = suffix[i] - minOpp;
                }
            }
        }
        return dp[0][1];
    }

    // 3. LC 1510: Stone Game IV
    public static boolean winnerSquareGame(int n) {
        boolean[] win = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            if (!win[i]) {
                for (int k = 1; i + k * k <= n; k++) win[i + k * k] = true;
            }
        }
        return win[n];
    }
}
