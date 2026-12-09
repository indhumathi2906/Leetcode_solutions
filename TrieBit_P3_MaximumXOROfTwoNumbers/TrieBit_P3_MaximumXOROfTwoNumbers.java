package TrieBit_P3_MaximumXOROfTwoNumbers;

import java.util.HashSet;
import java.util.Set;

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

    // Approach 1: Greedily take the opposite bit branch from MSB to LSB at every depth
    public int findMaximumXORTrie(int[] nums) {
        int highestBit = computeHighestBit(nums);
        BitTrieNode root = new BitTrieNode();
        int maxXor = 0;

        for (int num : nums) {
            insertNumber(root, num, highestBit);
            maxXor = Math.max(maxXor, queryMaxXor(root, num, highestBit));
        }
        return maxXor;
    }

    private int computeHighestBit(int[] nums) {
        int maxVal = 0;
        for (int num : nums) maxVal = Math.max(maxVal, num);
        return maxVal == 0 ? 0 : 31 - Integer.numberOfLeadingZeros(maxVal);
    }

    private void insertNumber(BitTrieNode root, int num, int highestBit) {
        BitTrieNode curr = root;
        for (int b = highestBit; b >= 0; b--) {
            int bitVal = (num >>> b) & 1;
            if (curr.bit[bitVal] == null) {
                curr.bit[bitVal] = new BitTrieNode();
            }
            curr = curr.bit[bitVal];
        }
    }

    private int queryMaxXor(BitTrieNode root, int num, int highestBit) {
        BitTrieNode curr = root;
        int xor = 0;
        for (int b = highestBit; b >= 0; b--) {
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

    // Approach 2: Test if prefixA ^ prefixB == candidate <=> prefixB == prefixA ^ candidate
    public int findMaximumXORHashSet(int[] nums) {
        int maxXor = 0;
        int mask = 0;
        for (int b = computeHighestBit(nums); b >= 0; b--) {
            mask |= (1 << b);
            Set<Integer> prefixes = new HashSet<>();
            for (int num : nums) {
                prefixes.add(num & mask);
            }
            int candidate = maxXor | (1 << b);
            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ candidate)) {
                    maxXor = candidate;
                    break;
                }
            }
        }
        return maxXor;
    }

    public static void main(String[] args) {
        TrieBit_P3_MaximumXOROfTwoNumbers solver = new TrieBit_P3_MaximumXOROfTwoNumbers();
        int[] nums1 = {3, 10, 5, 25, 2, 8};
        int[] nums2 = {14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70};
        System.out.println("Test 1 Bit Trie: " + solver.findMaximumXORTrie(nums1));
        System.out.println("Test 1 HashSet:  " + solver.findMaximumXORHashSet(nums1));
        System.out.println("Test 2 Large:    " + solver.findMaximumXOR(nums2));
    }
}
