package CyclicIndex_P1_FirstMissingPositive;

import java.util.*;

/**
 * LeetCode 41: First Missing Positive
 * Find the smallest positive integer (> 0) absent from an unsorted array in O(N) time and O(1) extra space.
 */
public class CyclicIndex_P1_FirstMissingPositive {

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    /**
     * Approach 1: In-Place Cyclic Sort (Places value v in [1..N] at index v - 1).
     * Each swap places at least one element into its final home -> O(N) total swaps.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int firstMissingPositive(int[] nums) {
        if (nums == null || nums.length == 0) return 1;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }
}
