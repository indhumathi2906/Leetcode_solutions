package RangeQuery_P4_ReversePairs;

import java.util.*;

/**
 * LeetCode 493: Reverse Pairs
 * Count pairs (i, j) such that i < j and nums[i] > 2L * nums[j].
 */
public class RangeQuery_P4_ReversePairs {

    /**
     * Approach 1: Modified Merge Sort Counting Cross-Half Reverse Pairs.
     * Uses 64-bit multiplication to prevent 32-bit integer overflow on 2 * nums[j].
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public int reversePairs(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        int[] copy = nums.clone();
        int[] tmp = new int[nums.length];
        return sortAndCount(copy, tmp, 0, copy.length - 1);
    }

    private int sortAndCount(int[] arr, int[] tmp, int left, int right) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        int count = sortAndCount(arr, tmp, left, mid)
                + sortAndCount(arr, tmp, mid + 1, right);

        int j = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (j <= right && (long) arr[i] > 2L * arr[j]) {
                j++;
            }
            count += j - (mid + 1);
        }

        merge(arr, tmp, left, mid, right);
        return count;
    }

    private void merge(int[] arr, int[] tmp, int left, int mid, int right) {
        System.arraycopy(arr, left, tmp, left, right - left + 1);
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (tmp[i] <= tmp[j]) arr[k++] = tmp[i++];
            else arr[k++] = tmp[j++];
        }
        while (i <= mid) arr[k++] = tmp[i++];
        while (j <= right) arr[k++] = tmp[j++];
    }
}
