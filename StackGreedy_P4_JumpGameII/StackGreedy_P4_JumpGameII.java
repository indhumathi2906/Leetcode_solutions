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
        return 0;
    }
}
