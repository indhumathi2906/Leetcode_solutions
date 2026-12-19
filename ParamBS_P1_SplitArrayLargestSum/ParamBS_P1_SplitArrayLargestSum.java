package ParamBS_P1_SplitArrayLargestSum;

import java.util.*;

/**
 * LeetCode 410: Split Array Largest Sum
 * Split non-negative array nums into k non-empty contiguous subarrays
 * so the largest subarray sum among the k pieces is minimized.
 */
public class ParamBS_P1_SplitArrayLargestSum {

    private int subarraysNeeded(int[] nums, int maxLimit) {
        int count = 1;
        int currentSum = 0;
        for (int num : nums) {
            if (currentSum + num > maxLimit) {
                count++;
                currentSum = num;
            } else {
                currentSum += num;
            }
        }
        return count;
    }

    public int splitArray(int[] nums, int k) {
        if (nums == null || nums.length == 0) return 0;
        return 0;
    }
}
