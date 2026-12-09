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

    // Approach 1: Two-bit counter per position cycles 00 -> 10 (ones) -> 01 (twos) -> 00
    public int singleNumberStateMachine(int[] nums) {
        int ones = 0;
        int twos = 0;
        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }
        return ones;
    }

    // Approach 2: Sum each of the 32 bit positions independently and reduce modulo k
    public int singleNumberBitCount(int[] nums) {
        return singleNumberModK(nums, 3);
    }

    public int singleNumberModK(int[] nums, int k) {
        int result = 0;
        for (int bit = 0; bit < 32; bit++) {
            int sum = 0;
            for (int num : nums) {
                sum += (num >>> bit) & 1; // Unsigned shift handles negative two's complement bits cleanly
            }
            if (sum % k != 0) {
                result |= (1 << bit);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TrieBit_P5_SingleNumberII solver = new TrieBit_P5_SingleNumberII();
        int[] nums1 = {2, 2, 3, 2};
        int[] nums2 = {-2, -2, 1, 1, 4, 1, 4, 4, -4, -2};
        System.out.println("Test 1 StateMachine (3): " + solver.singleNumberStateMachine(nums1));
        System.out.println("Test 2 BitCount (-4):    " + solver.singleNumberBitCount(nums2));
        System.out.println("Test 2 StateMachine:     " + solver.singleNumber(nums2));
    }
}
