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
                    // Modulo `side` resets remainder to 0 right as one full edge completes
                    dp[nextMask] = (dp[mask] + matchsticks[i]) % side;
                }
            }
        }
        return dp[(1 << n) - 1] == 0;
    }

    /**
     * Approach 2: Descending-Order Backtracking Over 4 Square Edges.
     * Places longest sticks first so impossible branches fail immediately.
     */
    public boolean makesquareBacktrack(int[] matchsticks) {
        if (matchsticks == null || matchsticks.length < 4) return false;
        long sum = 0;
        for (int x : matchsticks) sum += x;
        if (sum % 4 != 0) return false;
        int target = (int) (sum / 4);

        int[] sorted = matchsticks.clone();
        Arrays.sort(sorted);
        if (sorted[sorted.length - 1] > target) return false;

        int[] sides = new int[4];
        return dfsSides(sorted, sorted.length - 1, sides, target);
    }

    private boolean dfsSides(int[] sticks, int idx, int[] sides, int target) {
        if (idx < 0) return true;
        int stick = sticks[idx];
        for (int s = 0; s < 4; s++) {
            if (sides[s] + stick <= target) {
                boolean duplicate = false;
                for (int prev = 0; prev < s; prev++) {
                    if (sides[prev] == sides[s]) {
                        duplicate = true;
                        break;
                    }
                }
                if (duplicate) continue;
                sides[s] += stick;
                if (dfsSides(sticks, idx - 1, sides, target)) return true;
                sides[s] -= stick;
            }
        }
        return false;
    }

    /**
     * Approach 3: Top-Down Memoized Bitmask (Mask + Completed Sides Counter).
     */
    public boolean makesquareMemo(int[] matchsticks) {
        long sum = 0;
        for (int x : matchsticks) sum += x;
        if (matchsticks.length < 4 || sum % 4 != 0) return false;
        int side = (int) (sum / 4);

        Map<Integer, Boolean> failedCache = new HashMap<>();
        return solveMemo(matchsticks, 0, 0, 0, side, failedCache);
    }

    private boolean solveMemo(
            int[] sticks, int mask, int curSideSum, int sidesDone, int side, Map<Integer, Boolean> cache) {
        // Once 3 sides equal `side`, remaining sticks automatically sum to the 4th side
        if (sidesDone == 3) return true;
        int stateKey = (mask << 2) | sidesDone;
        if (cache.containsKey(stateKey)) return false;

        for (int i = 0; i < sticks.length; i++) {
            if ((mask & (1 << i)) != 0 || curSideSum + sticks[i] > side) continue;
            int nextSum = curSideSum + sticks[i];
            boolean ok;
            if (nextSum == side) {
                ok = solveMemo(sticks, mask | (1 << i), 0, sidesDone + 1, side, cache);
            } else {
                ok = solveMemo(sticks, mask | (1 << i), nextSum, sidesDone, side, cache);
            }
            if (ok) return true;
        }
        cache.put(stateKey, false);
        return false;
    }

    /**
     * Helper: Generalize to regular K-sided polygon partition check (k = 3 triangle, 4 square, ...).
     */
    public boolean canFormRegularPolygon(int[] sticks, int k) {
        if (sticks == null || sticks.length < k || k <= 0) return false;
        long total = 0;
        for (int s : sticks) total += s;
        if (total == 0 || total % k != 0) return false;
        int side = (int) (total / k);
        int n = sticks.length;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && dp[mask] + sticks[i] <= side) {
                    dp[mask | (1 << i)] = (dp[mask] + sticks[i]) % side;
                }
            }
        }
        return dp[(1 << n) - 1] == 0;
    }

    public static void main(String[] args) {
        BitmaskDP_P4_MatchsticksToSquare solver = new BitmaskDP_P4_MatchsticksToSquare();
        int[] square1 = {1, 1, 2, 2, 2};
        int[] squareFail = {3, 3, 3, 3, 4};
        System.out.println("Bitmask DP [1,1,2,2,2]: " + solver.makesquare(square1));
        System.out.println("Backtrack [3,3,3,3,4]: " + solver.makesquareBacktrack(squareFail));
        System.out.println("Memoized [1,1,2,2,2]: " + solver.makesquareMemo(square1));
        System.out.println("Equilateral Triangle [2,2,2,3,3]: "
                + solver.canFormRegularPolygon(new int[]{2, 2, 2, 3, 3}, 3));
    }
}
