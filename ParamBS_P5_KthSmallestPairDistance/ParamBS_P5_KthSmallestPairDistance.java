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

    /**
     * Approach 1: Sort + Binary Search on Distance + Two-Pointer Sliding Window Count.
     * Time Complexity: O(N log N + N log(Max - Min)), Space Complexity: O(1) auxiliary.
     */
    public int smallestDistancePair(int[] nums, int k) {
        if (nums == null || nums.length < 2) return 0;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int lo = 0;
        int hi = sorted[sorted.length - 1] - sorted[0];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countPairsWithin(sorted, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /**
     * Approach 2: Binary Search + Binary-Search Pair Counting (`O(N log N log Max)`).
     * Counts pairs ending at or starting at each element using upperBound.
     */
    public int smallestDistancePairWithBSearch(int[] nums, int k) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int lo = 0, hi = sorted[sorted.length - 1] - sorted[0];

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countPairsBinarySearch(sorted, mid) >= k) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private int countPairsBinarySearch(int[] sorted, int maxDist) {
        int count = 0;
        for (int i = 0; i < sorted.length; i++) {
            int limit = sorted[i] + maxDist;
            int lo = i + 1, hi = sorted.length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (sorted[mid] <= limit) lo = mid + 1;
                else hi = mid;
            }
            count += (lo - 1) - i;
        }
        return count;
    }
}
