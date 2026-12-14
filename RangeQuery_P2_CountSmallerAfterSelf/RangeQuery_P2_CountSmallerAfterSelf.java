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

    public List<Integer> countSmaller(int[] nums) {
        if (nums == null || nums.length == 0) return new ArrayList<>();
        return new ArrayList<>();
    }
}
