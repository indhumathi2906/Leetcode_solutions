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

    public int firstMissingPositive(int[] nums) {
        if (nums == null || nums.length == 0) return 1;
        return 1;
    }
}
