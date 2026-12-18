package BitmaskDP_P4_MatchsticksToSquare;

import java.util.*;

/**
 * LeetCode 473: Matchsticks to Square
 * Determine whether all matchsticks can be arranged into 4 equal-length sides of a square.
 */
public class BitmaskDP_P4_MatchsticksToSquare {

    /**
     * Approach 1: Bottom-Up Bitmask Side-Residual DP.
     * dp[mask] stores current edge progress modulo `side` for valid subsets, or -1 if invalid.
     * Time Complexity: O(N * 2^N), Space Complexity: O(2^N).
     */
    public boolean makesquare(int[] matchsticks) {
        if (matchsticks == null || matchsticks.length < 4) return false;
        long total = 0;
        int maxStick = 0;
        for (int len : matchsticks) {
            total += len;
            maxStick = Math.max(maxStick, len);
        }
        if (total == 0 || total % 4 != 0) return false;
        int side = (int) (total / 4);
        if (maxStick > side) return false;

        int n = matchsticks.length;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && dp[mask] + matchsticks[i] <= side) {
                    int nextMask = mask | (1 << i);
                    dp[nextMask] = (dp[mask] + matchsticks[i]) % side;
                }
            }
        }
        return dp[(1 << n) - 1] == 0;
    }
}
