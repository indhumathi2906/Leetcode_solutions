package ParamBS_P1_SplitArrayLargestSum;

import java.util.*;

/**
 * LeetCode 410: Split Array Largest Sum
 * Split non-negative array nums into k non-empty contiguous subarrays
 * so the largest subarray sum among the k pieces is minimized.
 */
public class ParamBS_P1_SplitArrayLargestSum {

    private int subarraysNeeded(int[] nums, int maxLimit) {
        int count = 1;
        int currentSum = 0;
        for (int num : nums) {
            if (currentSum + num > maxLimit) {
                count++;
                currentSum = num;
            } else {
                currentSum += num;
            }
        }
        return count;
    }

    /**
     * Approach 1: Parametric Binary Search on Answer [maxElement, totalSum].
     * Time Complexity: O(N * log(sum)), Space Complexity: O(1).
     */
    public int splitArray(int[] nums, int k) {
        if (nums == null || nums.length == 0) return 0;
        int lo = 0;
        int hi = 0;
        for (int num : nums) {
            lo = Math.max(lo, num);
            hi += num;
        }
        if (k == 1) return hi;
        if (k >= nums.length) return lo;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (subarraysNeeded(nums, mid) <= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /**
     * Approach 2: Bottom-Up 2D Partition Dynamic Programming.
     * Useful when array contains negative integers where binary search monotonicity breaks.
     * Time Complexity: O(K * N^2), Space Complexity: O(K * N).
     */
    public int splitArrayDP(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int[][] dp = new int[k + 1][n + 1];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE);
        dp[0][0] = 0;

        for (int parts = 1; parts <= k; parts++) {
            for (int end = parts; end <= n; end++) {
                for (int split = parts - 1; split < end; split++) {
                    int worst = Math.max(dp[parts - 1][split], prefix[end] - prefix[split]);
                    dp[parts][end] = Math.min(dp[parts][end], worst);
                }
            }
        }
        return dp[k][n];
    }
}
