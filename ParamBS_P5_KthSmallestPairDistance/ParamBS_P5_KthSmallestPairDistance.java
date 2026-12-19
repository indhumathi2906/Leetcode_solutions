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
            // Every index i in [left, right - 1] forms a valid pair (i, right) with distance <= maxDist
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
            // Find smallest distance threshold whose cumulative pair count reaches at least k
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

    /**
     * Approach 3: Value-Difference Bucket Counting Baseline for Small Coordinate Ranges.
     */
    public int smallestDistancePairBucket(int[] nums, int k) {
        int maxVal = 0;
        for (int x : nums) maxVal = Math.max(maxVal, x);
        int[] bucket = new int[maxVal + 1];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                bucket[Math.abs(nums[i] - nums[j])]++;
            }
        }
        int rem = k;
        for (int d = 0; d <= maxVal; d++) {
            rem -= bucket[d];
            if (rem <= 0) return d;
        }
        return -1;
    }

    /**
     * Helper: Return the median pair distance among all N*(N-1)/2 pairs.
     */
    public int medianPairDistance(int[] nums) {
        int n = nums.length;
        int totalPairs = n * (n - 1) / 2;
        return smallestDistancePair(nums, (totalPairs + 1) / 2);
    }

    public static void main(String[] args) {
        ParamBS_P5_KthSmallestPairDistance solver = new ParamBS_P5_KthSmallestPairDistance();
        int[] nums = {1, 6, 1, 9, 4};
        System.out.println("Two-Pointer BS (k=3): " + solver.smallestDistancePair(nums, 3));
        System.out.println("BSearch Count (k=3): "
                + solver.smallestDistancePairWithBSearch(nums, 3));
        System.out.println("Bucket Count (k=3): " + solver.smallestDistancePairBucket(nums, 3));
        System.out.println("Median Pair Distance: " + solver.medianPairDistance(nums));
    }
}
