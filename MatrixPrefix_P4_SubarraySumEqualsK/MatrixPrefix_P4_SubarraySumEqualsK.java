package MatrixPrefix_P4_SubarraySumEqualsK;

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

    public int subarraySumHashMap(int[] nums, int k) {
        return 0;
    }
}
