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
            // dp[mask] % target tracks the partial open subset sum without exceeding target
            int remSpace = target - (dp[mask] % target);
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && nums[i] <= remSpace) {
                    dp[mask | (1 << i)] = dp[mask] + nums[i];
                }
            }
        }
        return dp[(1 << n) - 1] == total;
    }

    /**
     * Approach 2: Top-Down Memoized Bitmask DFS (Boolean Cache Over 2^N Masks).
     * Memoizes failed/valid subset masks directly without symmetry redundancies.
     */
    public boolean canPartitionKSubsetsMemo(int[] nums, int k) {
        int total = 0;
        for (int x : nums) total += x;
        if (total % k != 0) return false;
        int target = total / k;

        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        if (sorted[sorted.length - 1] > target) return false;

        Boolean[] memo = new Boolean[1 << sorted.length];
        return dfsMask(sorted, 0, 0, target, memo);
    }

    private boolean dfsMask(int[] nums, int mask, int curSum, int target, Boolean[] memo) {
        int fullMask = (1 << nums.length) - 1;
        if (mask == fullMask) return true;
        if (memo[mask] != null) return memo[mask];

        int needed = target - (curSum % target);
        boolean ok = false;
        for (int i = nums.length - 1; i >= 0; i--) {
            if ((mask & (1 << i)) != 0 || nums[i] > needed) continue;
            if (dfsMask(nums, mask | (1 << i), curSum + nums[i], target, memo)) {
                ok = true;
                break;
            }
            while (i > 0 && nums[i - 1] == nums[i]) i--;
        }
        memo[mask] = ok;
        return ok;
    }

    /**
     * Approach 3: Pruned Descending Backtracking Across K Buckets.
     * Deduplicates equal-sum empty buckets to cut symmetric branches.
     */
    public boolean canPartitionKSubsetsBuckets(int[] nums, int k) {
        int total = 0;
        for (int x : nums) total += x;
        if (total % k != 0) return false;
        int target = total / k;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        if (sorted[sorted.length - 1] > target) return false;

        int[] buckets = new int[k];
        return backtrackBuckets(sorted, sorted.length - 1, buckets, target);
    }

    private boolean backtrackBuckets(int[] nums, int idx, int[] buckets, int target) {
        if (idx < 0) return true;
        int val = nums[idx];
        for (int b = 0; b < buckets.length; b++) {
            if (buckets[b] + val <= target) {
                buckets[b] += val;
                if (backtrackBuckets(nums, idx - 1, buckets, target)) return true;
                buckets[b] -= val;
            }
            // Avoid trying identical empty buckets when placing current element failed
            if (buckets[b] == 0) break;
        }
        return false;
    }

    /**
     * Helper: Partition into 2 equal-sum subsets (LeetCode 416 specialization).
     */
    public boolean canPartitionTwoSubsets(int[] nums) {
        return canPartitionKSubsets(nums, 2);
    }

    public static void main(String[] args) {
        BitmaskDP_P2_PartitionKEqualSumSubsets solver =
                new BitmaskDP_P2_PartitionKEqualSumSubsets();
        int[] nums1 = {4, 3, 2, 3, 5, 2, 1};
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Bottom-Up Bitmask DP (k=4): "
                + solver.canPartitionKSubsets(nums1, 4));
        System.out.println("Memoized Bitmask DFS (k=4): "
                + solver.canPartitionKSubsetsMemo(nums1, 4));
        System.out.println("Pruned Buckets (k=3): "
                + solver.canPartitionKSubsetsBuckets(nums2, 3));
        System.out.println("2-Subset Check [1,5,11,5]: "
                + solver.canPartitionTwoSubsets(new int[]{1, 5, 11, 5}));
    }
}
