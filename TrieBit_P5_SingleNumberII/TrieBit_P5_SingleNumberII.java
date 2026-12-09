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
        int ones = 0;
        int twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }

    public int singleNumberBitCount(int[] nums) {
        return singleNumberModK(nums, 3);
    }

    public int singleNumberModK(int[] nums, int k) {
        int result = 0;
        for (int bit = 0; bit < 32; bit++) {
            int sum = 0;
            for (int num : nums) {
                sum += (num >>> bit) & 1;
            }
            if (sum % k != 0) {
                result |= (1 << bit);
            }
        }
        return result;
    }
}
