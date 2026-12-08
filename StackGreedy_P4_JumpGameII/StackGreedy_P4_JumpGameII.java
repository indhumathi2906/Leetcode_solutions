package StackGreedy_P4_JumpGameII;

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

    public int jumpGreedyBFS(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= nums.length - 1) break;
            }
        }
        return jumps;
    }
}
