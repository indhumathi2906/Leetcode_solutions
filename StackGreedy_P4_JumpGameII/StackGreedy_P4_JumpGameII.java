package StackGreedy_P4_JumpGameII;

import java.util.Arrays;

/**
 * LeetCode 45: Jump Game II
 *
 * Given an array of non-negative integers nums where nums[i] represents the maximum
 * jump length from index i, return the minimum number of jumps to reach the last index.
 *
 * Time Complexity: O(N) greedy / O(N^2) DP
 * Space Complexity: O(1) greedy / O(N) DP
 */
public class StackGreedy_P4_JumpGameII {

    public int jump(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }
        return jumpGreedyBFS(nums);
    }

    // Approach 1: [currentEnd] marks the horizon of the current jump wave (implicit BFS)
    public int jumpGreedyBFS(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest; // Expand horizon to best reach from all nodes in current wave
                if (currentEnd >= nums.length - 1) break;
            }
        }
        return jumps;
    }

    // Approach 2: Explicit O(N^2) dynamic programming relaxation for verification
    public int jumpDP(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] == Integer.MAX_VALUE) continue;
            int limit = Math.min(n - 1, i + nums[i]);
            for (int next = i + 1; next <= limit; next++) {
                dp[next] = Math.min(dp[next], dp[i] + 1);
            }
        }
        return dp[n - 1];
    }

    public boolean canReachEnd(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) return false;
            maxReach = Math.max(maxReach, i + nums[i]);
            if (maxReach >= nums.length - 1) return true;
        }
        return true;
    }

    public static void main(String[] args) {
        StackGreedy_P4_JumpGameII solver = new StackGreedy_P4_JumpGameII();
        int[] nums1 = {2, 3, 1, 1, 4};
        int[] nums2 = {2, 3, 0, 1, 4};
        System.out.println("Test 1 Greedy Jumps: " + solver.jumpGreedyBFS(nums1));
        System.out.println("Test 1 DP Jumps:     " + solver.jumpDP(nums1));
        System.out.println("Test 2 Zero-Gap:     " + solver.jump(nums2));
        System.out.println("Test 3 Unreachable:  " + solver.canReachEnd(new int[]{3, 2, 1, 0, 4}));
    }
}
