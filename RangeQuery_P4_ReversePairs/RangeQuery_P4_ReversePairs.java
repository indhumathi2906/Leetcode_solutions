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
            // Two-pointer monotonic advance exploits sorted halves before merging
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

    /**
     * Approach 2: Coordinate-Compressed Fenwick Tree (BIT).
     * Maps both x and 2x into sorted coordinate space and scans left-to-right.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public int reversePairsFenwick(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        int n = nums.length;
        long[] allVals = new long[2 * n];
        for (int i = 0; i < n; i++) {
            allVals[2 * i] = nums[i];
            allVals[2 * i + 1] = 2L * nums[i];
        }
        Arrays.sort(allVals);
        int unique = 0;
        for (long v : allVals) {
            if (unique == 0 || allVals[unique - 1] != v) {
                allVals[unique++] = v;
            }
        }

        int[] bit = new int[unique + 1];
        int pairs = 0;
        for (int i = 0; i < n; i++) {
            int doubledRank = lowerBound(allVals, unique, 2L * nums[i]);
            // Count previously seen elements strictly greater than 2 * nums[i]
            pairs += i - queryBit(bit, doubledRank + 1);
            int valRank = lowerBound(allVals, unique, nums[i]);
            updateBit(bit, valRank + 1, 1);
        }
        return pairs;
    }

    private int lowerBound(long[] arr, int len, long target) {
        int lo = 0, hi = len;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    private void updateBit(int[] bit, int idx, int delta) {
        for (int i = idx; i < bit.length; i += i & -i) bit[i] += delta;
    }

    private int queryBit(int[] bit, int idx) {
        int sum = 0;
        for (int i = idx; i > 0; i -= i & -i) sum += bit[i];
        return sum;
    }

    /**
     * Approach 3: Iterative Segment Tree Over Compressed Coordinates (Right-to-Left).
     */
    public int reversePairsSegmentTree(int[] nums) {
        if (nums == null || nums.length <= 1) return 0;
        int n = nums.length;
        long[] uniq = new long[2 * n];
        for (int i = 0; i < n; i++) {
            uniq[2 * i] = nums[i];
            uniq[2 * i + 1] = 2L * nums[i];
        }
        Arrays.sort(uniq);
        int m = 0;
        for (long v : uniq) {
            if (m == 0 || uniq[m - 1] != v) uniq[m++] = v;
        }

        int[] tree = new int[2 * m];
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            int limitRank = lowerBound(uniq, m, (long) nums[i]);
            int twiceSmallerLimit = strictlyLessTargetRank(uniq, m, (long) nums[i]);
            count += segQuery(tree, m, 0, twiceSmallerLimit);
            int doubleRank = lowerBound(uniq, m, 2L * nums[i]);
            segInc(tree, m, doubleRank);
            if (limitRank < 0) break;
        }
        return count;
    }

    private int strictlyLessTargetRank(long[] uniq, int len, long target) {
        int lo = 0, hi = len;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (uniq[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    private void segInc(int[] tree, int m, int pos) {
        for (tree[pos += m]++; pos > 1; pos >>= 1) {
            tree[pos >> 1] = tree[pos] + tree[pos ^ 1];
        }
    }

    private int segQuery(int[] tree, int m, int l, int r) {
        int sum = 0;
        for (l += m, r += m; l < r; l >>= 1, r >>= 1) {
            if ((l & 1) == 1) sum += tree[l++];
            if ((r & 1) == 1) sum += tree[--r];
        }
        return sum;
    }

    /**
     * Helper: Brute-force O(N^2) verifier for small test validation.
     */
    public int reversePairsBruteForce(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if ((long) nums[i] > 2L * nums[j]) count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        RangeQuery_P4_ReversePairs solver = new RangeQuery_P4_ReversePairs();
        int[] nums = {2, 4, 3, 5, 1};
        int[] overflow = {2147483647, 2147483647, -2147483647, -2147483647};
        System.out.println("Merge Sort: " + solver.reversePairs(nums));
        System.out.println("Fenwick Tree: " + solver.reversePairsFenwick(nums));
        System.out.println("Segment Tree: " + solver.reversePairsSegmentTree(nums));
        System.out.println("Overflow Edge Case: " + solver.reversePairs(overflow)
                + " (brute=" + solver.reversePairsBruteForce(overflow) + ")");
    }
}
