package ParamBS_P5_KthSmallestPairDistance;

import java.util.*;

/**
 * LeetCode 719: Find K-th Smallest Pair Distance
 * Return the kth smallest absolute difference |nums[i] - nums[j]| among all 0 <= i < j < n.
 */
public class ParamBS_P5_KthSmallestPairDistance {

    private int countPairsWithin(int[] sorted, int maxDist) {
        int count = 0;
        int left = 0;
        for (int right = 0; right < sorted.length; right++) {
            while (sorted[right] - sorted[left] > maxDist) {
                left++;
            }
            count += right - left;
        }
        return count;
    }

    public int smallestDistancePair(int[] nums, int k) {
        if (nums == null || nums.length < 2) return 0;
        return 0;
    }
}
