package MatrixPrefix_P5_ProductOfArrayExceptSelf;

import java.util.Arrays;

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

    // Approach 1: Store left prefix products directly in output, then fold running right suffix
    public int[] productExceptSelfOptimized(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }

        int suffixProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffixProduct;
            suffixProduct *= nums[i];
        }
        return answer;
    }

    // Approach 2: Explicit prefix/suffix arrays clarify zero handling without division
    public int[] productExceptSelfArrays(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] answer = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            answer[i] = left[i] * right[i];
        }
        return answer;
    }

    // Approach 3: Accumulate prefix from front and suffix from back in one synchronized loop
    public int[] productExceptSelfSingleLoop(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        Arrays.fill(answer, 1);

        int prefix = 1, suffix = 1;
        for (int i = 0; i < n; i++) {
            answer[i] *= prefix;
            prefix *= nums[i];
            int j = n - 1 - i;
            answer[j] *= suffix;
            suffix *= nums[j];
        }
        return answer;
    }

    public static void main(String[] args) {
        MatrixPrefix_P5_ProductOfArrayExceptSelf solver = new MatrixPrefix_P5_ProductOfArrayExceptSelf();
        int[] nums1 = {1, 2, 3, 4};
        int[] nums2 = {-1, 1, 0, -3, 3};
        System.out.println("Test 1 Optimized:   " + Arrays.toString(solver.productExceptSelfOptimized(nums1)));
        System.out.println("Test 1 Arrays:      " + Arrays.toString(solver.productExceptSelfArrays(nums1)));
        System.out.println("Test 2 Single-Loop: " + Arrays.toString(solver.productExceptSelfSingleLoop(nums2)));
    }
}
