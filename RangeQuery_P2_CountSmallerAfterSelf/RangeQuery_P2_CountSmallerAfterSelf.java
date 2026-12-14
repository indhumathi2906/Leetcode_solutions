package RangeQuery_P2_CountSmallerAfterSelf;

import java.util.*;

/**
 * LeetCode 315: Count of Smaller Numbers After Self
 * For each index i, return the count of indices j > i with nums[j] < nums[i].
 */
public class RangeQuery_P2_CountSmallerAfterSelf {

    private int[] coordinateCompress(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int unique = 0;
        for (int x : sorted) {
            if (unique == 0 || sorted[unique - 1] != x) {
                sorted[unique++] = x;
            }
        }
        return Arrays.copyOf(sorted, unique);
    }

    /**
     * Approach 1: Right-to-Left Scan with Coordinate-Compressed Fenwick Tree.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public List<Integer> countSmaller(int[] nums) {
        if (nums == null || nums.length == 0) return new ArrayList<>();
        int[] uniq = coordinateCompress(nums);
        int m = uniq.length;
        int[] bit = new int[m + 1];
        Integer[] ans = new Integer[nums.length];

        for (int i = nums.length - 1; i >= 0; i--) {
            int rank = Arrays.binarySearch(uniq, nums[i]) + 1;
            // Strictly smaller means summing frequencies for ranks [1 .. rank - 1]
            ans[i] = queryBit(bit, rank - 1);
            updateBit(bit, rank, 1);
        }
        return Arrays.asList(ans);
    }

    private void updateBit(int[] bit, int idx, int delta) {
        for (int i = idx; i < bit.length; i += i & -i) {
            bit[i] += delta;
        }
    }

    private int queryBit(int[] bit, int idx) {
        int sum = 0;
        for (int i = idx; i > 0; i -= i & -i) {
            sum += bit[i];
        }
        return sum;
    }

    /**
     * Approach 2: Merge Sort Inversion Tracking with Index Permutation.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public List<Integer> countSmallerMergeSort(int[] nums) {
        int n = nums.length;
        int[] counts = new int[n];
        int[] indices = new int[n];
        int[] tmpIndices = new int[n];
        for (int i = 0; i < n; i++) indices[i] = i;

        mergeSort(nums, indices, tmpIndices, counts, 0, n - 1);
        List<Integer> res = new ArrayList<>(n);
        for (int c : counts) res.add(c);
        return res;
    }

    private void mergeSort(
            int[] nums, int[] idx, int[] tmp, int[] counts, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(nums, idx, tmp, counts, left, mid);
        mergeSort(nums, idx, tmp, counts, mid + 1, right);
        merge(nums, idx, tmp, counts, left, mid, right);
    }

    private void merge(
            int[] nums, int[] idx, int[] tmp, int[] counts, int left, int mid, int right) {
        System.arraycopy(idx, left, tmp, left, right - left + 1);
        int i = left;
        int j = mid + 1;
        int k = left;
        int rightMoved = 0;

        while (i <= mid && j <= right) {
            // Elements pulled from right half before tmp[i] contribute to inversions
            if (nums[tmp[j]] < nums[tmp[i]]) {
                rightMoved++;
                idx[k++] = tmp[j++];
            } else {
                counts[tmp[i]] += rightMoved;
                idx[k++] = tmp[i++];
            }
        }
        while (i <= mid) {
            counts[tmp[i]] += rightMoved;
            idx[k++] = tmp[i++];
        }
        while (j <= right) {
            idx[k++] = tmp[j++];
        }
    }

    /**
     * Approach 3: Iterative Segment Tree Over Compressed Ranks.
     */
    public List<Integer> countSmallerSegmentTree(int[] nums) {
        int[] uniq = coordinateCompress(nums);
        int m = uniq.length;
        int[] tree = new int[2 * m];
        Integer[] ans = new Integer[nums.length];

        for (int i = nums.length - 1; i >= 0; i--) {
            int rank = Arrays.binarySearch(uniq, nums[i]);
            ans[i] = segQuery(tree, m, 0, rank);
            segIncrement(tree, m, rank);
        }
        return Arrays.asList(ans);
    }

    private void segIncrement(int[] tree, int m, int pos) {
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
     * Helper: Compute total inversion count across the entire array.
     */
    public long totalInversions(int[] nums) {
        long sum = 0;
        for (int c : countSmaller(nums)) {
            sum += c;
        }
        return sum;
    }

    public static void main(String[] args) {
        RangeQuery_P2_CountSmallerAfterSelf solver = new RangeQuery_P2_CountSmallerAfterSelf();
        int[] nums = {5, 2, 6, 1};
        System.out.println("Fenwick Tree: " + solver.countSmaller(nums));
        System.out.println("Merge Sort: " + solver.countSmallerMergeSort(nums));
        System.out.println("Segment Tree: " + solver.countSmallerSegmentTree(nums));
        System.out.println("Total Inversions: " + solver.totalInversions(nums));
    }
}
