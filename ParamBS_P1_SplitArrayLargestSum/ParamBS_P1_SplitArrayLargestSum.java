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
            // Fewer or equal subarrays means `mid` is feasible; shrink upper bound toward minimum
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

    /**
     * Approach 3: Top-Down Memoized Partition DP with Early Break Pruning.
     */
    public int splitArrayMemo(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        Integer[][] memo = new Integer[n + 1][k + 1];
        return dfs(prefix, 0, k, memo);
    }

    private int dfs(int[] prefix, int start, int splitsLeft, Integer[][] memo) {
        int n = prefix.length - 1;
        if (splitsLeft == 1) return prefix[n] - prefix[start];
        if (memo[start][splitsLeft] != null) return memo[start][splitsLeft];

        int best = Integer.MAX_VALUE;
        for (int next = start + 1; next <= n - splitsLeft + 1; next++) {
            int leftChunk = prefix[next] - prefix[start];
            // Since values are non-negative, larger `next` only increases leftChunk further
            if (leftChunk >= best) break;
            int rightMax = dfs(prefix, next, splitsLeft - 1, memo);
            best = Math.min(best, Math.max(leftChunk, rightMax));
        }
        memo[start][splitsLeft] = best;
        return best;
    }

    /**
     * Helper: Reconstruct actual contiguous subarrays achieving the optimal max sum.
     */
    public List<List<Integer>> buildOptimalSplit(int[] nums, int k) {
        int limit = splitArray(nums, k);
        List<List<Integer>> groups = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            int remainingItems = nums.length - i;
            int remainingGroups = k - groups.size() - 1;
            if (!current.isEmpty() && (sum + nums[i] > limit || remainingItems == remainingGroups)) {
                groups.add(current);
                current = new ArrayList<>();
                sum = 0;
            }
            current.add(nums[i]);
            sum += nums[i];
        }
        if (!current.isEmpty()) groups.add(current);
        return groups;
    }

    public static void main(String[] args) {
        ParamBS_P1_SplitArrayLargestSum solver = new ParamBS_P1_SplitArrayLargestSum();
        int[] nums = {7, 2, 5, 10, 8};
        System.out.println("Binary Search (k=2): " + solver.splitArray(nums, 2));
        System.out.println("Bottom-Up DP (k=2): " + solver.splitArrayDP(nums, 2));
        System.out.println("Memoized DP (k=2): " + solver.splitArrayMemo(nums, 2));
        System.out.println("Optimal Split: " + solver.buildOptimalSplit(nums, 2));
    }
}
