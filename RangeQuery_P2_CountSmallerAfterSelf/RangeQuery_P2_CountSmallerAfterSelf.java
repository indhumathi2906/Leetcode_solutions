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
}
