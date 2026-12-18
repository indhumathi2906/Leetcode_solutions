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
}
