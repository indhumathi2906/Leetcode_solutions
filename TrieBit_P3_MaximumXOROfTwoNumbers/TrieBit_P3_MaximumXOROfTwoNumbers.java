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

    private static class BitTrieNode {
        BitTrieNode[] bit = new BitTrieNode[2];
    }

    public int findMaximumXOR(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }
        return findMaximumXORTrie(nums);
    }

    public int findMaximumXORTrie(int[] nums) {
        BitTrieNode root = new BitTrieNode();
        int maxXor = 0;

        for (int num : nums) {
            insertNumber(root, num);
            maxXor = Math.max(maxXor, queryMaxXor(root, num));
        }
        return maxXor;
    }

    private void insertNumber(BitTrieNode root, int num) {
        BitTrieNode curr = root;
        for (int b = 30; b >= 0; b--) {
            int bitVal = (num >>> b) & 1;
            if (curr.bit[bitVal] == null) {
                curr.bit[bitVal] = new BitTrieNode();
            }
            curr = curr.bit[bitVal];
        }
    }

    private int queryMaxXor(BitTrieNode root, int num) {
        BitTrieNode curr = root;
        int xor = 0;
        for (int b = 30; b >= 0; b--) {
            int bitVal = (num >>> b) & 1;
            int desired = bitVal ^ 1;
            if (curr.bit[desired] != null) {
                xor |= (1 << b);
                curr = curr.bit[desired];
            } else {
                curr = curr.bit[bitVal];
            }
        }
        return xor;
    }
}
