package MatrixPrefix_P5_ProductOfArrayExceptSelf;

/**
 * LeetCode 238: Product of Array Except Self
 *
 * Given an integer array nums, return an array answer such that answer[i] equals the product
 * of all elements of nums except nums[i] in O(N) time without using division.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) extra space (excluding output array)
 */
public class MatrixPrefix_P5_ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new int[0];
        }
        return productExceptSelfOptimized(nums);
    }

    public int[] productExceptSelfOptimized(int[] nums) {
        return new int[nums.length];
    }
}
