package TrieBit_P5_SingleNumberII;

/**
 * LeetCode 137: Single Number II
 *
 * Given an integer array nums where every element appears three times except for one
 * which appears exactly once, find the single element in O(N) time and O(1) space.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class TrieBit_P5_SingleNumberII {

    public int singleNumber(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("Input array must be non-empty");
        }
        return singleNumberStateMachine(nums);
    }

    public int singleNumberStateMachine(int[] nums) {
        return 0;
    }
}
