package MatrixPrefix_P4_SubarraySumEqualsK;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 560: Subarray Sum Equals K
 *
 * Given an array of integers nums and an integer k, return the total number
 * of continuous subarrays whose sum equals k.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N) prefix-sum HashMap
 */
public class MatrixPrefix_P4_SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        return subarraySumHashMap(nums, k);
    }

    // Approach 1: Query (prefixSum - k) before inserting current prefixSum so k=0 ignores empty self-diff
    public int subarraySumHashMap(int[] nums, int k) {
        Map<Integer, Integer> prefixCounts = new HashMap<>();
        prefixCounts.put(0, 1); // Base empty prefix handles subarrays starting at index 0

        int prefixSum = 0;
        int totalSubarrays = 0;
        for (int num : nums) {
            prefixSum += num;
            totalSubarrays += prefixCounts.getOrDefault(prefixSum - k, 0);
            prefixCounts.put(prefixSum, prefixCounts.getOrDefault(prefixSum, 0) + 1);
        }
        return totalSubarrays;
    }

    // Approach 2: Explicit O(N^2) prefix-difference enumeration for testing small inputs
    public int subarraySumPrefixArray(int[] nums, int k) {
        int n = nums.length;
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        int count = 0;
        for (int start = 0; start < n; start++) {
            for (int end = start + 1; end <= n; end++) {
                if (prefix[end] - prefix[start] == k) {
                    count++;
                }
            }
        }
        return count;
    }

    public int longestSubarrayWithSumK(int[] nums, int k) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);
        int sum = 0, maxLen = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (firstSeen.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - firstSeen.get(sum - k));
            }
            firstSeen.putIfAbsent(sum, i); // Retain earliest index to maximize subarray span
        }
        return maxLen;
    }

    public static void main(String[] args) {
        MatrixPrefix_P4_SubarraySumEqualsK solver = new MatrixPrefix_P4_SubarraySumEqualsK();
        int[] nums = {1, -1, 5, -2, 3};
        System.out.println("Test 1 HashMap (k=3): " + solver.subarraySumHashMap(nums, 3));
        System.out.println("Test 1 Prefix (k=3):  " + solver.subarraySumPrefixArray(nums, 3));
        System.out.println("Test 1 Longest (k=3): " + solver.longestSubarrayWithSumK(nums, 3));
        System.out.println("Test 2 Zeroes (k=0):  " + solver.subarraySum(new int[]{0, 0, 0}, 0));
    }
}
