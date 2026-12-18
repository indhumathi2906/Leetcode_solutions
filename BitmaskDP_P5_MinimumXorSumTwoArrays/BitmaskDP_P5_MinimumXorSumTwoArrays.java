package BitmaskDP_P5_MinimumXorSumTwoArrays;

import java.util.*;

/**
 * LeetCode 1879: Minimum XOR Sum of Two Arrays
 * Permute nums2 to minimize sum_i (nums1[i] XOR nums2[i]).
 */
public class BitmaskDP_P5_MinimumXorSumTwoArrays {

    /**
     * Approach 1: Bottom-Up Bitmask DP Indexed by `Integer.bitCount(mask)`.
     * dp[mask] = minimum XOR cost pairing nums1[0..k-1] with subset `mask` of nums2 (k = popcount(mask)).
     * Time Complexity: O(N * 2^N), Space Complexity: O(2^N).
     */
    public int minimumXORSum(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null || nums1.length == 0) return 0;
        int n = nums1.length;
        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks - 1; mask++) {
            // bitCount(mask) automatically equals the next index `i` in nums1 to match
            int i = Integer.bitCount(mask);
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) == 0) {
                    int nextMask = mask | (1 << j);
                    int cand = dp[mask] + (nums1[i] ^ nums2[j]);
                    if (cand < dp[nextMask]) {
                        dp[nextMask] = cand;
                    }
                }
            }
        }
        return dp[totalMasks - 1];
    }

    /**
     * Approach 2: Top-Down Memoized Bitmask Assignment DP.
     * Time Complexity: O(N * 2^N), Space Complexity: O(2^N).
     */
    public int minimumXORSumMemo(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] memo = new int[1 << n];
        Arrays.fill(memo, -1);
        return solve(0, 0, nums1, nums2, memo);
    }

    private int solve(int i, int mask, int[] nums1, int[] nums2, int[] memo) {
        if (i == nums1.length) return 0;
        if (memo[mask] != -1) return memo[mask];

        int best = Integer.MAX_VALUE;
        for (int j = 0; j < nums2.length; j++) {
            if ((mask & (1 << j)) == 0) {
                int cost = (nums1[i] ^ nums2[j]) + solve(i + 1, mask | (1 << j), nums1, nums2, memo);
                if (cost < best) best = cost;
            }
        }
        memo[mask] = best;
        return best;
    }

    /**
     * Approach 3: Hungarian Algorithm O(N^3) Bipartite Minimum Weight Matching.
     * Scales polynomially when N grows beyond Bitmask DP limits (N <= 14 vs N <= 500).
     */
    public int minimumXORSumHungarian(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] u = new int[n + 1];
        int[] v = new int[n + 1];
        int[] p = new int[n + 1];
        int[] way = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            p[0] = i;
            int j0 = 0;
            int[] minv = new int[n + 1];
            boolean[] used = new boolean[n + 1];
            Arrays.fill(minv, Integer.MAX_VALUE);

            do {
                used[j0] = true;
                int i0 = p[j0];
                int delta = Integer.MAX_VALUE;
                int j1 = 0;
                for (int j = 1; j <= n; j++) {
                    if (!used[j]) {
                        // Reduced cost maintains dual feasibility while finding an augmenting alternating path
                        int cur = (nums1[i0 - 1] ^ nums2[j - 1]) - u[i0] - v[j];
                        if (cur < minv[j]) {
                            minv[j] = cur;
                            way[j] = j0;
                        }
                        if (minv[j] < delta) {
                            delta = minv[j];
                            j1 = j;
                        }
                    }
                }
                for (int j = 0; j <= n; j++) {
                    if (used[j]) {
                        u[p[j]] += delta;
                        v[j] -= delta;
                    } else {
                        minv[j] -= delta;
                    }
                }
                j0 = j1;
            } while (p[j0] != 0);

            do {
                int j1 = way[j0];
                p[j0] = p[j1];
                j0 = j1;
            } while (j0 != 0);
        }
        return -v[0];
    }

    /**
     * Helper: Reconstruct optimal permutation of nums2 matching nums1 indices.
     */
    public int[] optimalPermutation(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        int[] choice = new int[totalMasks];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks - 1; mask++) {
            int i = Integer.bitCount(mask);
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) == 0) {
                    int nm = mask | (1 << j);
                    int cand = dp[mask] + (nums1[i] ^ nums2[j]);
                    if (cand < dp[nm]) {
                        dp[nm] = cand;
                        choice[nm] = j;
                    }
                }
            }
        }

        int[] permuted = new int[n];
        int mask = totalMasks - 1;
        for (int i = n - 1; i >= 0; i--) {
            int j = choice[mask];
            permuted[i] = nums2[j];
            mask ^= (1 << j);
        }
        return permuted;
    }

    public static void main(String[] args) {
        BitmaskDP_P5_MinimumXorSumTwoArrays solver =
                new BitmaskDP_P5_MinimumXorSumTwoArrays();
        int[] a = {1, 0, 3};
        int[] b = {5, 3, 4};
        System.out.println("Bitmask DP Min XOR Sum: " + solver.minimumXORSum(a, b));
        System.out.println("Memoized Bitmask Sum: " + solver.minimumXORSumMemo(a, b));
        System.out.println("Hungarian O(N^3) Sum: " + solver.minimumXORSumHungarian(a, b));
        System.out.println("Optimal nums2 Permutation: "
                + Arrays.toString(solver.optimalPermutation(a, b)));
    }
}
