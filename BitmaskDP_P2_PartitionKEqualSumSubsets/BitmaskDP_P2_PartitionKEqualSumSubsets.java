package BitmaskDP_P2_PartitionKEqualSumSubsets;

import java.util.*;

/**
 * LeetCode 698: Partition to K Equal Sum Subsets
 * Determine if nums can be partitioned into k non-empty subsets with equal sum.
 */
public class BitmaskDP_P2_PartitionKEqualSumSubsets {

    /**
     * Approach 1: Bottom-Up Bitmask DP Tracking Current Incomplete Bucket Sum Modulo Target.
     * Time Complexity: O(N * 2^N), Space Complexity: O(2^N).
     */
    public boolean canPartitionKSubsets(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) return false;
        int total = 0, maxVal = 0;
        for (int x : nums) {
            total += x;
            maxVal = Math.max(maxVal, x);
        }
        if (total % k != 0) return false;
        int target = total / k;
        if (maxVal > target) return false;

        int n = nums.length;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;
            int remSpace = target - (dp[mask] % target);
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && nums[i] <= remSpace) {
                    dp[mask | (1 << i)] = dp[mask] + nums[i];
                }
            }
        }
        return dp[(1 << n) - 1] == total;
    }
}
