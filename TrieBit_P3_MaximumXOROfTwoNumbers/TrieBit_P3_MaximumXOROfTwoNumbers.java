package TrieBit_P3_MaximumXOROfTwoNumbers;

/**
 * LeetCode 421: Maximum XOR of Two Numbers in an Array
 *
 * Given an integer array nums, return the maximum result of nums[i] XOR nums[j]
 * where 0 <= i <= j < n in O(N) / O(N log M) time.
 *
 * Time Complexity: O(32 * N)
 * Space Complexity: O(32 * N) Trie / O(N) prefix HashSet
 */
public class TrieBit_P3_MaximumXOROfTwoNumbers {

    public int findMaximumXOR(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }
        return findMaximumXORTrie(nums);
    }

    public int findMaximumXORTrie(int[] nums) {
        return 0;
    }
}
